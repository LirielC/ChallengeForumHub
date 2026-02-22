
# Script PowerShell para iniciar o Forum Hub

Write-Host "========================================" -ForegroundColor Cyan
Write-Host "   Forum Hub - Iniciando Aplicacao" -ForegroundColor Cyan
Write-Host "========================================" -ForegroundColor Cyan
Write-Host ""

# Verificar Java
Write-Host "[1/4] Verificando Java..." -ForegroundColor Yellow
try {
    $javaVersion = java -version 2>&1 | Select-String "version"
    Write-Host "✓ Java encontrado: $javaVersion" -ForegroundColor Green
} catch {
    Write-Host "✗ ERRO: Java nao encontrado. Instale o JDK 17 ou superior." -ForegroundColor Red
    exit 1
}
Write-Host ""

# Verificar MySQL
Write-Host "[2/4] Verificando MySQL..." -ForegroundColor Yellow
$mysqlRunning = Get-Process mysqld -ErrorAction SilentlyContinue
if ($mysqlRunning) {
    Write-Host "✓ MySQL esta rodando" -ForegroundColor Green
} else {
    Write-Host "⚠ AVISO: MySQL pode nao estar rodando. Verifique o servico." -ForegroundColor Yellow
}
Write-Host ""

# Compilar projeto
Write-Host "[3/4] Compilando projeto..." -ForegroundColor Yellow
& .\mvnw.cmd clean install -DskipTests
if ($LASTEXITCODE -ne 0) {
    Write-Host "✗ ERRO: Falha ao compilar o projeto." -ForegroundColor Red
    exit 1
}
Write-Host "✓ Projeto compilado com sucesso!" -ForegroundColor Green
Write-Host ""

# Iniciar aplicação
Write-Host "[4/4] Iniciando aplicacao..." -ForegroundColor Yellow
Write-Host ""
Write-Host "========================================" -ForegroundColor Green
Write-Host "   Aplicacao iniciada com sucesso!" -ForegroundColor Green
Write-Host "   URL: http://localhost:8080" -ForegroundColor White
Write-Host "   Swagger: http://localhost:8080/swagger-ui.html" -ForegroundColor White
Write-Host "========================================" -ForegroundColor Green
Write-Host ""
Write-Host "Pressione Ctrl+C para parar a aplicacao" -ForegroundColor Yellow
Write-Host ""

& .\mvnw.cmd spring-boot:run
