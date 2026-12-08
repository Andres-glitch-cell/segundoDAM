#!/usr/bin/env bash
set -euo pipefail

script_dir="$(cd -- "$(dirname -- "${BASH_SOURCE[0]}")" && pwd)"
template_dir="$script_dir/ejercicioDos"
project_names=()

if (($# == 0)); then
    read -r -p 'Nombres de los proyectos, separados por comas o espacios: ' input
else
    input="$*"
fi

input="${input//,/ }"
read -r -a project_names <<< "$input"

if ((${#project_names[@]} == 0)); then
    printf 'Error: indica al menos un nombre de proyecto.\n' >&2
    exit 1
fi

if [[ ! -d "$template_dir" ]]; then
    printf 'Error: no se encuentra la plantilla Gradle: %s\n' "$template_dir" >&2
    exit 1
fi

required_files=(
    "$template_dir/settings.gradle"
    "$template_dir/gradle.properties"
    "$template_dir/gradlew"
    "$template_dir/gradlew.bat"
    "$template_dir/gradle/wrapper/gradle-wrapper.jar"
    "$template_dir/gradle/libs.versions.toml"
    "$template_dir/app/build.gradle"
    "$template_dir/app/src/main/java/org/example/App.java"
    "$template_dir/app/src/test/java/org/example/AppTest.java"
)

for file in "${required_files[@]}"; do
    if [[ ! -f "$file" ]]; then
        printf 'Error: falta un archivo de la plantilla: %s\n' "$file" >&2
        exit 1
    fi
done

declare -A seen_names=()
for name in "${project_names[@]}"; do
    if [[ ! "$name" =~ ^[A-Za-z][A-Za-z0-9_-]*$ ]]; then
        printf "Error: nombre no válido: '%s'. Usa letras, números, guion o guion bajo; debe empezar por una letra.\n" "$name" >&2
        exit 1
    fi

    name_key="${name,,}"
    if [[ -n "${seen_names[$name_key]+present}" ]]; then
        printf "Error: el nombre '%s' aparece más de una vez.\n" "$name" >&2
        exit 1
    fi
    seen_names["$name_key"]=1

    destination="$script_dir/$name"
    if [[ -e "$destination" ]]; then
        printf "Error: ya existe la carpeta '%s'; no se ha sobrescrito.\n" "$destination" >&2
        exit 1
    fi
done

for name in "${project_names[@]}"; do
    destination="$script_dir/$name"
    mkdir -- "$destination"
    cp -R -- "$template_dir/gradle" "$destination/"
    cp -- "$template_dir/gradlew" "$template_dir/gradlew.bat" \
        "$template_dir/gradle.properties" "$destination/"
    chmod +x "$destination/gradlew"

    app="$destination/app"
    java_dir="$app/src/main/java/org/example"
    test_dir="$app/src/test/java/org/example"
    mkdir -p -- "$java_dir" "$app/src/main/resources" \
        "$test_dir" "$app/src/test/resources"

    cp -- "$template_dir/app/build.gradle" "$app/"
    cp -- "$template_dir/app/src/test/java/org/example/AppTest.java" "$test_dir/"

    sed "s/^rootProject.name = 'ejercicioDos'$/rootProject.name = '$name'/" \
        "$template_dir/settings.gradle" > "$destination/settings.gradle"
    sed "s/Ejercicio dos/$name/g" \
        "$template_dir/app/src/main/java/org/example/App.java" > "$java_dir/App.java"

    printf 'Proyecto creado: %s\n' "$destination"
done
