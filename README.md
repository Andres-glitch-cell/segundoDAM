<div align="center">

# 🚀 2º de Desarrollo de Aplicaciones Multiplataforma (DAM)

### *Cuaderno Técnico Oficial • Repositorio Maestro de Prácticas, Arquitectura Multi-módulo, SDKs y Proyectos Avanzados*

<p align="center">
  <img src="https://img.shields.io/badge/Status-Producci%C3%B3n_%26_Optimizado-22c55e?style=for-the-badge&logo=git&logoColor=white" alt="Status"/>
  <img src="https://img.shields.io/badge/Licencia-MIT-eab308?style=for-the-badge&logo=opensourceinitiative&logoColor=white" alt="License"/>
  <img src="https://img.shields.io/badge/Gradle-9.9%2B-02303A?style=for-the-badge&logo=gradle&logoColor=white" alt="Gradle"/>
  <img src="https://img.shields.io/badge/Android_Studio-Jellyfish%2B-3DDC84?style=for-the-badge&logo=android-studio&logoColor=white" alt="Android Studio"/>
</p>

<p align="center">
  <img src="https://img.shields.io/badge/Kotlin-2.0%2B-7F52FF?style=for-the-badge&logo=kotlin&logoColor=white" alt="Kotlin"/>
  <img src="https://img.shields.io/badge/Java-OpenJDK_25-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white" alt="Java"/>
  <img src="https://img.shields.io/badge/C-POSIX-A8B9CC?style=for-the-badge&logo=c&logoColor=white" alt="C Language"/>
  <img src="https://img.shields.io/badge/MySQL-Relational-4479A1?style=for-the-badge&logo=mysql&logoColor=white" alt="MySQL"/>
  <img src="https://img.shields.io/badge/Git-Workflow-F05032?style=for-the-badge&logo=git&logoColor=white" alt="Git"/>
</p>

<br>

<img src="https://skillicons.dev/icons?i=java,kotlin,gradle,mysql,git,vscode,idea,bash,linux,windows,c,androidstudio" alt="Tecnologías principales"/>

<br>

[📖 Resumen Ejecutivo](#-resumen-ejecutivo-y-objetivos-del-curso) •
[🏗️ Arquitectura y Patrones](#-arquitectura-de-software-y-patrones-de-diseño) •
[📚 Módulos Académicos](#-módulos-académicos-y-desglose-de-prácticas) •
[💻 Ejemplos de Código](#-ejemplos-técnicos-y-fragmentos-de-código) •
[🛠️ Requisitos y Entorno](#-requisitos-del-sistema-y-configuración-de-sdk) •
[🌳 Árbol Estructural](#-árbol-estructural-completo) •
[🚀 Guía de Compilación](#-guía-de-compilación-y-ejecución) •
[👤 Autor](#-autor--contacto)

</div>

---

## 📖 Resumen Ejecutivo y Objetivos del Curso

Este repositorio centraliza todo el itinerario técnico, práctico y teórico de **2º de Desarrollo de Aplicaciones Multiplataforma (DAM)**. El propósito fundamental es consolidar competencias avanzadas en ingeniería de software, abarcando cuatro pilares tecnológicos esenciales:

1. **Desarrollo Móvil Avanzado**: Creación de aplicaciones nativas Android utilizando **Kotlin**, **Jetpack Compose**, arquitectura de vistas tradicionales (`ConstraintLayout`, `XML Views`), gestión de estados, ciclos de vida de actividades y pruebas unitarias (`JUnit`, `Espresso`).
2. **Acceso a Datos y Persistencia**: Conectividad a bases de datos relacionales vía **JDBC**, procesamiento, validación y serialización de estructuras **XML** mediante la API **JAXB** y parsers DOM/SAX, además de operaciones complejas de E/S en flujos de ficheros Java.
3. **Programación de Servicios, Procesos y Redes**: Desarrollo concurrente y paralelo mediante la gestión de hilos en Java, patrones de sincronización (`wait`/`notify`), sockets de red, y programación a bajo nivel en C (`fork`, tuberías POSIX y gestión de procesos).
4. **Desarrollo de Interfaces de Escritorio**: Construcción de interfaces gráficas interactivas con **Java Swing** y herramientas RAD (Eclipse / IntelliJ IDEA).

---

## 🏗️ Arquitectura de Software y Patrones de Diseño

El repositorio está diseñado bajo una **arquitectura multi-módulo desacoplada**, facilitando la reutilización de código, el aislamiento de dependencias y la portabilidad entre sistemas operativos (Windows y Linux):

- **Gradle Multi-Project / Composite Builds**: Cada subproyecto Android y Java funciona de manera autónoma con su propio `build.gradle.kts`, `settings.gradle.kts` y Gradle Wrapper, garantizando compilaciones estables y reproducibles.
- **Estandarización de SDKs (`local.properties`)**: Configuración centralizada de las rutas del SDK de Android (`C:\Android\Sdk`) y de los entornos de ejecución OpenJDK (JDK 25 portable), eliminando conflictos de variables de entorno.
- **Separación de Responsabilidades**: Estructura MVC / MVVM en los módulos de Android y separación estricta entre lógica de negocio, persistencia de datos e interfaces gráficas.

---

## 📚 Módulos Académicos y Desglose de Prácticas

### 📱 1. Programación Multimedia y Dispositivos Móviles (`androidStudioCarlos/`)
Proyectos Android multi-módulo optimizados con Java 17 y dependencias modernas (`AppCompat 1.7.0`, `Material 1.11.0`, `ConstraintLayout 2.2.1`):
- **`:practicarparaexamen`**: Módulo de simulación y repaso intensivo para pruebas prácticas.
- **`:UD02_Calculadora`**: Calculadora nativa con lógica aritmética, manejo de eventos y tests unitarios verificados (`BUILD SUCCESSFUL`).
- **`:UD02_Dialogs` & `:UD02_Notificaciones`**: Creación de alertas modales, diálogos personalizados y notificaciones push locales.
- **`:UD02_EditText` & `:UD02_TextView`**: Manipulación de campos de entrada, validación de formularios y renderizado de texto.
- **`:UD02_Layouts`**: Maquetación avanzada empleando `ConstraintLayout`, `LinearLayout` y jerarquías adaptativas.
- **`:UD02_MiAgenda`**: Aplicación de gestión de contactos con documentación teórica adjunta (`.pdf` y `.odt`).
- **`:myApplicationMadedByAI`**: Aplicación complementaria de academia, cuestionarios y gestión de modelos de datos.

### 🗄️ 2. Acceso a Datos (`accesoADatosJavi/`)
Mecanismos de persistencia relacional y documental:
- **`BaseDatos/`**: Prácticas de JDBC y SQL (Ejercicios 05 al 11, simulacros de examen y examen oficial).
- **`XML/`**: Procesamiento XML, DOM, SAX y mapeo JAXB (`ejerciciosPracticarJAXB/` con `ejercicioUno` - Vehículos y `ejercicioDos` - Empleados, además del examen de *Stardew Valley*).
- **`Ficheros/`**: Operaciones de E/S en Java, flujos de caracteres/bytes y análisis de ficheros masivos como `elquijote.txt`.
- **`examenJavi/`**: Pruebas oficiales resueltas de SQL y XML.
- **Teoría**: Apuntes oficiales (`2_UD_Ficheros.pdf`, `3_UD_Bases_de_datos_relacionales.pdf`, `4_UD_XML.pdf`).

### ⚙️ 3. Programación de Servicios y Procesos (`ProgramacionDeServiciosYPorcesos_Jesus/`)
Concurrencia, hilos y sistemas operativos:
- **`programacionMultiproceso/` & `ApartadosDeC/`**: Programas en C (POSIX) con llamadas al sistema `fork()`, tuberías (`pipes`), y scripts de automatización en Bash y PowerShell.
- **`ejerciciosMultihilo/` & `waitNotifyAll/`**: Sincronización avanzada de hilos en Java, monitores y exclusión mutua.
- **`maquinaTragaperras/`**: Simulación interactiva en Java Swing controlada por múltiples hilos concurrentes.
- **Teoría**: Guías de sockets TCP/IP, planificación de procesos y seguridad (`sockets.pdf`, `gestion-servicios.pdf`, etc.).

### 🎨 4. Desarrollo de Interfaces (`disenoInterfacesAlex/`)
- **`eclipseSwing/DemoSwing/`**: Aplicación de escritorio Java Swing desarrollada en Eclipse para maquetación de interfaces y eventos.

### 🛠️ 5. SDKs y Entornos (`SDK_AndroidStudio/` & `SDK_Java/`)
- Kits de desarrollo locales para Windows y Linux y scripts de automatización (`instalar_sdk_java_linux.sh`).

---

## 💻 Ejemplos Técnicos y Fragmentos de Código

### A. Concurrencia y Sincronización en Java (PSP)
```java
public class MonitorEjemplo {
    private boolean turno = false;

    public synchronized void tareaProductor() throws InterruptedException {
        while (turno) {
            wait();
        }
        System.out.println("Productor ejecutando...");
        turno = true;
        notifyAll();
    }
}
```

### B. Mapeo Objeto-XML con JAXB (Acceso a Datos)
```java
@XmlRootElement(name = "empleado")
@XmlAccessorType(XmlAccessType.FIELD)
public class Empleado {
    private String nombre;
    private double salario;

    // Getters, setters y constructores
}
```

### C. Creación de Procesos con Fork en C (PSP)
```c
#include <stdio.h>
#include <unistd.h>

int main() {
    pid_t pid = fork();
    if (pid == 0) {
        printf("Proceso Hijo (PID: %d)\n", getpid());
    } else if (pid > 0) {
        printf("Proceso Padre (PID: %d)\n", getpid());
    }
    return 0;
}
```

---

## 🛠️ Requisitos del Sistema y Configuración de SDK

- **IDE Principal**: Android Studio (Jellyfish / Iguana o superior) y IntelliJ IDEA Ultimate / VS Code.
- **Kit de Desarrollo**: OpenJDK 25 (Eclipse Temurin) configurado mediante los SDKs locales del repositorio.
- **Gradle**: Gradle 9.x con soporte para Gradle Wrapper en cada subproyecto.
- **Compilador C**: GCC o Clang (para los programas POSIX de PSP).

---

## 🌳 Árbol Estructural Completo

```text
00_DAM/
├── 📂 androidStudioCarlos/                              # Módulo Android (UD02 y Exámenes)
│   ├── 📁 practicarparaexamen/                          # Simulacro de examen Android
│   ├── 📁 UD02_Calculadora/                             # Calculadora Android + JUnit
│   ├── 📁 UD02_Dialogs / Notificaciones/                # Alertas y Notificaciones Local
│   ├── 📁 UD02_EditText / TextView / Layouts/           # Controles de UI y ConstraintLayout
│   ├── 📁 UD02_MiAgenda/                                # Agenda personal y recursos ODT/PDF
│   └── 📁 myApplicationMadedByAI/                       # App de academia y cuestionarios
│
├── 📂 accesoADatosJavi/                                 # Acceso a Datos (Ficheros, SQL, XML, JAXB)
│   ├── 📁 BaseDatos/                                    # JDBC y Ejercicios 05 al 11
│   ├── 📁 XML/                                          # JAXB (ejercicioUno/dos), DOM/SAX y Stardew Valley
│   ├── 📁 Ficheros/                                     # E/S Java (elquijote.txt, numeros.txt)
│   ├── 📁 examenJavi/                                   # Exámenes prácticos SQL y XML
│   └── 📄 [Apuntes Oficiales PDF]                       # Unidades didácticas de Acceso a Datos
│
├── 📂 ProgramacionDeServiciosYPorcesos_Jesus/           # PSP (C, POSIX, Multihilos, Sockets, Swing)
│   ├── 📁 programacionMultiproceso/                     # Procesos en C, fork, tuberías y scripts
│   ├── 📁 ApartadosDeC/                                 # Teoría multiproceso, shell y llamadas al sistema
│   ├── 📁 ejerciciosMultihilo / waitNotifyAll/          # Concurrencia, Runnable y monitores Java
│   ├── 📁 maquinaTragaperras/                           # Juego Swing con hilos concurrentes
│   └── 📄 [Apuntes Oficiales PDF]                       # Sockets, Planificación de Procesos y Seguridad
│
├── 📂 disenoInterfacesAlex/                             # Desarrollo de Interfaces (Swing / Eclipse)
│   └── 📁 eclipseSwing/DemoSwing/                       # Proyecto GUI Java Swing
│
├── 📂 practicarJavaVSCode/                              # Algoritmos y lógica rápida en Java
├── 📂 SDK_AndroidStudio/                                # Build-tools, platforms y emuladores Android
├── 📂 SDK_Java/ & SDK_Java_Windows/                     # OpenJDK 25 portable (Linux y Windows)
├── 📜 instalar_sdk_java_linux.sh                        # Automatizador de JDK para Linux
├── 🚫 .gitignore                                        # Exclusiones de compilación, builds y claves .pem
├── ⚖️ LICENSE                                           # Licencia MIT
└── 📘 README.md                                         # Documentación principal del repositorio
```

---

## 🚀 Guía de Compilación y Ejecución

### 1. Clonar el Repositorio
```bash
git clone https://github.com/Andres-glitch-cell/segundoDAM.git
cd segundoDAM
```

### 2. Compilar y Ejecutar Pruebas en Proyectos Android (Gradle)
```bash
# Navegar a un módulo específico (ej. UD02_Calculadora)
cd androidStudioCarlos/UD02_Calculadora

# Ejecutar pruebas unitarias y compilación mediante Gradle Wrapper
./gradlew test
```

### 3. Ejecutar Programas en C (PSP - Multiproceso)
```bash
# Navegar a la carpeta de multiproceso en C
cd ProgramacionDeServiciosYPorcesos_Jesus/programacionMultiproceso

# Ejecutar el script de automatización en PowerShell o Bash
./ejecutar-c.ps1
```

> [!TIP]
> ✅ **Entorno Totalmente Portable:** Gracias a la configuración unificada de `local.properties` apuntando a `C:\Android\Sdk` y el soporte para Java 17, cualquier proyecto compilará al instante tanto en Android Studio como desde la terminal.

---

## 👤 Autor & Contacto

<div align="center">

<a href="https://github.com/Andres-glitch-cell">
  <img src="https://github.com/Andres-glitch-cell.png" width="130" style="border-radius:50%; box-shadow: 0 4px 12px rgba(0,0,0,0.2);" alt="Andrés Fernández"/>
</a>

### **Andrés Fernández**
*Estudiante de 2º de Desarrollo de Aplicaciones Multiplataforma (DAM)*

<p align="center">
  <a href="https://github.com/Andres-glitch-cell">
    <img src="https://img.shields.io/badge/GitHub-Andres--glitch--cell-181717?style=for-the-badge&logo=github&logoColor=white" alt="GitHub"/>
  </a>
  <a href="https://github.com/Andres-glitch-cell/segundoDAM/issues">
    <img src="https://img.shields.io/badge/Issues-Support-blue?style=for-the-badge&logo=github&logoColor=white" alt="Issues"/>
  </a>
</p>

</div>

---

<div align="center">

**⭐ Si este repositorio te ha resultado útil, no olvides dejar una estrella ⭐**

*Hecho con ☕, código y dedicación en 2º de DAM.*

</div>
