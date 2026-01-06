#!/bin/bash

# ========================================
# Script para Teste de Ponta a Ponta (E2E)
# ========================================

echo ""
echo "================================================"
echo "   TESTE DE PONTA A PONTA - DESAFIO FULLSTACK"
echo "================================================"
echo ""

# Cores
GREEN='\033[0;32m'
RED='\033[0;31m'
BLUE='\033[0;34m'
NC='\033[0m' # No Color

echo -e "${BLUE}[ETAPA 1] Verificando se Backend está rodando...${NC}"
echo ""

# Verificar backend
if curl -s http://localhost:8080/swagger-ui.html > /dev/null 2>&1; then
    echo -e "${GREEN}✅ Backend já está rodando em http://localhost:8080${NC}"
else
    echo -e "${RED}❌ Backend não está respondendo${NC}"
    echo ""
    echo "Para iniciar o backend, execute em OUTRO terminal:"
    echo "  cd backend-module"
    echo "  mvn spring-boot:run"
    echo ""
    exit 1
fi

echo ""
echo -e "${BLUE}[ETAPA 2] Verificando se Node.js está instalado...${NC}"
echo ""

if ! command -v node &> /dev/null; then
    echo -e "${RED}❌ Node.js não está instalado${NC}"
    echo "Baixe em: https://nodejs.org/"
    exit 1
else
    echo -e "${GREEN}✅ Node.js está instalado:${NC}"
    node --version
fi

echo ""
echo -e "${BLUE}[ETAPA 3] Preparando Frontend...${NC}"
echo ""

cd frontend

if [ ! -f "package.json" ]; then
    echo -e "${RED}❌ package.json não encontrado${NC}"
    cd ..
    exit 1
fi

if [ ! -d "node_modules" ]; then
    echo "Instalando dependências (primeira vez)..."
    npm install
    if [ $? -ne 0 ]; then
        echo -e "${RED}❌ Erro ao instalar dependências${NC}"
        cd ..
        exit 1
    fi
else
    echo -e "${GREEN}✅ Dependências já instaladas${NC}"
fi

echo ""
echo "================================================"
echo "   PRONTO PARA TESTAR!"
echo "================================================"
echo ""

echo "📖 Guia de Testes:"
echo "   Arquivo: TESTE_E2E.md"
echo ""

echo "🚀 Para iniciar o Frontend, execute:"
echo "   npm start"
echo ""

echo "Ou deixe este script fazer isso..."
echo ""

read -p "Deseja iniciar o frontend agora? (S/N): " start_frontend

if [ "$start_frontend" = "S" ] || [ "$start_frontend" = "s" ]; then
    echo ""
    echo -e "${GREEN}Iniciando Frontend em http://localhost:4200...${NC}"
    echo ""
    npm start
else
    echo ""
    echo "Para iniciar manualmente, execute:"
    echo "  cd frontend && npm start"
    echo ""
    cd ..
fi

