@echo off
REM ========================================
REM Script para Teste de Ponta a Ponta (E2E)
REM ========================================

setlocal enabledelayedexpansion

echo.
echo ================================================
echo   TESTE DE PONTA A PONTA - DESAFIO FULLSTACK
echo ================================================
echo.

REM Função para pausar
set "pause_time=0"

echo [ETAPA 1] Verificando se Backend está rodando...
echo.

REM Tentar conectar ao backend
for /f %%i in ('powershell -Command "(try { $null = Invoke-WebRequest -Uri http://localhost:8080/swagger-ui.html -ErrorAction SilentlyContinue; Write-Output '200' } catch { Write-Output 'error' })"') do set "backend_status=%%i"

if "!backend_status!"=="200" (
    echo ✅ Backend já está rodando em http://localhost:8080
) else (
    echo ❌ Backend não está respondendo
    echo.
    echo Para iniciar o backend, execute em OUTRO terminal:
    echo   cd backend-module
    echo   mvn spring-boot:run
    echo.
    pause
    exit /b 1
)

echo.
echo [ETAPA 2] Verificando se Node.js está instalado...
echo.

node --version >nul 2>&1
if errorlevel 1 (
    echo ❌ Node.js não está instalado
    echo Baixe em: https://nodejs.org/
    pause
    exit /b 1
) else (
    echo ✅ Node.js está instalado:
    node --version
)

echo.
echo [ETAPA 3] Preparando Frontend...
echo.

cd frontend

if not exist "package.json" (
    echo ❌ package.json não encontrado
    cd ..
    pause
    exit /b 1
)

if not exist "node_modules" (
    echo Instalando dependências (primeira vez)...
    call npm install
    if errorlevel 1 (
        echo ❌ Erro ao instalar dependências
        cd ..
        pause
        exit /b 1
    )
) else (
    echo ✅ Dependências já instaladas
)

echo.
echo ================================================
echo   PRONTO PARA TESTAR!
echo ================================================
echo.

echo 📖 Guia de Testes:
echo   Arquivo: TESTE_E2E.md
echo.

echo 🚀 Para iniciar o Frontend, execute:
echo   npm start
echo.

echo Ou deixe este script fazer isso...
echo.

set /p "start_frontend=Deseja iniciar o frontend agora? (S/N): "

if /i "!start_frontend!"=="S" (
    echo.
    echo Iniciando Frontend em http://localhost:4200...
    echo.
    call npm start
) else (
    echo.
    echo Para iniciar manualmente, execute:
    echo   cd frontend && npm start
    echo.
    cd ..
)

