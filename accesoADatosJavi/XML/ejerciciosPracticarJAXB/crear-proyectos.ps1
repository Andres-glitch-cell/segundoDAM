param(
    [Parameter(Position = 0, ValueFromRemainingArguments = $true)]
    [string[]] $Nombres
)

# Ejemplos:
#   .\crear-proyectos.ps1 ejercicioTres
#   .\crear-proyectos.ps1 ejercicioTres ejercicioCuatro
#   .\crear-proyectos.ps1

$ErrorActionPreference = 'Stop'
$plantilla = Join-Path $PSScriptRoot 'ejercicioDos'

if (-not $Nombres -or $Nombres.Count -eq 0) {
    $entrada = Read-Host 'Nombres de los proyectos, separados por comas o espacios'
    $Nombres = @($entrada -split '[,\s]+' | Where-Object { $_ })
}
else {
    $Nombres = @($Nombres | ForEach-Object { $_ -split '[,\s]+' } | Where-Object { $_ })
}

if ($Nombres.Count -eq 0) {
    throw 'Indica al menos un nombre de proyecto.'
}

if (-not (Test-Path -LiteralPath $plantilla -PathType Container)) {
    throw "No se encuentra la plantilla Gradle: $plantilla"
}

$nombresUnicos = [System.Collections.Generic.HashSet[string]]::new(
    [System.StringComparer]::OrdinalIgnoreCase
)

foreach ($nombre in $Nombres) {
    if ($nombre -notmatch '^[A-Za-z][A-Za-z0-9_-]*$') {
        throw "Nombre no válido: '$nombre'. Usa letras, números, guion o guion bajo; debe empezar por una letra."
    }

    if (-not $nombresUnicos.Add($nombre)) {
        throw "El nombre '$nombre' aparece más de una vez."
    }

    $destino = Join-Path $PSScriptRoot $nombre
    if (Test-Path -LiteralPath $destino) {
        throw "Ya existe la carpeta '$destino'; no se ha sobrescrito."
    }
}

foreach ($nombre in $Nombres) {
    $destino = Join-Path $PSScriptRoot $nombre

    New-Item -ItemType Directory -Path $destino | Out-Null
    Copy-Item -LiteralPath (Join-Path $plantilla 'gradle') -Destination $destino -Recurse
    Copy-Item -LiteralPath (Join-Path $plantilla 'gradlew') -Destination $destino
    Copy-Item -LiteralPath (Join-Path $plantilla 'gradlew.bat') -Destination $destino
    Copy-Item -LiteralPath (Join-Path $plantilla 'gradle.properties') -Destination $destino

    $app = Join-Path $destino 'app'
    $java = Join-Path $app 'src\main\java\org\example'
    $recursos = Join-Path $app 'src\main\resources'
    $test = Join-Path $app 'src\test\java\org\example'
    $recursosTest = Join-Path $app 'src\test\resources'
    New-Item -ItemType Directory -Path $java -Force | Out-Null
    New-Item -ItemType Directory -Path $recursos -Force | Out-Null
    New-Item -ItemType Directory -Path $test -Force | Out-Null
    New-Item -ItemType Directory -Path $recursosTest -Force | Out-Null
    Copy-Item -LiteralPath (Join-Path $plantilla 'app\build.gradle') -Destination $app
    Copy-Item -LiteralPath (Join-Path $plantilla 'app\src\test\java\org\example\AppTest.java') -Destination $test

    $settings = Get-Content -LiteralPath (Join-Path $plantilla 'settings.gradle') -Raw
    $settings = $settings.Replace("rootProject.name = 'ejercicioDos'", "rootProject.name = '$nombre'")
    [System.IO.File]::WriteAllText(
        (Join-Path $destino 'settings.gradle'),
        $settings,
        [System.Text.UTF8Encoding]::new($false)
    )

    $codigo = Get-Content -LiteralPath (Join-Path $plantilla 'app\src\main\java\org\example\App.java') -Raw
    $codigo = $codigo.Replace('Ejercicio dos', $nombre)
    [System.IO.File]::WriteAllText(
        (Join-Path $java 'App.java'),
        $codigo,
        [System.Text.UTF8Encoding]::new($false)
    )

    Write-Host "Proyecto creado: $destino"
}
