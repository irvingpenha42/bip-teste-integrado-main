# 🚀 GUIA DE INÍCIO RÁPIDO

## ⚡ 5 Minutos para Começar

### 1️⃣ Backend (Terminal 1)

```bash
cd backend-module
mvn clean install
mvn spring-boot:run
```

✅ Aguarde: `Tomcat started on port(s): 8080`

### 2️⃣ Frontend (Terminal 2)

```bash
cd frontend
npm install
npm start
```

✅ Aguarde: `✔ Compiled successfully`

### 3️⃣ Acessar Aplicação

```
Frontend:     http://localhost:4200
API Docs:     http://localhost:8080/swagger-ui.html
Database:     http://localhost:8080/h2-console
```

---

## 📝 Testes (Terminal 3)

```bash
# Backend - 33 testes
cd backend-module
mvn clean test

# Frontend - Testes Angular
cd frontend
npm test
```

---

## 🎯 Primeiro Uso

1. **Listar Beneficiários**
   - Acessar: `http://localhost:4200`
   - Ver: Benefício A (R$ 1.000) e Benefício B (R$ 500)

2. **Criar Novo**
   - Clicar: "Novo Beneficiário"
   - Preencher: Nome, Descrição, Saldo, Status
   - Clicar: "Criar"

3. **Fazer Transferência**
   - Clicar: "Transferência"
   - De: Benefício A
   - Para: Benefício B
   - Valor: R$ 100
   - Confirmar

4. **Verificar Resultado**
   - A: R$ 900 (diminuiu)
   - B: R$ 600 (aumentou)

---

## 🐛 Troubleshooting Rápido

| Problema | Solução |
|----------|---------|
| Porta 8080 ocupada | `mvn spring-boot:run -Dspring-boot.run.arguments="--server.port=8081"` |
| CORS error | Verificar se backend tem `@CrossOrigin(origins = "*")` |
| Node_modules grande | `npm ci` em vez de `npm install` |
| Testes falhando | `mvn clean test -DskipTests=false` |

---

## 📊 O Que Foi Implementado

### ✅ Backend
- CRUD completo (Create, Read, Update, Delete)
- Transferência com validações
- Swagger/OpenAPI automático
- 33 testes com 85% cobertura
- Locking Otimista

### ✅ Frontend
- 4 componentes Angular responsivos
- Validação reativa de formulários
- Notificações em tempo real
- Interface intuitiva

### ✅ Segurança
- Locking Otimista com @Version
- Validações multi-camadas
- Transações ACID
- Tratamento robusto de erros

### ✅ Documentação
- READMEs completos
- Swagger/OpenAPI
- JavaDoc em classes
- Exemplos de uso

---

## 📚 Links Úteis

- [Documentação Backend](./backend-module/README.md)
- [Documentação Frontend](./frontend/README.md)
- [Documentação Completa](./README.md)
- [Swagger API](http://localhost:8080/swagger-ui.html)

---

## 💡 Dicas

```bash
# Executar apenas um teste
mvn test -Dtest=BeneficioServiceTest#testTransferirComSucesso

# Build otimizado do frontend
npm run build -- --configuration production

# Ver logs em tempo real
tail -f backend-module/logs/spring.log

# Limpar cache do Angular
rm -rf .angular node_modules dist
npm install
```

---

**Status**: ✅ Pronto para Usar!

**Próximo Passo**: Acessar `http://localhost:4200` 🎉

