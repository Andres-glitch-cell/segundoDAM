param(
    [Parameter(Position = 0)]
    [string]$Source
)

$ErrorActionPreference = 'Stop'

if ([string]::IsNullOrWhiteSpace($Source)) {
    $sources = @(Get-ChildItem -LiteralPath $PSScriptRoot -Filter '*.c' -File -Recurse |
        Where-Object {
            $_.FullName.Substring($PSScriptRoot.Length) -notmatch '[\\/](binarios|\.git|target)[\\/]'
        } |
        Sort-Object -Property FullName)

    if ($sources.Count -eq 0) {
        throw "No se encontraron fuentes C dentro de '$PSScriptRoot'."
    }

    Write-Host 'Selecciona el archivo C que quieres compilar y ejecutar:'
    for ($i = 0; $i -lt $sources.Count; $i++) {
        $relativePath = $sources[$i].FullName.Substring($PSScriptRoot.Length) -replace '^[\\/]+', ''
        Write-Host "$($i + 1). $relativePath"
    }

    $choice = Read-Host 'Número'
    $selection = 0
    if (-not [int]::TryParse($choice, [ref]$selection) -or
        $selection -lt 1 -or $selection -gt $sources.Count) {
        throw "Selección no válida: '$choice'."
    }

    $sourcePath = $sources[$selection - 1].FullName
}
else {
    if (-not [IO.Path]::IsPathRooted($Source) -and
        -not (Test-Path -LiteralPath $Source)) {
        $Source = Join-Path $PSScriptRoot $Source
    }
    $sourcePath = (Resolve-Path -LiteralPath $Source).Path
}

if ([IO.Path]::GetExtension($sourcePath) -ine '.c') {
    throw "El archivo debe tener extensión .c: '$sourcePath'."
}

$sourceDirectory = Split-Path -Parent $sourcePath
$executableName = [IO.Path]::GetFileNameWithoutExtension($sourcePath)
$binaryDirectory = Join-Path $sourceDirectory 'binarios'
$binaryPath = Join-Path $binaryDirectory $executableName

if ($env:OS -eq 'Windows_NT') {
    if (-not (Get-Command wsl.exe -ErrorAction SilentlyContinue)) {
        throw 'No se encontró WSL. Instala WSL con Ubuntu y GCC para ejecutar los ejercicios C.'
    }

    $wslSource = (& wsl.exe --exec wslpath -u $sourcePath).Trim()
    if ($LASTEXITCODE -ne 0) {
        throw 'No se pudo convertir la ruta del fuente para WSL.'
    }

    $wslBinaryDirectory = (& wsl.exe --exec wslpath -u $binaryDirectory).Trim()
    if ($LASTEXITCODE -ne 0) {
        throw 'No se pudo convertir la ruta de salida para WSL.'
    }

    $wslBinary = (& wsl.exe --exec wslpath -u $binaryPath).Trim()
    if ($LASTEXITCODE -ne 0) {
        throw 'No se pudo convertir la ruta del ejecutable para WSL.'
    }

    & wsl.exe --exec mkdir -p $wslBinaryDirectory
    if ($LASTEXITCODE -ne 0) {
        throw 'No se pudo crear la carpeta binarios en WSL.'
    }

    Write-Host "Compilando: $sourcePath"
    & wsl.exe --exec gcc -Wall -Wextra $wslSource -o $wslBinary
    if ($LASTEXITCODE -ne 0) {
        throw "La compilación falló (código $LASTEXITCODE)."
    }

    Write-Host "Ejecutando: $binaryPath"
    & wsl.exe --exec $wslBinary
    if ($LASTEXITCODE -ne 0) {
        throw "El programa terminó con código $LASTEXITCODE."
    }
}
else {
    $gcc = Get-Command gcc -ErrorAction SilentlyContinue
    if (-not $gcc) {
        throw 'No se encontró GCC. Instálalo y asegúrate de que esté en PATH.'
    }

    New-Item -ItemType Directory -Path $binaryDirectory -Force | Out-Null

    Write-Host "Compilando: $sourcePath"
    & $gcc.Source -Wall -Wextra $sourcePath -o $binaryPath
    if ($LASTEXITCODE -ne 0) {
        throw "La compilación falló (código $LASTEXITCODE)."
    }

    Write-Host "Ejecutando: $binaryPath"
    & $binaryPath
    if ($LASTEXITCODE -ne 0) {
        throw "El programa terminó con código $LASTEXITCODE."
    }
}
