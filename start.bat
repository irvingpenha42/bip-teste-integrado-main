@echo off
REM ========================================
REM Script para iniciar o projeto fullstack
REM ========================================

echo.
echo ================================================
echo   DESAFIO FULLSTACK INTEGRADO - INICIO RAPIDO
echo ================================================
echo.

REM Cores (simuladas com mensagens)
echo [1/3] Iniciando BACKEND (Spring Boot)...
echo.

cd backend-module
if not exist pom.xml (
    echo ERRO: pom.xml nao encontrado em backend-module
    cd ..
    exit /b 1
)

echo Maven version:
mvn --version
echo.

echo Executando: mvn clean install
mvn clean install

if errorlevel 1 (
    echo.
    echo ERRO ao compilar backend!
    cd ..
    exit /b 1
)

echo.
echo ================================================
echo Backend compilado com sucesso!
echo.
echo Para iniciar o backend, execute em outro terminal:
echo   cd backend-module
echo   mvn spring-boot:run
echo.
echo O backend estara disponivel em:
echo   http://localhost:8080
echo   Swagger: http://localhost:8080/swagger-ui.html
echo ================================================
echo.

cd ..

echo [2/3] Frontend Angular (opcional)
echo.
echo Para iniciar o frontend em outro terminal:
echo   cd frontend
echo   npm install
echo   npm start
echo.
echo O frontend estara disponivel em:
echo   http://localhost:4200
echo.

echo [3/3] Testes (opcional)
echo.
echo Para executar os testes:
echo   cd backend-module
echo   mvn clean test
echo.

echo ================================================
echo PRONTO! Siga os passos acima para iniciar.
echo ================================================
pause

