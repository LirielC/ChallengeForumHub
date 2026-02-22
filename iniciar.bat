@echo off
echo ========================================
echo   Forum Hub - Iniciando Aplicacao
echo ========================================
echo.

echo [1/3] Verificando Java...
java -version
if %errorlevel% neq 0 (
    echo ERRO: Java nao encontrado. Instale o JDK 17 ou superior.
    pause
    exit /b 1
)
echo.

echo [2/3] Compilando projeto...
call mvnw.cmd clean install -DskipTests
if %errorlevel% neq 0 (
    echo ERRO: Falha ao compilar o projeto.
    pause
    exit /b 1
)
echo.

echo [3/3] Iniciando aplicacao...
echo.
echo ========================================
echo   Aplicacao iniciada com sucesso!
echo   URL: http://localhost:8080
echo   Swagger: http://localhost:8080/swagger-ui.html
echo ========================================
echo.
call mvnw.cmd spring-boot:run
