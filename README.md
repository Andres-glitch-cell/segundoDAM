<div align="center">

# 🚀 2º de Desarrollo de Aplicaciones Multiplataforma (DAM)

### *Repositorio Académico Oficial • Cuaderno de Bitácora, Prácticas, SDKs y Proyectos Avanzados*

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

<img src="https://skillicons.dev/icons?i=java,kotlin,gradle,mysql,git,vscode,idea,bash,linux,windows,c,androidstudio" alt="Tecnologías y herramientas"/>

<br>

[📚 Módulos del Curso](#-asignaturas-y-módulos-especializados) •
[📱 Android & Kotlin](#-1-programación-multimedia-y-dispositivos-móviles-androidstudiocarlos) •
[🗄️ Acceso a Datos](#-2-acceso-a-datos-accesoadatosjavi) •
[⚙️ Servicios y Procesos](#-3-programación-de-servicios-y-procesos-programaciondeserviciosyporcesos_jesus) •
[🛠️ SDKs & Entornos](#-5-entornos-de-desarrollo-y-sdks-locales) •
[🚀 Guía Rápida](#-guía-de-inicio-rápido)

</div>

---

> [!NOTE]
> 💡 **Repositorio Centralizado de 2º DAM.** Este proyecto agrupa de forma modular todo el desarrollo de aplicaciones móviles con Android Studio, conectividad a bases de datos relacionales y XML/JAXB, programación concurrente y de servicios en Java y C, interfaces de escritorio con Swing, y entornos SDK portables.

---

## 📊 Arquitectura y Métricas del Repositorio

<table align="center" width="100%">
  <thead>
    <tr>
      <th align="center">Módulo / Asignatura</th>
      <th align="center">Tecnología Principal</th>
      <th align="center">Enfoque Técnico</th>
      <th align="center">Estado Gradle</th>
    </tr>
  </thead>
  <tbody>
    <tr>
      <td align="center"><b>📱 Programación Multimedia</b></td>
      <td align="center">Kotlin / XML / Compose</td>
      <td align="left">Apps móviles multi-módulo UD02 y simulacros de examen (`practicarparaexamen`).</td>
      <td align="center">✅ <code>BUILD SUCCESSFUL</code></td>
    </tr>
    <tr>
      <td align="center"><b>🗄️ Acceso a Datos</b></td>
      <td align="center">JDBC / SQL / JAXB / I/O</td>
      <td align="left">Persistencia relacional, parsers XML y gestión avanzada de ficheros.</td>
      <td align="center">✅ <code>Verificado</code></td>
    </tr>
    <tr>
      <td align="center"><b>⚙️ Servicios y Procesos</b></td>
      <td align="center">C (POSIX) / Java Threads / Swing</td>
      <td align="left">Multiproceso, tuberías, sockets, hilos concurrentes y UI interactiva.</td>
      <td align="center">✅ <code>Verificado</code></td>
    </tr>
    <tr>
      <td align="center"><b>🎨 Desarrollo de Interfaces</b></td>
      <td align="center">Java Swing / Eclipse</td>
      <td align="left">Maquetación de aplicaciones de escritorio y control de eventos.</td>
      <td align="center">✅ <code>Estable</code></td>
    </tr>
  </tbody>
</table>

---

## 📚 Asignaturas y Módulos Especializados

<details open>
<summary><b>📱 1. Programación Multimedia y Dispositivos Móviles (`androidStudioCarlos/`)</b></summary>

<br>

Desarrollo nativo Android estructurado en Gradle con soporte para Java 17 y librerías actualizadas (`AppCompat 1.7.0`, `Material 1.11.0`, `ConstraintLayout 2.2.1`):
- **`:practicarparaexamen`**: Módulo integral de repaso y simulacros prácticos para exámenes Android.
- **`:UD02_Calculadora`**: Calculadora nativa con gestión de estados y pruebas unitarias (`testDebugUnitTest`).
- **`:UD02_Dialogs` & `:UD02_Notificaciones`**: Cuadros de diálogo, alertas y notificaciones push locales.
- **`:UD02_EditText` & `:UD02_TextView`**: Controles de entrada, validación y renderizado de texto avanzado.
- **`:UD02_Layouts`**: Diseños complejos con `ConstraintLayout`, `LinearLayout` y adaptación de vistas.
- **`:UD02_MiAgenda`**: Aplicación de gestión de contactos con recursos teóricos adjuntos.

</details>

<details>
<summary><b>🗄️ 2. Acceso a Datos (`accesoADatosJavi/`)</b></summary>

<br>

Mecanismos de persistencia, bases de datos y serialización:
- **`BaseDatos/`**: Prácticas de JDBC, SQL, consultas avanzadas (Ejercicios 05 a 11, simulacros y examen oficial).
- **`XML/`**: Procesamiento de estructuras XML, parsers DOM/SAX y mapeo objeto-XML con JAXB (ejercicios 12-17 y Stardew Valley).
- **`Ficheros/`**: Operaciones de E/S en Java, flujos de bytes/caracteres y análisis de grandes volúmenes de texto (`elquijote.txt`).
- **`examenJavi/`**: Soluciones completas para exámenes oficiales de SQL y XML.
- **Apuntes Teóricos**: Unidades didácticas en PDF (`2_UD_Ficheros.pdf`, `3_UD_Bases_de_datos_relacionales.pdf`, `4_UD_XML.pdf`).

</details>

<details>
<summary><b>⚙️ 3. Programación de Servicios y Procesos (`ProgramacionDeServiciosYPorcesos_Jesus/`)</b></summary>

<br>

Concurrencia, sistemas operativos y redes:
- **`programacionMultiproceso/` & `ApartadosDeC/`**: Programas en C gestionando llamadas al sistema (`fork`), tuberías (`pipes`), y scripts multiplataforma en Bash y PowerShell.
- **`ejerciciosMultihilo/` & `waitNotifyAll/`**: Creación y sincronización de hilos en Java, monitores y exclusión mutua.
- **`maquinaTragaperras/`**: Simulación interactiva en Java Swing con hilos independientes por rodillo.
- **Apuntes Teóricos**: Unidades sobre sockets TCP/IP, planificación de procesos y programación segura.

</details>

<details>
<summary><b>🎨 4. Desarrollo de Interfaces (`disenoInterfacesAlex/`)</b></summary>

<br>

- **`eclipseSwing/DemoSwing/`**: Aplicación de escritorio desarrollada en Eclipse empleando Java Swing para el diseño y control de interfaces gráficas.

</details>

<details>
<summary><b>🛠️ 5. Entornos de Desarrollo y SDKs Locales</b></summary>

<br>

- **`SDK_AndroidStudio/`**: Plataformas, emuladores y build-tools de Android integradas.
- **`SDK_Java/` & `SDK_Java_Windows/`**: OpenJDK (JDK 25) configurados para entornos portables en Linux y Windows.
- **`instalar_sdk_java_linux.sh`**: Script Bash para instalación automática de JDK en Linux.

</details>

---

## 🌳 Árbol Estructural del Proyecto

```text
00_DAM/
├── 📂 androidStudioCarlos/                      # Aplicaciones Android Multi-módulo
│   ├── 📁 practicarparaexamen/                  # Módulo de simulación de examen
│   ├── 📁 UD02_Calculadora/                     # Calculadora Android + Tests
│   ├── 📁 UD02_Dialogs / Notificaciones/        # Alertas y notificaciones locales
│   ├── 📁 UD02_EditText / TextView / Layouts/   # Controles UI y maquetación
│   └── 📁 UD02_MiAgenda/                        # Agenda personal y documentación
│
├── 📂 accesoADatosJavi/                         # Acceso a Datos (SQL, XML, JAXB, I/O)
│   ├── 📁 BaseDatos/                            # JDBC y ejercicios 05-11
│   ├── 📁 XML/                                  # JAXB, parsers y Stardew Valley
│   ├── 📁 Ficheros/                             # E/S Java y elquijote.txt
│   └── 📁 examenJavi/                           # Pruebas oficiales SQL / XML
│
├── 📂 ProgramacionDeServiciosYPorcesos_Jesus/   # PSP (C, Multihilos, Sockets, Swing)
│   ├── 📁 programacionMultiproceso/             # Procesos POSIX, fork y pipes en C
│   ├── 📁 ejerciciosMultihilo / waitNotifyAll/  # Sincronización y monitores Java
│   └── 📁 maquinaTragaperras/                   # Java Swing GUI con hilos
│
├── 📂 disenoInterfacesAlex/                     # Desarrollo de Interfaces (Swing)
├── 📂 SDK_AndroidStudio/ & SDK_Java/            # SDKs locales y OpenJDK 25
├── 🚫 .gitignore                                # Exclusiones de compilación y binarios
├── ⚖️ LICENSE                                   # Licencia MIT
└── 📘 README.md                                 # Documentación principal
```

---

## 🌿 Gestión de Ramas & Git Workflow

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

| Rama | Propósito |
| :--- | :--- |
| **`main`** | Rama principal de producción y entregas oficiales. |
| **`organizacion-proyecto`** | Rama activa con optimizaciones estructurales, SDKs y dependencias al día. |

---

## 🚀 Guía de Inicio Rápido

```bash
# 1. Clonar el repositorio
git clone https://github.com/Andres-glitch-cell/segundoDAM.git

# 2. Navegar al módulo de Android deseado (ej. Calculadora)
cd 00_DAM/androidStudioCarlos/UD02_Calculadora

# 3. Compilar y verificar pruebas con Gradle
./gradlew test
```

> [!TIP]
> ✅ **Entorno Optimizado:** Todos los módulos Gradle de Android cuentan con `local.properties` estandarizado a `C:\Android\Sdk` y soporte completo para Java 17, asegurando compilaciones impecables en cualquier equipo.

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
