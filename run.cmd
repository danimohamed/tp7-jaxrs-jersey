@echo off
REM TP7 runner - Spring Boot 3.2 + Jersey (JAX-RS) + H2 (port 8082)
setlocal
cd /d "%~dp0"
mvn -q -B package -DskipTests
if errorlevel 1 exit /b 1
java -jar target\ms-banque-jaxrs.jar
endlocal
