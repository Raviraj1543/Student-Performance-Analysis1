@echo off
rem Start the backend JAR using the Windows short path to avoid Unicode path issues
set "JAR_PATH=%~dp0target\student-performance-backend-1.0.0.jar"
for %%I in ("%JAR_PATH%") do set "JAR_SHORT=%%~sI"
if not exist "%JAR_SHORT%" (
  echo ERROR: Backend jar not found at %JAR_PATH%
  pause
  exit /b 1
)
if defined JAVA_HOME (
  "%JAVA_HOME%\bin\java.exe" -jar "%JAR_SHORT%"
) else (
  java -jar "%JAR_SHORT%"
)
pause