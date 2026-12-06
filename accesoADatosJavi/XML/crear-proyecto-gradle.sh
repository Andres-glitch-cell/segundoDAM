#!/usr/bin/env bash
set -euo pipefail

usage() {
    cat <<'EOF'
Uso: bash crear-proyecto-gradle.sh NOMBRE [--profile Base|Xml|Sql|XmlSql] [--destination RUTA]

Perfiles:
  Base   Java y Gradle sin dependencias XML/SQL
  Xml    JAXB con javax
  Sql    JDBC con H2 en memoria
  XmlSql XML/JAXB y SQL/H2 (predeterminado)
EOF
}

if (($# == 1)) && [[ $1 == --help || $1 == -h ]]; then
    usage
    exit 0
fi

if (($# == 0)); then
    usage >&2
    exit 2
fi

NAME=$1
shift
PROFILE=XmlSql
DESTINATION=''

while (($# > 0)); do
    case "$1" in
        --profile|-p)
            if (($# < 2)); then
                echo "Falta el valor de --profile." >&2
                exit 2
            fi
            PROFILE=$2
            shift 2
            ;;
        --destination|-d)
            if (($# < 2)); then
                echo "Falta el valor de --destination." >&2
                exit 2
            fi
            DESTINATION=$2
            shift 2
            ;;
        --help|-h)
            usage
            exit 0
            ;;
        *)
            echo "Opcion desconocida: $1" >&2
            usage >&2
            exit 2
            ;;
    esac
done

if [[ ! $NAME =~ ^[A-Za-z0-9][A-Za-z0-9_-]*$ ]]; then
    echo "Nombre no valido. Usa letras, numeros, guion o guion bajo." >&2
    exit 2
fi

case "$PROFILE" in
    Base|Xml|Sql|XmlSql) ;;
    *)
        echo "Perfil no valido: $PROFILE" >&2
        usage >&2
        exit 2
        ;;
esac

SCRIPT_DIR=$(cd -- "$(dirname -- "${BASH_SOURCE[0]}")" && pwd)
WRAPPER_PROJECT="$SCRIPT_DIR/16_ejercicioDieciseis"
WRAPPER_JAR="$WRAPPER_PROJECT/gradle/wrapper/gradle-wrapper.jar"

for file in "$WRAPPER_PROJECT/gradlew" "$WRAPPER_PROJECT/gradlew.bat" "$WRAPPER_JAR"; do
    if [[ ! -f $file ]]; then
        echo "No se encuentra el archivo necesario para el wrapper: $file" >&2
        exit 1
    fi
done

if [[ -z $DESTINATION ]]; then
    TARGET="$SCRIPT_DIR/$NAME"
elif [[ $DESTINATION = /* ]]; then
    TARGET=$DESTINATION
else
    TARGET="$PWD/$DESTINATION"
fi

if [[ -e $TARGET ]]; then
    echo "La carpeta de destino ya existe: $TARGET" >&2
    exit 1
fi

INCLUDE_XML=false
INCLUDE_SQL=false
if [[ $PROFILE == Xml || $PROFILE == XmlSql ]]; then
    INCLUDE_XML=true
fi
if [[ $PROFILE == Sql || $PROFILE == XmlSql ]]; then
    INCLUDE_SQL=true
fi

mkdir -p -- "$(dirname -- "$TARGET")"
mkdir -- "$TARGET"
mkdir -p -- "$TARGET/gradle/wrapper" "$TARGET/src/main/java/org/example"

cp -- "$WRAPPER_PROJECT/gradlew" "$TARGET/gradlew"
cp -- "$WRAPPER_PROJECT/gradlew.bat" "$TARGET/gradlew.bat"
cp -- "$WRAPPER_JAR" "$TARGET/gradle/wrapper/gradle-wrapper.jar"
sed -i 's/\r$//' "$TARGET/gradlew"
chmod +x -- "$TARGET/gradlew"

printf "rootProject.name = '%s'\n" "$NAME" > "$TARGET/settings.gradle"

cat > "$TARGET/build.gradle" <<'EOF'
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
EOF

if $INCLUDE_XML || $INCLUDE_SQL; then
    printf '\ndependencies {\n' >> "$TARGET/build.gradle"
    if $INCLUDE_XML; then
        cat >> "$TARGET/build.gradle" <<'EOF'
    implementation 'javax.xml.bind:jaxb-api:2.3.1'
    runtimeOnly 'org.glassfish.jaxb:jaxb-runtime:2.3.1'
    runtimeOnly 'javax.activation:activation:1.1.1'
EOF
    fi
    if $INCLUDE_SQL; then
        cat >> "$TARGET/build.gradle" <<'EOF'
    runtimeOnly 'com.h2database:h2:2.3.232'
EOF
    fi
    printf '}\n' >> "$TARGET/build.gradle"
fi

cat >> "$TARGET/build.gradle" <<'EOF'

application {
    mainClass = 'org.example.App'
}
EOF

cat > "$TARGET/gradle/wrapper/gradle-wrapper.properties" <<'EOF'
distributionBase=GRADLE_USER_HOME
distributionPath=wrapper/dists
distributionUrl=https\://services.gradle.org/distributions/gradle-9.9.1-bin.zip
networkTimeout=10000
validateDistributionUrl=true
zipStoreBase=GRADLE_USER_HOME
zipStorePath=wrapper/dists
EOF

cat > "$TARGET/gradle.properties" <<'EOF'
org.gradle.jvmargs=-Xmx2g -Dfile.encoding=UTF-8
EOF

cat > "$TARGET/.gitignore" <<'EOF'
.gradle/
build/
.idea/
*.iml
EOF

JAVA_FILE="$TARGET/src/main/java/org/example/App.java"
{
    cat <<'EOF'
package org.example;

EOF
    if $INCLUDE_XML; then
        cat <<'EOF'
import javax.xml.bind.JAXBContext;
import javax.xml.bind.Marshaller;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlRootElement;
EOF
    fi
    if $INCLUDE_SQL; then
        cat <<'EOF'
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
EOF
    fi
    cat <<'EOF'

public class App {
    public static void main(String[] args) throws Exception {
        System.out.println("Proyecto Gradle listo.");
EOF
    if $INCLUDE_XML; then
        cat <<'EOF'
        JAXBContext context = JAXBContext.newInstance(Saludo.class);
        Marshaller marshaller = context.createMarshaller();
        marshaller.setProperty(Marshaller.JAXB_FORMATTED_OUTPUT, true);
        marshaller.marshal(new Saludo("XML y JAXB funcionan"), System.out);
        System.out.println();
EOF
    fi
    if $INCLUDE_SQL; then
        cat <<'EOF'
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
EOF
    fi
    cat <<'EOF'
    }
EOF
    if $INCLUDE_XML; then
        cat <<'EOF'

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
EOF
    fi
    printf '}\n'
} > "$JAVA_FILE"

echo "Proyecto creado: $TARGET"
echo "Para compilar y ejecutar:"
echo "  cd \"$TARGET\""
echo "  ./gradlew run"
if $INCLUDE_SQL; then
    echo 'La plantilla SQL usa H2 en memoria; sus datos desaparecen al cerrar la aplicacion.'
fi
