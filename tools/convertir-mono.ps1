# Prépare les pistes des disques et des biomes pour Minecraft : Ogg Vorbis, mono, 44,1 kHz.
#
# Pour chaque dossier discs\<jeu>\<disque>\ :
# - s'il contient une source (source.mp3, source.flac, source.wav...), elle est convertie en
#   musique.ogg quand musique.ogg n'existe pas encore ou que la source est plus récente.
#   Partir d'une source de bonne qualité évite de recompresser un fichier déjà compressé ;
# - sinon, un musique.ogg encore en stéréo est passé en mono.
# Les fichiers qu'il reste à créer pour que le disque existe (disque.json, jeu.json) sont
# signalés. Sans texture.png, le disque prend celle par défaut de son jeu ou de discs\.
#
# Musiques de biome : chaque musiques\sources\<piste>.* devient musiques\<piste>.ogg, et les pistes
# citées dans biomes\ qui n'existent pas encore sont signalées.
#
# Pourquoi mono : Minecraft (OpenAL) ne spatialise que les sons mono. Une piste stéréo s'entend à
# plein volume partout dans le monde, au lieu de baisser puis de se couper au-delà de 64 blocs du
# jukebox comme un disque vanilla. Le build refuse d'ailleurs les pistes stéréo.
#
# La durée du disque est lue dans le .ogg au build : rien d'autre à mettre à jour.
# Nécessite ffmpeg (winget install Gyan.FFmpeg). Recompiler le mod ensuite (gradlew build).

param(
    [string]$Discs = (Join-Path $PSScriptRoot '..\discs'),
    [string]$Biomes = (Join-Path $PSScriptRoot '..\biomes'),
    [string]$Music = (Join-Path $PSScriptRoot '..\musiques')
)

# Accents lisibles aussi dans la console de Gradle et d'IntelliJ (UTF-8).
[Console]::OutputEncoding = [Text.Encoding]::UTF8

$audio = '.mp3', '.wav', '.flac', '.m4a', '.aac', '.ogg', '.oga', '.opus', '.wma', '.aiff', '.aif'

if (-not (Get-Command ffmpeg -ErrorAction SilentlyContinue)) {
    # Installé après l'ouverture de ce terminal : son PATH est périmé, on relit celui du système.
    $env:Path = [Environment]::GetEnvironmentVariable('Path', 'Machine') + ';' +
            [Environment]::GetEnvironmentVariable('Path', 'User')
}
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

$done = 0
foreach ($dir in Get-ChildItem $Discs -Directory | Get-ChildItem -Directory) {
    $label = "$($dir.Parent.Name)\$($dir.Name)"
    $ogg = Join-Path $dir.FullName 'musique.ogg'
    $source = Get-ChildItem $dir.FullName -File -Filter 'source.*' |
        Where-Object { $audio -contains $_.Extension.ToLower() } | Select-Object -First 1

    if ($source -and (-not (Test-Path $ogg) -or $source.LastWriteTime -gt (Get-Item $ogg).LastWriteTime)) {
        if (Convert-Track $source.FullName $ogg) {
            Write-Host "OK  $label : $($source.Name) -> musique.ogg" -ForegroundColor Green
            $done++
        }
    } elseif (Test-Path $ogg) {
        $channels = ffprobe -v error -select_streams a:0 -show_entries stream=channels -of csv=p=0 $ogg
        if ($channels -ne '1' -and (Convert-Track $ogg $ogg)) {
            Write-Host "OK  $label : musique.ogg passé en mono" -ForegroundColor Green
            $done++
        }
    }

    $missing = @()
    if (-not (Test-Path $ogg)) { $missing += 'musique.ogg (ou une source.mp3/flac/wav...)' }
    if (-not (Test-Path (Join-Path $dir.FullName 'disque.json'))) { $missing += 'disque.json' }
    if (-not (Test-Path (Join-Path $dir.Parent.FullName 'jeu.json'))) { $missing += "..\jeu.json" }
    if ($missing) {
        Write-Host "    $label : reste à créer $($missing -join ', ')" -ForegroundColor Yellow
    }
    if (-not (Test-Path (Join-Path $dir.FullName 'texture.png'))) {
        Write-Host "    $label : pas de texture.png, la texture par défaut sera utilisée"
    }
}

# Musiques de biome
$sources = Get-ChildItem (Join-Path $Music 'sources') -File -ErrorAction SilentlyContinue |
    Where-Object { $audio -contains $_.Extension.ToLower() }
foreach ($source in $sources) {
    $ogg = Join-Path $Music "$($source.BaseName).ogg"
    if ($source.BaseName -cnotmatch '^[a-z0-9_]+$') {
        Write-Host "ERR musiques\sources\$($source.Name) : nom invalide (a-z, 0-9 et _ uniquement)" -ForegroundColor Red
    } elseif ((-not (Test-Path $ogg) -or $source.LastWriteTime -gt (Get-Item $ogg).LastWriteTime) -and
            (Convert-Track $source.FullName $ogg)) {
        Write-Host "OK  musiques\$($source.BaseName).ogg" -ForegroundColor Green
        $done++
    }
}

# Une piste citée peut être un fichier de musiques\, un disque du même nom ou un son existant (avec « : »).
$discNames = @(Get-ChildItem $Discs -Directory | Get-ChildItem -Directory | ForEach-Object { $_.Name })
$missingTracks = Get-ChildItem $Biomes -Recurse -File -Filter '*.json' -ErrorAction SilentlyContinue |
    ForEach-Object { (Get-Content $_.FullName -Raw -Encoding UTF8 | ConvertFrom-Json).musics } |
    Where-Object { $_ -notmatch ':' -and $discNames -notcontains $_ -and -not (Test-Path (Join-Path $Music "$_.ogg")) } |
    Sort-Object -Unique
if ($missingTracks) {
    Write-Host "    Pistes de biome manquantes dans musiques\sources\ : $($missingTracks -join ', ')" -ForegroundColor Yellow
}

if ($done -eq 0) {
    Write-Host "Toutes les pistes sont déjà à jour et en mono."
}
