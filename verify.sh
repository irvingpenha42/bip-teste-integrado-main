#!/bin/bash

# 🔍 SCRIPT DE VERIFICAÇÃO - DESAFIO FULLSTACK INTEGRADO
# Este script verifica se todos os arquivos foram criados corretamente

echo "================================================"
echo "   ✅ VERIFICAÇÃO DE ARQUIVOS DO PROJETO       "
echo "================================================"
echo ""

# Cores
GREEN='\033[0;32m'
RED='\033[0;31m'
NC='\033[0m' # No Color

# Contador
total=0
found=0

# Função para verificar arquivo
check_file() {
    local file=$1
    total=$((total + 1))
    if [ -f "$file" ]; then
        echo -e "${GREEN}✅${NC} $file"
        found=$((found + 1))
    else
        echo -e "${RED}❌${NC} $file"
    fi
}

# Função para verificar diretório
check_dir() {
    local dir=$1
    total=$((total + 1))
    if [ -d "$dir" ]; then
        echo -e "${GREEN}✅${NC} $dir/"
        found=$((found + 1))
    else
        echo -e "${RED}❌${NC} $dir/"
    fi
}

echo "📦 BACKEND MODULE"
echo "================="
check_file "backend-module/pom.xml"
check_file "backend-module/src/main/java/com/example/backend/BackendApplication.java"
check_file "backend-module/src/main/java/com/example/backend/BeneficioController.java"
check_file "backend-module/src/main/java/com/example/backend/entity/Beneficio.java"
check_file "backend-module/src/main/java/com/example/backend/repository/BeneficioRepository.java"
check_file "backend-module/src/main/java/com/example/backend/service/BeneficioService.java"
check_file "backend-module/src/main/java/com/example/backend/dto/BeneficioRequest.java"
check_file "backend-module/src/main/java/com/example/backend/dto/TransferRequest.java"
check_file "backend-module/src/main/java/com/example/backend/config/OpenApiConfig.java"
check_file "backend-module/src/test/java/com/example/backend/service/BeneficioServiceTest.java"
check_file "backend-module/src/test/java/com/example/backend/repository/BeneficioRepositoryTest.java"
check_file "backend-module/src/test/java/com/example/backend/BeneficioControllerIntegrationTest.java"
check_file "backend-module/src/main/resources/application.properties"
check_file "backend-module/README.md"
echo ""

echo "🎨 FRONTEND MODULE"
echo "=================="
check_file "frontend/package.json"
check_file "frontend/angular.json"
check_file "frontend/tsconfig.json"
check_file "frontend/src/index.html"
check_file "frontend/src/styles.css"
check_file "frontend/src/main.ts"
check_file "frontend/src/app/app.module.ts"
check_file "frontend/src/app/app-routing.module.ts"
check_file "frontend/src/app/app.component.ts"
check_file "frontend/src/app/app.component.html"
check_file "frontend/src/app/app.component.css"
check_file "frontend/src/app/models/beneficio.ts"
check_file "frontend/src/app/services/beneficio.service.ts"
check_file "frontend/src/app/services/notification.service.ts"
check_file "frontend/src/app/components/beneficio-list/beneficio-list.component.ts"
check_file "frontend/src/app/components/beneficio-form/beneficio-form.component.ts"
check_file "frontend/src/app/components/beneficio-detail/beneficio-detail.component.ts"
check_file "frontend/src/app/components/transfer/transfer.component.ts"
check_file "frontend/README.md"
echo ""

echo "🗄️  DATABASE"
echo "============"
check_file "db/schema.sql"
check_file "db/seed.sql"
echo ""

echo "🔧 EJB MODULE"
echo "=============="
check_file "ejb-module/src/main/java/com/example/ejb/Beneficio.java"
check_file "ejb-module/src/main/java/com/example/ejb/BeneficioEjbService.java"
echo ""

echo "📚 DOCUMENTAÇÃO"
echo "==============="
check_file "README.md"
check_file "QUICKSTART.md"
check_file "SOLUTION.md"
check_file "SUMMARY.md"
echo ""

echo "================================================"
echo "   RESULTADO: $found/$total arquivos encontrados"
echo "================================================"
echo ""

if [ $found -eq $total ]; then
    echo -e "${GREEN}✅ TODOS OS ARQUIVOS CRIADOS COM SUCESSO!${NC}"
    echo ""
    echo "🚀 Próximos passos:"
    echo "1. cd backend-module && mvn clean install && mvn spring-boot:run"
    echo "2. cd frontend && npm install && npm start"
    echo "3. Acessar http://localhost:4200"
    exit 0
else
    echo -e "${RED}❌ ALGUNS ARQUIVOS ESTÃO FALTANDO!${NC}"
    exit 1
fi

