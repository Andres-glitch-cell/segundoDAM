#!/usr/bin/env bash
set -euo pipefail

script_dir="$(cd -- "$(dirname -- "${BASH_SOURCE[0]}")" && pwd)"

if (($# > 1)); then
    printf 'Uso: %s [archivo.c]\n' "$0" >&2
    exit 2
fi

if (($# == 1)); then
    source_file="$1"
    if [[ "$source_file" != /* ]]; then
        if [[ ! -f "$source_file" && -f "$script_dir/$source_file" ]]; then
            source_file="$script_dir/$source_file"
        else
            source_file="$(cd -- "$(dirname -- "$source_file")" && pwd)/$(basename -- "$source_file")"
        fi
    fi
    if [[ ! -f "$source_file" || "${source_file##*.}" != c ]]; then
        printf 'No es un archivo .c válido: %s\n' "$source_file" >&2
        exit 2
    fi
else
    mapfile -t sources < <(
        find "$script_dir" \
            \( -type d \( -name .git -o -name binarios -o -name target \) -prune \) -o \
            \( -type f -name '*.c' -print \) | sort
    )

    if ((${#sources[@]} == 0)); then
        printf 'No se encontraron fuentes C dentro de %s\n' "$script_dir" >&2
        exit 1
    fi

    printf 'Selecciona el archivo C que quieres compilar y ejecutar:\n'
    for i in "${!sources[@]}"; do
        printf '%d. %s\n' "$((i + 1))" "${sources[$i]#"$script_dir"/}"
    done
    read -r -p 'Número: ' selection
    if [[ ! "$selection" =~ ^[0-9]+$ ]] ||
        ((selection < 1 || selection > ${#sources[@]})); then
        printf 'Selección no válida: %s\n' "$selection" >&2
        exit 2
    fi
    source_file="${sources[$((selection - 1))]}"
fi

source_dir="$(cd -- "$(dirname -- "$source_file")" && pwd)"
executable_name="$(basename -- "$source_file" .c)"
binary_dir="$source_dir/binarios"
binary="$binary_dir/$executable_name"

mkdir -p "$binary_dir"
printf 'Compilando: %s\n' "$source_file"
gcc -Wall -Wextra "$source_file" -o "$binary"
printf 'Ejecutando: %s\n' "$binary"
exec "$binary"
