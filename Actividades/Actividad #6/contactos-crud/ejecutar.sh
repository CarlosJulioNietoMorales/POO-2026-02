#!/usr/bin/env bash
# Compila y ejecuta la aplicación (Linux / macOS). Requiere JDK 11 o superior.
set -e
cd "$(dirname "$0")"
mkdir -p out
javac -encoding UTF-8 -d out $(find src -name '*.java')
java -Dfile.encoding=UTF-8 -cp out contactos.Main "$@"
