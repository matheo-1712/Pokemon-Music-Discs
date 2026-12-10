# Prépare les pistes des disques pour Minecraft : .ogg Vorbis, mono, 44,1 kHz.
#
# 1. Chaque fichier audio de tools\sources\ (mp3, wav, flac, m4a, ogg, opus...) est converti en
#    <nom>.ogg, où <nom> est le nom du fichier :
#    - si le disque existe déjà dans discs\<jeu>\, sa piste est remplacée ;
#    - sinon, range la source dans tools\sources\<jeu>\ pour créer discs\<jeu>\<nom>.ogg.
#    Partir d'une source de bonne qualité évite de recompresser un fichier déjà compressé.
# 2. Toute piste de discs\ encore en stéréo est passée en mono.
#
# Pourquoi mono : Minecraft (OpenAL) ne spatialise que les sons mono. Une piste stéréo s'entend à
# plein volume partout dans le monde, au lieu de baisser puis de se couper au-delà de 64 blocs du
# jukebox comme un disque vanilla. Le build refuse d'ailleurs les pistes stéréo.
#
# La durée du disque est lue dans le .ogg au build : rien d'autre à mettre à jour.
# Nécessite ffmpeg (winget install Gyan.FFmpeg). Recompiler le mod ensuite (gradlew build).

param(
    [string]$Sources = (Join-Path $PSScriptRoot 'sources'),
    [string]$Discs = (Join-Path $PSScriptRoot '..\discs')
)

$audio = '.mp3', '.wav', '.flac', '.m4a', '.aac', '.ogg', '.oga', '.opus', '.wma', '.aiff', '.aif'

if (-not (Get-Command ffmpeg -ErrorAction SilentlyContinue)) {
    Write-Host "ffmpeg introuvable. Installe-le avec : winget install Gyan.FFmpeg" -ForegroundColor Red
    exit 1
}

function Convert-Track([string]$src, [string]$out) {
    # Fichier temporaire : la source peut être la piste elle-même.
    $tmp = "$out.tmp.ogg"
    ffmpeg -y -loglevel error -i $src -vn -map_metadata -1 -ac 1 -ar 44100 -c:a libvorbis -q:a 5 $tmp
    if ($LASTEXITCODE -ne 0) {
        Remove-Item $tmp -ErrorAction SilentlyContinue
        Write-Host "ERR $src : ffmpeg n'a pas pu le lire" -ForegroundColor Red
        return $false
    }
    Move-Item -Force $tmp $out
    return $true
}

# 1. Sources, quel que soit leur format
$converted = @{}
if (Test-Path $Sources) {
    foreach ($src in Get-ChildItem $Sources -File -Recurse | Where-Object { $audio -contains $_.Extension.ToLower() }) {
        $name = $src.BaseName
        $existing = Get-ChildItem $Discs -Recurse -File | Where-Object { $_.BaseName -eq $name } | Select-Object -First 1
        if ($existing) {
            $gameDir = $existing.Directory.FullName
        } elseif ($src.Directory.FullName -ne (Resolve-Path $Sources).Path) {
            $gameDir = Join-Path $Discs $src.Directory.Name
        } else {
            Write-Host "--  $($src.Name) : nouveau disque, range-le dans tools\sources\<jeu>\ pour savoir où le créer" -ForegroundColor Yellow
            continue
        }
        New-Item -ItemType Directory -Force $gameDir | Out-Null
        $game = Split-Path $gameDir -Leaf
        if (Convert-Track $src.FullName (Join-Path $gameDir "$name.ogg")) {
            $converted[$name] = $true
            Write-Host "OK  discs\$game\$name.ogg" -ForegroundColor Green
            $missing = @()
            if (-not (Test-Path (Join-Path $gameDir 'jeu.json'))) { $missing += 'jeu.json' }
            if (-not (Test-Path (Join-Path $gameDir "$name.json"))) { $missing += "$name.json" }
            if (-not (Test-Path (Join-Path $gameDir "$name.png"))) { $missing += "$name.png" }
            if ($missing) {
                Write-Host "    reste à créer dans discs\$game\ : $($missing -join ', ')" -ForegroundColor Yellow
            }
        }
    }
}

# 2. Pistes déjà en place mais encore en stéréo
foreach ($ogg in Get-ChildItem $Discs -Filter *.ogg -Recurse) {
    if ($converted[$ogg.BaseName]) { continue }
    $channels = ffprobe -v error -select_streams a:0 -show_entries stream=channels -of csv=p=0 $ogg.FullName
    if ($channels -ne '1' -and (Convert-Track $ogg.FullName $ogg.FullName)) {
        Write-Host "OK  discs\$($ogg.Directory.Name)\$($ogg.Name) (passé en mono)" -ForegroundColor Green
    }
}

if ($converted.Count -eq 0) {
    Write-Host "Aucune source convertie depuis $Sources ; seules les pistes stéréo de discs\ ont été vérifiées."
}
