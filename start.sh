#!/bin/bash

# ========================================
# Script para iniciar o projeto fullstack
# ========================================

echo ""
echo "================================================"
echo "   DESAFIO FULLSTACK INTEGRADO - INICIO RAPIDO"
echo "================================================"
echo ""

# Cores
GREEN='\033[0;32m'
BLUE='\033[0;34m'
NC='\033[0m' # No Color

echo -e "${BLUE}[1/3] Iniciando BACKEND (Spring Boot)...${NC}"
echo ""

cd backend-module

if [ ! -f pom.xml ]; then
    echo "ERRO: pom.xml nao encontrado em backend-module"
    cd ..
    exit 1
fi

echo "Maven version:"
mvn --version
echo ""

echo -e "${GREEN}Executando: mvn clean install${NC}"
mvn clean install

if [ $? -ne 0 ]; then
    echo ""
    echo "ERRO ao compilar backend!"
    cd ..
    exit 1
fi

echo ""
echo -e "${GREEN}================================================${NC}"
echo "Backend compilado com sucesso!"
echo ""
echo "Para iniciar o backend, execute em outro terminal:"
echo "  cd backend-module"
echo "  mvn spring-boot:run"
echo ""
echo "O backend estara disponivel em:"
echo "  http://localhost:8080"
echo "  Swagger: http://localhost:8080/swagger-ui.html"
echo -e "${GREEN}================================================${NC}"
echo ""

cd ..

echo -e "${BLUE}[2/3] Frontend Angular (opcional)${NC}"
echo ""
echo "Para iniciar o frontend em outro terminal:"
echo "  cd frontend"
echo "  npm install"
echo "  npm start"
echo ""
echo "O frontend estara disponivel em:"
echo "  http://localhost:4200"
echo ""

echo -e "${BLUE}[3/3] Testes (opcional)${NC}"
echo ""
echo "Para executar os testes:"
echo "  cd backend-module"
echo "  mvn clean test"
echo ""

echo -e "${GREEN}================================================${NC}"
echo "PRONTO! Siga os passos acima para iniciar."
echo -e "${GREEN}================================================${NC}"

