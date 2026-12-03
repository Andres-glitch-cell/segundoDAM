param(
    [Parameter(Mandatory = $true, Position = 0)]
    [string]$Source
)

$ErrorActionPreference = 'Stop'
$gcc = 'C:\msys64\usr\bin\gcc.exe'

if (-not (Test-Path -LiteralPath $gcc -PathType Leaf)) {
    throw "No se encontró GCC en '$gcc'."
}

$sourcePath = (Resolve-Path -LiteralPath $Source).Path
if ([IO.Path]::GetExtension($sourcePath) -ine '.c') {
    throw "El archivo debe tener extensión .c: '$sourcePath'."
}

$sourceDirectory = Split-Path -Parent $sourcePath
$binaryDirectory = Join-Path $sourceDirectory 'binarios'
$executable = Join-Path $binaryDirectory ([IO.Path]::GetFileNameWithoutExtension($sourcePath) + '.exe')
$originalPath = $env:PATH
$locationPushed = $false

try {
    $env:PATH = (Split-Path -Parent $gcc) + ';' + $env:PATH
    New-Item -ItemType Directory -Path $binaryDirectory -Force | Out-Null
    Push-Location -LiteralPath $sourceDirectory
    $locationPushed = $true

    Write-Host "Compilando: $sourcePath"
    & $gcc -std=c11 -Wall -Wextra $sourcePath -o $executable
    if ($LASTEXITCODE -ne 0) {
        throw "La compilación falló (código $LASTEXITCODE)."
    }

    Write-Host "Ejecutando: $executable"
    & $executable
    if ($LASTEXITCODE -ne 0) {
        throw "El programa terminó con código $LASTEXITCODE."
    }
}
finally {
    if ($locationPushed) {
        Pop-Location
    }
    $env:PATH = $originalPath
}
