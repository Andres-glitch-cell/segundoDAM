param(
    [Parameter(Position = 0)]
    [string]$Source
)

$ErrorActionPreference = 'Stop'

if ([string]::IsNullOrWhiteSpace($Source)) {
    $sources = @(Get-ChildItem -LiteralPath $PSScriptRoot -Filter '*.c' -File -Recurse |
        Sort-Object -Property FullName)

    if ($sources.Count -eq 0) {
        throw "No se encontraron archivos .c en '$PSScriptRoot'."
    }

    Write-Host 'Selecciona el archivo C que quieres ejecutar:'
    for ($i = 0; $i -lt $sources.Count; $i++) {
        $relativePath = $sources[$i].FullName.Substring($PSScriptRoot.Length).TrimStart('\', '/')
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
    $sourcePath = (Resolve-Path -LiteralPath $Source).Path
}

if ([IO.Path]::GetExtension($sourcePath) -ine '.c') {
    throw "El archivo debe tener extensión .c: '$sourcePath'."
}

$projectPrefix = $PSScriptRoot + [IO.Path]::DirectorySeparatorChar
if ($sourcePath.StartsWith($projectPrefix, [StringComparison]::OrdinalIgnoreCase)) {
    $relativeSource = $sourcePath.Substring($projectPrefix.Length)
}
else {
    $relativeSource = [IO.Path]::GetFileName($sourcePath)
}

$relativeDirectory = Split-Path -Parent $relativeSource
$executableName = [IO.Path]::GetFileNameWithoutExtension($relativeSource)
if ([string]::IsNullOrEmpty($relativeDirectory)) {
    $relativeExecutable = $executableName
}
else {
    $relativeExecutable = Join-Path $relativeDirectory $executableName
}

$binaryPath = Join-Path (Join-Path $PSScriptRoot 'binarios') $relativeExecutable
$binaryDirectory = Split-Path -Parent $binaryPath

if ($env:OS -eq 'Windows_NT') {
    if (-not (Get-Command wsl.exe -ErrorAction SilentlyContinue)) {
        throw 'No se encontró WSL. Instala WSL con Ubuntu y GCC para ejecutar estos ejercicios.'
    }

    $wslSource = (& wsl.exe --exec wslpath -u $sourcePath).Trim()
    if ($LASTEXITCODE -ne 0) {
        throw 'No se pudo convertir la ruta del archivo C para WSL.'
    }

    $wslBinaryDirectory = (& wsl.exe --exec wslpath -u $binaryDirectory).Trim()
    if ($LASTEXITCODE -ne 0) {
        throw 'No se pudo convertir la carpeta de binarios para WSL.'
    }

    $wslBinary = (& wsl.exe --exec wslpath -u $binaryPath).Trim()
    if ($LASTEXITCODE -ne 0) {
        throw 'No se pudo convertir la ruta del ejecutable para WSL.'
    }

    & wsl.exe --exec mkdir -p $wslBinaryDirectory
    if ($LASTEXITCODE -ne 0) {
        throw 'No se pudo crear binarios dentro de WSL.'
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
