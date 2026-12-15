<div align="center">

# 🚀 Segundo DAM — Desarrollo de Aplicaciones Multiplataforma

### *Cuaderno de Bitácora, Prácticas, SDKs y Proyectos Oficiales del Curso Académico*

[![GitHub Status](https://img.shields.io/badge/Status-Activo_%26_Sincronizado-22c55e?style=for-the-badge&logo=git&logoColor=white)](https://github.com/Andres-glitch-cell/segundoDAM)
[![Licencia](https://img.shields.io/badge/Licencia-MIT-eab308?style=for-the-badge&logo=opensourceinitiative&logoColor=white)](./LICENSE)
[![Android Studio](https://img.shields.io/badge/Android_Studio-3DDC84?style=for-the-badge&logo=android-studio&logoColor=white)](./androidStudioCarlos/)
[![Kotlin](https://img.shields.io/badge/Kotlin-7F52FF?style=for-the-badge&logo=kotlin&logoColor=white)](./androidStudioCarlos/)
[![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)](./ProgramacionDeServiciosYPorcesos_Jesus/)

<br>

<img src="https://skillicons.dev/icons?i=java,kotlin,gradle,mysql,git,vscode,idea,bash,linux,windows,c" alt="Tecnologías principales"/>

<br>

[📚 Asignaturas](#-asignaturas-y-módulos) •
[📱 Android & Multimedia](#-1-programación-multimedia-y-dispositivos-móviles-androidstudiocarlos) •
[🗄️ Acceso a Datos](#-2-acceso-a-datos-accesoadatosjavi) •
[⚙️ Servicios y Procesos](#-3-programación-de-servicios-y-procesos-programaciondeserviciosyporcesos_jesus) •
[🛠️ Entornos & SDKs](#-5-entornos-de-desarrollo-y-sdks-locales) •
[🌳 Árbol Estructural](#-árbol-estructural-del-proyecto) •
[🚀 Guía Rápida](#-guía-de-inicio-rápido) •
[👤 Autor](#-autor--contacto)

</div>

---

> [!NOTE]
> 💡 **Bienvenido al repositorio central de 2º de DAM.** Este espacio agrupa de forma estructurada todo el código fuente, prácticas de programación multimedia, gestión de bases de datos, XML, ficheros, concurrencia en Java y C, interfaces de escritorio, simulacros de examen y kits de desarrollo (SDKs) locales para Windows y Linux.

---

## 📊 Resumen Técnico del Repositorio

| Categoría / Módulo | Tecnologías & Herramientas | Contenido Principal |
| :--- | :--- | :--- |
| **📱 Programación Multimedia** | Kotlin, Jetpack Compose, XML, Gradle | Aplicaciones Android multi-módulo (UD02: Calculadora, Dialogs, EditText, Layouts, MiAgenda, TextView y módulo de simulacros `practicarparaexamen`). |
| **🗄️ Acceso a Datos** | JDBC, SQL, JAXB, DOM/SAX, Java I/O | Conexión a bases de datos relacionales, procesamiento de XML, lectura/escritura de ficheros y exámenes. |
| **⚙️ Servicios y Procesos** | Java Threads, Multiproceso en C (`fork`, pipes), Java Swing | Concurrencia, sincronización (Wait/Notify), Sockets, simulación de máquina tragaperras y procesos del sistema. |
| **🎨 Desarrollo de Interfaces** | Java Swing, Eclipse | Aplicaciones de escritorio con Swing y control de eventos. |
| **🛠️ SDKs y Entornos** | OpenJDK 25, Android SDK | SDKs locales de Java (Windows/Linux) y Android Studio configurados para portabilidad. |

---

## 📚 Asignaturas y Módulos

<details open>
<summary><b>📱 1. Programación Multimedia y Dispositivos Móviles (`androidStudioCarlos/`)</b></summary>

<br>

Desarrollo avanzado de aplicaciones móviles para Android estructuradas en Gradle:
- **`:practicarparaexamen`**: Módulo integral de repaso y preparación para exámenes prácticos Android.
- **`:UD02_Calculadora`**: Aplicación de calculadora nativa en Java/Kotlin con validación de estados y pruebas unitarias verificadas (`BUILD SUCCESSFUL`).
- **`:UD02_Dialogs`**: Implementación de cuadros de diálogo y notificaciones emergentes.
- **`:UD02_EditText`**: Gestión avanzada de campos de texto y eventos de usuario.
- **`:UD02_Layouts`**: Maquetación profesional empleando `ConstraintLayout`, `LinearLayout` y jerarquías de vistas.
- **`:UD02_MiAgenda`**: Aplicación de gestión de contactos y eventos con apuntes teóricos adjuntos (`.odt` y `.pdf`).
- **`:UD02_TextView`**: Manipulación de componentes de texto, estilos y recursos de interfaz.

</details>

<details>
<summary><b>🗄️ 2. Acceso a Datos (`accesoADatosJavi/`)</b></summary>

<br>

Mecanismos de persistencia y gestión de información:
- **`BaseDatos/`**: Prácticas de JDBC y bases de datos relacionales (Ejercicios 05 a 11, simulacros de examen y examen oficial).
- **`XML/`**: Procesamiento de documentos XML, parsers y mapeo JAXB (ejercicios 12 a 17, examen de Stardew Valley).
- **`Ficheros/`**: Operaciones de E/S en Java, flujos y análisis de textos grandes (`elquijote.txt`).
- **`examenJavi/`**: Soluciones y proyectos prácticos de examen para SQL y XML.
- **Documentación Teórica**: Apuntes oficiales (`2_UD_Ficheros.pdf`, `3_UD_Bases_de_datos_relacionales.pdf`, `4_UD_XML.pdf`).

</details>

<details>
<summary><b>⚙️ 3. Programación de Servicios y Procesos (`ProgramacionDeServiciosYPorcesos_Jesus/`)</b></summary>

<br>

Concurrencia, hilos, procesos del sistema operativo y redes:
- **`programacionMultiproceso/` & `ApartadosDeC/`**: Programas en C gestionando procesos, llamadas al sistema (`fork`), tuberías (`pipes`) y scripts de ejecución automatizada en Bash y PowerShell.
- **`ejerciciosMultihilo/` & `waitNotifyAll/`**: Gestión avanzada de hilos en Java, patrones de sincronización y exclusión mutua.
- **`maquinaTragaperras/`**: Simulación gráfica interactiva en Java Swing empleando hilos independientes para cada rodillo.
- **Documentación Teórica**: Apuntes sobre planificación de procesos, sockets TCP/IP, programación segura y gestión de servicios (`sockets.pdf`, `gestion-servicios.pdf`, etc.).

</details>

<details>
<summary><b>🎨 4. Desarrollo de Interfaces (`disenoInterfacesAlex/`)</b></summary>

<br>

- **`eclipseSwing/DemoSwing/`**: Proyecto de escritorio desarrollado en Eclipse utilizando componentes Java Swing para maquetación de interfaces gráficas.

</details>

<details>
<summary><b>🛠️ 5. Entornos de Desarrollo y SDKs Locales</b></summary>

<br>

- **`SDK_AndroidStudio/`**: Herramientas y plataformas de Android SDK integradas para compilación offline.
- **`SDK_Java/` & `SDK_Java_Windows/`**: Entornos Java (OpenJDK) configurados para Windows y Linux.
- **`instalar_sdk_java_linux.sh`**: Script automatizado para desplegar Eclipse Temurin JDK en entornos Linux.

</details>

---

## 🌳 Árbol Estructural del Proyecto

```text
00_DAM/
├── 📂 androidStudioCarlos/                      # Aplicaciones Android Multi-módulo
│   ├── 📁 practicarparaexamen/                  # Módulo de preparación de exámenes Android
│   ├── 📁 UD02_Calculadora/                     # Calculadora Android (+ Tests unitarios)
│   ├── 📁 UD02_Dialogs/                         # Cuadros de diálogo y alertas
│   ├── 📁 UD02_EditText/                        # Controles de entrada de texto
│   ├── 📁 UD02_Layouts/                         # Prácticas con ConstraintLayout
│   ├── 📁 UD02_MiAgenda/                        # Agenda personal y documentación UD02
│   └── 📁 UD02_TextView/                        # Componentes de texto y vistas
│
├── 📂 accesoADatosJavi/                         # Acceso a Datos (Ficheros, SQL, XML, JAXB)
│   ├── 📁 BaseDatos/                            # Conectividad JDBC y ejercicios 05-11
│   ├── 📁 XML/                                  # Procesamiento XML, JAXB y examen Stardew Valley
│   ├── 📁 Ficheros/                             # E/S de ficheros Java (elquijote.txt)
│   ├── 📁 examenJavi/                           # Pruebas de examen oficial SQL / XML
│   └── 📄 [Apuntes en PDF]                      # UD Ficheros, Bases de datos y XML
│
├── 📂 ProgramacionDeServiciosYPorcesos_Jesus/   # Procesos, Multihilos, C y Swing
│   ├── 📁 programacionMultiproceso/             # Procesos en C, fork y tuberías
│   ├── 📁 ApartadosDeC/                         # Apuntes y códigos en C
│   ├── 📁 ejerciciosMultihilo/                  # Hilos y concurrencia en Java
│   ├── 📁 waitNotifyAll/                        # Sincronización y monitores
│   ├── 📁 maquinaTragaperras/                   # Swing GUI con hilos concurrentes
│   └── 📄 [Apuntes en PDF]                      # Sockets, Planificación y Seguridad
│
├── 📂 disenoInterfacesAlex/                     # Desarrollo de Interfaces
│   └── 📁 eclipseSwing/                         # Proyecto Java Swing Demo (Eclipse)
│
├── 📂 SDK_AndroidStudio/                        # Plataformas y Build-Tools de Android
├── 📂 SDK_Java/ & SDK_Java_Windows/             # OpenJDK / JDK 25 local para Windows y Linux
├── 📜 instalar_sdk_java_linux.sh                # Script de instalación Java Linux
├── 🚫 .gitignore                                # Exclusiones de compilación y binarios
├── ⚖️ LICENSE                                   # Licencia MIT
└── 📘 README.md                                 # Documentación principal
```

---

## 🌿 Gestión de Ramas & Git Workflow

El control de versiones se gestiona mediante un flujo estructurado para asegurar la estabilidad y limpieza del repositorio:

```mermaid
gitGraph
    commit id: "Init Repo"
    branch Andres
    checkout Andres
    commit id: "Android UD02 & practicarparaexamen"
    commit id: "Acceso a Datos & XML"
    commit id: "PSP Concurrency & Swing"
    checkout main
    merge Andres id: "Release 2º DAM"
    commit id: "Production Ready"
```

| Rama | Propósito Principal |
| :--- | :--- |
| **`main`** | Rama principal estable con las entregas oficiales y proyectos limpios. |
| **`Andres`** | Rama de trabajo personal para desarrollo diario y pruebas locales. |

---

## 🚀 Guía de Inicio Rápido

```bash
# 1. Clonar el repositorio completo
git clone https://github.com/Andres-glitch-cell/segundoDAM.git

# 2. Navegar al directorio del módulo deseado (ej. Examen Android)
cd 00_DAM/androidStudioCarlos/practicarparaexamen

# 3. Compilar y verificar con Gradle Wrapper
./gradlew test
```

> [!TIP]
> ✅ **Verificación de SDKs y Compilación:** Los SDKs de Java (Windows/Linux) y Android Studio están integrados y excluidos correctamente en `.gitignore`, permitiendo compilaciones estables en cualquier entorno.

---

## 👤 Autor & Contacto

<div align="center">

<a href="https://github.com/Andres-glitch-cell">
  <img src="https://github.com/Andres-glitch-cell.png" width="120" style="border-radius:50%" alt="Andrés Fernández"/>
</a>

### **Andrés Fernández**
*Estudiante de 2º de Desarrollo de Aplicaciones Multiplataforma (DAM)*

[![GitHub Profile](https://img.shields.io/badge/GitHub-Andres--glitch--cell-181717?style=for-the-badge&logo=github&logoColor=white)](https://github.com/Andres-glitch-cell)
[![Email](https://img.shields.io/badge/Contacto-GitHub_Issues-blue?style=for-the-badge&logo=github&logoColor=white)](https://github.com/Andres-glitch-cell/segundoDAM/issues)

</div>

---

## 📄 Licencia

Este proyecto se distribuye bajo los términos de la **Licencia MIT**. Consulta el archivo [LICENSE](./LICENSE) para más información.

<div align="center">

**⭐ Si este repositorio te ha resultado útil, no olvides dejar una estrella ⭐**

*Hecho con ☕, código y dedicación en 2º de DAM.*

</div>
