@echo off
cd /d "c:\Users\nouha\Desktop\rapport_java\TP5.swing"

REM Construction du classpath
setlocal enabledelayedexpansion
set CLASSPATH=build\classes
for %%f in (lib\*.jar) do set CLASSPATH=!CLASSPATH!;%%f

REM Lancer l'application
"C:\Program Files\Java\jdk1.8.0_261\bin\java" -cp "%CLASSPATH%" iot.main.Main
