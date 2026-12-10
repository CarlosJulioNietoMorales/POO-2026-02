@echo off
REM Compila y ejecuta la aplicacion (Windows). Requiere JDK 11 o superior.
cd /d "%~dp0"
if not exist out mkdir out
dir /s /b src\*.java > sources.txt
javac -encoding UTF-8 -d out @sources.txt
del sources.txt
java -Dfile.encoding=UTF-8 -cp out contactos.Main %*
