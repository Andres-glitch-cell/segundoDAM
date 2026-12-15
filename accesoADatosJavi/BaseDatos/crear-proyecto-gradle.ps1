[CmdletBinding()]
param(
    [Parameter(Mandatory = $true, Position = 0)]
    [ValidatePattern('^[A-Za-z0-9][A-Za-z0-9_-]*$')]
    [string]$Name,

    [ValidateSet('Base', 'Xml', 'Sql', 'XmlSql')]
    [string]$Profile = 'XmlSql',

    [string]$Destination
)

$ErrorActionPreference = 'Stop'
$runningOnWindows = [System.Environment]::OSVersion.Platform -eq [System.PlatformID]::Win32NT

if ([string]::IsNullOrWhiteSpace($Destination)) {
    $target = Join-Path $PSScriptRoot $Name
}
else {
    $target = [System.IO.Path]::GetFullPath($Destination)
}

if (Test-Path -LiteralPath $target) {
    throw "La carpeta de destino ya existe: $target"
}

$wrapperProject = Join-Path $PSScriptRoot '16_ejercicioDieciseis'
$sourceWrapperDirectory = Join-Path (Join-Path $wrapperProject 'gradle') 'wrapper'
$wrapperFiles = @(
    (Join-Path $wrapperProject 'gradlew'),
    (Join-Path $wrapperProject 'gradlew.bat'),
    (Join-Path $sourceWrapperDirectory 'gradle-wrapper.jar')
)

foreach ($file in $wrapperFiles) {
    if (-not (Test-Path -LiteralPath $file -PathType Leaf)) {
        throw "No se encuentra el archivo necesario para copiar el wrapper: $file"
    }
}

$includeXml = $Profile -in @('Xml', 'XmlSql')
$includeSql = $Profile -in @('Sql', 'XmlSql')
$dependencyLines = [System.Collections.Generic.List[string]]::new()
$xmlImports = ''
$sqlImports = ''
$xmlBody = ''
$sqlBody = ''
$xmlClass = ''

if ($includeXml) {
    $dependencyLines.Add("implementation 'javax.xml.bind:jaxb-api:2.3.1'")
    $dependencyLines.Add("runtimeOnly 'org.glassfish.jaxb:jaxb-runtime:2.3.1'")
    $dependencyLines.Add("runtimeOnly 'javax.activation:activation:1.1.1'")
    $xmlImports = @'
import javax.xml.bind.JAXBContext;
import javax.xml.bind.Marshaller;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlRootElement;
'@
    $xmlBody = @'
        JAXBContext context = JAXBContext.newInstance(Saludo.class);
        Marshaller marshaller = context.createMarshaller();
        marshaller.setProperty(Marshaller.JAXB_FORMATTED_OUTPUT, true);
        marshaller.marshal(new Saludo("XML y JAXB funcionan"), System.out);
        System.out.println();
'@
    $xmlClass = @'
    @XmlRootElement(name = "saludo")
    @XmlAccessorType(XmlAccessType.FIELD)
    public static class Saludo {
        private String mensaje;

        public Saludo() {
        }

        public Saludo(String mensaje) {
            this.mensaje = mensaje;
        }
    }
'@
}

if ($includeSql) {
    $dependencyLines.Add("runtimeOnly 'com.h2database:h2:2.3.232'")
    $sqlImports = @'
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
'@
    $sqlBody = @'
        try (Connection connection = DriverManager.getConnection("jdbc:h2:mem:plantilla;DB_CLOSE_DELAY=-1");
             Statement statement = connection.createStatement()) {
            statement.execute("CREATE TABLE ejemplo (valor VARCHAR(100))");
            statement.executeUpdate("INSERT INTO ejemplo (valor) VALUES ('SQL funciona')");
            try (ResultSet results = statement.executeQuery("SELECT valor FROM ejemplo")) {
                if (results.next()) {
                    System.out.println("SQL: " + results.getString("valor"));
                }
            }
        }
'@
}

$dependencyBlock = ''
if ($dependencyLines.Count -gt 0) {
    $dependencyBlock = "dependencies {`r`n    $($dependencyLines -join "`r`n    ")`r`n}"
}

$javaSource = @'
package org.example;

{{XML_IMPORTS}}
{{SQL_IMPORTS}}
public class App {
    public static void main(String[] args) throws Exception {
        System.out.println("Proyecto Gradle listo.");
{{XML_BODY}}
{{SQL_BODY}}
    }

{{XML_CLASS}}
}
'@

$javaSource = $javaSource.
    Replace('{{XML_IMPORTS}}', $xmlImports).
    Replace('{{SQL_IMPORTS}}', $sqlImports).
    Replace('{{XML_BODY}}', $xmlBody).
    Replace('{{SQL_BODY}}', $sqlBody).
    Replace('{{XML_CLASS}}', $xmlClass)

$buildFile = @'
plugins {
    id 'application'
}

group = 'org.example'
version = '1.0.0'

java {
    toolchain {
        languageVersion = JavaLanguageVersion.of(21)
    }
}

repositories {
    mavenCentral()
}

{{DEPENDENCIES}}

application {
    mainClass = 'org.example.App'
}
'@.Replace('{{DEPENDENCIES}}', $dependencyBlock)

$settingsFile = "rootProject.name = '$Name'"
$wrapperProperties = @'
distributionBase=GRADLE_USER_HOME
distributionPath=wrapper/dists
distributionUrl=https\://services.gradle.org/distributions/gradle-9.9.1-bin.zip
networkTimeout=10000
validateDistributionUrl=true
zipStoreBase=GRADLE_USER_HOME
zipStorePath=wrapper/dists
'@
$gradleProperties = @'
org.gradle.jvmargs=-Xmx2g -Dfile.encoding=UTF-8
'@
$gitIgnore = @'
.gradle/
build/
.idea/
*.iml
'@

$utf8NoBom = [System.Text.UTF8Encoding]::new($false)
$sourceDirectory = Join-Path $target 'src'
$sourceDirectory = Join-Path $sourceDirectory 'main'
$sourceDirectory = Join-Path $sourceDirectory 'java'
$sourceDirectory = Join-Path $sourceDirectory 'org'
$sourceDirectory = Join-Path $sourceDirectory 'example'
$wrapperDirectory = Join-Path (Join-Path $target 'gradle') 'wrapper'

New-Item -ItemType Directory -Path $sourceDirectory -Force | Out-Null
New-Item -ItemType Directory -Path $wrapperDirectory -Force | Out-Null

Copy-Item -LiteralPath $wrapperFiles[0] -Destination (Join-Path $target 'gradlew')
Copy-Item -LiteralPath $wrapperFiles[1] -Destination (Join-Path $target 'gradlew.bat')
Copy-Item -LiteralPath $wrapperFiles[2] -Destination (Join-Path $wrapperDirectory 'gradle-wrapper.jar')

if (-not $runningOnWindows) {
    $unixWrapper = Join-Path $target 'gradlew'
    $wrapperContent = [System.IO.File]::ReadAllText($unixWrapper)
    $wrapperContent = $wrapperContent.Replace("`r`n", "`n").Replace("`r", "`n")
    [System.IO.File]::WriteAllText($unixWrapper, $wrapperContent, $utf8NoBom)
    & chmod +x -- $unixWrapper
    if ($LASTEXITCODE -ne 0) {
        throw "No se pudo dar permiso de ejecución al wrapper: $unixWrapper"
    }
}

[System.IO.File]::WriteAllText((Join-Path $target 'settings.gradle'), $settingsFile, $utf8NoBom)
[System.IO.File]::WriteAllText((Join-Path $target 'build.gradle'), $buildFile, $utf8NoBom)
[System.IO.File]::WriteAllText((Join-Path $target 'gradle.properties'), $gradleProperties, $utf8NoBom)
[System.IO.File]::WriteAllText((Join-Path $target '.gitignore'), $gitIgnore, $utf8NoBom)
[System.IO.File]::WriteAllText((Join-Path $wrapperDirectory 'gradle-wrapper.properties'), $wrapperProperties, $utf8NoBom)
[System.IO.File]::WriteAllText((Join-Path $sourceDirectory 'App.java'), $javaSource, $utf8NoBom)

Write-Host "Proyecto creado: $target"
Write-Host "Para compilar y ejecutar:"
Write-Host "  cd `"$target`""
if ($runningOnWindows) {
    Write-Host '  .\gradlew.bat run'
}
else {
    Write-Host '  ./gradlew run'
}
if ($includeSql) {
    Write-Host 'La plantilla SQL usa H2 en memoria; sus datos desaparecen al cerrar la aplicación.'
}
