<div align="center">

# 🚀 2º de Desarrollo de Aplicaciones Multiplataforma (DAM)

### *Cuaderno de Bitácora, Prácticas, SDKs, Apuntes Teóricos y Proyectos Académicos Oficiales*

<p align="center">
  <img src="https://img.shields.io/badge/Status-Activo_%26_Optimized-22c55e?style=for-the-badge&logo=git&logoColor=white" alt="Status"/>
  <img src="https://img.shields.io/badge/License-MIT-eab308?style=for-the-badge&logo=opensourceinitiative&logoColor=white" alt="License"/>
  <img src="https://img.shields.io/badge/Gradle-02303A?style=for-the-badge&logo=gradle&logoColor=white" alt="Gradle"/>
  <img src="https://img.shields.io/badge/Android_Studio-3DDC84?style=for-the-badge&logo=android-studio&logoColor=white" alt="Android Studio"/>
</p>

<p align="center">
  <img src="https://img.shields.io/badge/Kotlin-7F52FF?style=for-the-badge&logo=kotlin&logoColor=white" alt="Kotlin"/>
  <img src="https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white" alt="Java"/>
  <img src="https://img.shields.io/badge/C-A8B9CC?style=for-the-badge&logo=c&logoColor=white" alt="C Language"/>
  <img src="https://img.shields.io/badge/MySQL-4479A1?style=for-the-badge&logo=mysql&logoColor=white" alt="MySQL"/>
  <img src="https://img.shields.io/badge/Git-F05032?style=for-the-badge&logo=git&logoColor=white" alt="Git"/>
</p>

<br>

<img src="https://skillicons.dev/icons?i=java,kotlin,gradle,mysql,git,vscode,idea,bash,linux,windows,c,androidstudio" alt="Tecnologías principales"/>

<br>

[📖 Descripción General](#-descripción-general-del-curso) •
[📚 Asignaturas & Módulos](#-asignaturas-y-módulos-especializados-detallados) •
[📱 Multimedia y Android](#-1-programación-multimedia-y-dispositivos-móviles-androidstudiocarlos) •
[🗄️ Acceso a Datos](#-2-acceso-a-datos-accesoadatosjavi) •
[⚙️ Servicios y Procesos](#-3-programación-de-servicios-y-procesos-programaciondeserviciosyporcesos_jesus) •
[🎨 Interfaces de Escritorio](#-4-desarrollo-de-interfaces-disenointerfacesalex) •
[🛠️ SDKs y Entornos](#-5-entornos-de-desarrollo-y-sdks-locales) •
[🌳 Árbol Estructural](#-árbol-estructural-completo) •
[🚀 Guía de Compilación](#-guía-de-compilación-y-ejecución)

</div>

---

## 📖 Descripción General del Curso

Bienvenido al **repositorio centralizado y unificado de 2º de Desarrollo de Aplicaciones Multiplataforma (DAM)**. Este espacio ha sido diseñado para albergar, estructurar y documentar todo el código fuente, las prácticas de laboratorio, los simulacros de examen, la documentación teórica en PDF y las herramientas de automatización desarrolladas durante el curso académico.

El repositorio está organizado siguiendo estándares profesionales de ingeniería de software, utilizando una estructura multi-módulo en Gradle, separación estricta de responsabilidades por asignaturas, gestión de entornos de desarrollo portables (SDKs locales para Windows y Linux) y control de versiones mediante Git.

---

## 📊 Resumen Técnico y Arquitectura del Proyecto

<table align="center" width="100%">
  <thead>
    <tr>
      <th align="center">Módulo / Asignatura</th>
      <th align="center">Directorio Raíz</th>
      <th align="center">Tecnologías Clave</th>
      <th align="center">Contenido Destacado</th>
    </tr>
  </thead>
  <tbody>
    <tr>
      <td align="center"><b>📱 Programación Multimedia</b></td>
      <td align="center"><code>androidStudioCarlos/</code></td>
      <td align="center">Kotlin, Jetpack Compose, XML, Gradle</td>
      <td align="left">Apps Android multi-módulo (UD02: Calculadora, Dialogs, EditText, Layouts, MiAgenda, TextView, Notificaciones y módulo de simulacros <code>practicarparaexamen</code>).</td>
    </tr>
    <tr>
      <td align="center"><b>🗄️ Acceso a Datos</b></td>
      <td align="center"><code>accesoADatosJavi/</code></td>
      <td align="center">JDBC, SQL, JAXB, DOM/SAX, I/O</td>
      <td align="left">Conectividad a bases de datos relacionales, mapeo de XML con JAXB, manipulación de ficheros de texto (El Quijote) y exámenes oficiales.</td>
    </tr>
    <tr>
      <td align="center"><b>⚙️ Servicios y Procesos</b></td>
      <td align="center"><code>ProgramacionDeServiciosYPorcesos_Jesus/</code></td>
      <td align="center">C (POSIX), Java Threads, Swing</td>
      <td align="left">Multiproceso con <code>fork</code> y pipes en C, hilos concurrentes en Java, sincronización con <code>wait/notify</code> y máquina tragaperras interactiva.</td>
    </tr>
    <tr>
      <td align="center"><b>🎨 Desarrollo de Interfaces</b></td>
      <td align="center"><code>disenoInterfacesAlex/</code></td>
      <td align="center">Java Swing, Eclipse</td>
      <td align="left">Diseño y maquetación de aplicaciones de escritorio con Java Swing y gestión de eventos de usuario.</td>
    </tr>
    <tr>
      <td align="center"><b>🛠️ SDKs y Entornos</b></td>
      <td align="center"><code>SDK_AndroidStudio/</code> & <code>SDK_Java/</code></td>
      <td align="center">OpenJDK 25, Android SDK</td>
      <td align="left">Kits de desarrollo de software locales para Windows y Linux y scripts de automatización.</td>
    </tr>
  </tbody>
</table>

---

## 📚 Asignaturas y Módulos Especializados (Detalle Exhaustivo)

<details open>
<summary><b>📱 1. Programación Multimedia y Dispositivos Móviles (`androidStudioCarlos/`)</b></summary>

<br>

Este módulo contiene el desarrollo completo de aplicaciones móviles para la plataforma Android, configuradas con Gradle, soporte para **Java 17**, y librerías actualizadas (`AppCompat 1.7.0`, `Material 1.11.0`, `ConstraintLayout 2.2.1`):

- **`:practicarparaexamen`**: Módulo integral de preparación y simulacros de examen Android. Incluye actividades personalizadas, flujos de navegación y estructuras de layouts optimizadas.
- **`:UD02_Calculadora`**: Aplicación de calculadora nativa desarrollada en Java/Kotlin. Implementa lógica aritmética robusta, validación de estados en pantalla y tests unitarios automatizados (`testDebugUnitTest`).
- **`:UD02_Dialogs` & `:UD02_Notificaciones`**: Ejercicios prácticos sobre la creación de cuadros de diálogo modales, alertas personalizadas y el lanzamiento de notificaciones push locales en Android.
- **`:UD02_EditText` & `:UD02_TextView`**: Gestión avanzada de componentes de texto, captura de entradas de usuario, formateo dinámico y restricciones de entrada.
- **`:UD02_Layouts` & `:UD02_Layouts_y_TextView`**: Maquetación profesional de interfaces empleando `ConstraintLayout`, `LinearLayout`, `FrameLayout` y optimización de jerarquías de vistas.
- **`:UD02_MiAgenda`**: Aplicación completa de gestión de contactos y eventos personales, acompañada de documentación teórica en formato `.pdf` y `.odt`.

</details>

<details>
<summary><b>🗄️ 2. Acceso a Datos (`accesoADatosJavi/`)</b></summary>

<br>

Agrupa todos los mecanismos de persistencia, consulta y serialización de información:
- **`BaseDatos/`**: Prácticas enfocadas en la conectividad JDBC con bases de datos relacionales (MySQL/SQLite). Contiene desde el ejercicio 05 hasta el 11, simulacros de examen y el examen oficial resuelto.
- **`XML/`**: Procesamiento de ficheros XML, validación de esquemas, uso de parsers DOM y SAX, y mapeo avanzado de objetos Java a XML mediante la API **JAXB** (`ejerciciosPracticarJAXB/` con los subproyectos `ejercicioUno` de vehículos y `ejercicioDos` de empleados, además del examen de *Stardew Valley*).
- **`Ficheros/`**: Prácticas de E/S en Java utilizando flujos de caracteres y bytes (`FileReader`, `BufferedReader`, `PrintWriter`), procesando archivos auxiliares como `origen.txt`, `numeros.txt` y el análisis de la obra completa `elquijote.txt`.
- **`examenJavi/`**: Estructuras y soluciones para exámenes prácticos de SQL y XML.
- **`componentesDeAccesoDeDatos/` & Apuntes**: Unidades didácticas oficiales en PDF (`2_UD_Ficheros.pdf`, `3_UD_Bases_de_datos_relacionales.pdf`, `4_UD_XML.pdf`).

</details>

<details>
<summary><b>⚙️ 3. Programación de Servicios y Procesos (`ProgramacionDeServiciosYPorcesos_Jesus/`)</b></summary>

<br>

Estudio de la concurrencia, la programación multihilo, la gestión de procesos a bajo nivel y las comunicaciones en red:
- **`programacionMultiproceso/` & `ApartadosDeC/`**: Programas desarrollados en lenguaje C bajo estándares POSIX. Incluyen la creación de procesos con llamadas al sistema `fork()`, comunicación entre procesos mediante tuberías (`pipes`), y scripts ejecutables tanto en Bash (`ejecutar-c.sh`) como en PowerShell (`ejecutar-c.ps1`).
- **`ejerciciosMultihilo/` & `waitNotifyAll/`**: Creación, ciclo de vida y sincronización de hilos en Java. Implementación de patrones de exclusión mutua, monitores y el mecanismo clásico `wait()` / `notifyAll()`.
- **`maquinaTragaperras/`**: Simulación interactiva avanzada desarrollada en Java Swing donde múltiples hilos controlan de forma concurrente el giro independiente de los rodillos gráficos y la lógica de premios.
- **`examenJesusC/` & `practicaTresJesus/`**: Prácticas evaluables y exámenes en C (`trabajador.c`, `concurso.c`).
- **Apuntes Teóricos**: Guías completas en PDF sobre planificación de procesos (`t1-planificacionProcesos.pdf`), programación de servicios, sockets TCP/IP (`sockets.pdf`) y programación segura.

</details>

<details>
<summary><b>🎨 4. Desarrollo de Interfaces (`disenoInterfacesAlex/`)</b></summary>

<br>

- **`eclipseSwing/DemoSwing/`**: Proyecto de escritorio desarrollado originalmente en el entorno Eclipse. Implementa interfaces gráficas basadas en **Java Swing**, gestión de componentes visuales (paneles, tablas, botones) y manejo de eventos orientados a objetos.

</details>

<details>
<summary><b>🛠️ 5. Entornos de Desarrollo y SDKs Locales</b></summary>

<br>

- **`SDK_AndroidStudio/`**: Plataformas de compilación (`platforms/android-34`, `android-35`, `android-36`), emuladores y herramientas de compilación (`build-tools`).
- **`SDK_Java/` & `SDK_Java_Windows/`**: Distribuciones locales de OpenJDK (JDK 25 / Eclipse Temurin) preparadas para garantizar la portabilidad total del entorno de desarrollo sin dependencias globales en el sistema operativo.
- **`instalar_sdk_java_linux.sh`**: Script automatizado para la descarga y configuración del JDK en sistemas operativos basados en Linux.

</details>

---

## 🌳 Árbol Estructural Completo del Proyecto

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

## 🌿 Gestión de Ramas & Git Workflow

El control de versiones se gestiona mediante un flujo estructurado para garantizar la estabilidad y limpieza del repositorio:

```mermaid
gitGraph
    commit id: "Init Repo"
    branch organizacion-proyecto
    checkout organizacion-proyecto
    commit id: "Android SDK & Gradle Harmonization"
    commit id: "Professional README & Audit Report"
    commit id: "Dependency Upgrades (Java 17, Material 1.11)"
    checkout main
    merge organizacion-proyecto id: "Merge Prod"
    commit id: "Stable Release"
```

| Rama | Propósito Principal |
| :--- | :--- |
| **`main`** | Rama principal estable con las entregas oficiales y proyectos limpios. |
| **`organizacion-proyecto`** | Rama de trabajo avanzada con optimizaciones estructurales, SDKs integrados y dependencias actualizadas al día. |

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
