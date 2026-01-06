# 🚀 ROTEIRO PRÁTICO - TESTE COMPLETO EM 10 MINUTOS

## ✅ Pré-requisito
Backend deve estar rodando. Se não estiver:

```powershell
cd backend-module
mvn spring-boot:run
```

Aguarde até ver: `Tomcat started on port(s): 8080`

---

## 📋 PASSO-A-PASSO RÁPIDO

### Terminal 2 (Novo)
```powershell
cd frontend
npm install
npm start
```

Aguarde até ver: `✔ Compiled successfully`

---

## 🌐 ABRA NO NAVEGADOR

```
http://localhost:4200
```

---

## 🧪 TESTE RÁPIDO (5 MINUTOS)

### 1. Ver Listagem (30 segundos)
- ✅ Vê tabela com 2 beneficiários?
  - Benefício A: R$ 1.000,00
  - Benefício B: R$ 500,00

### 2. Criar Novo (1 minuto)
- Clique: "Novo Beneficiário"
- Preencha:
  - Nome: **Teste 123**
  - Saldo: **999.99**
  - Status: Marque checkbox
- Clique: "Criar"
- ✅ Vê mensagem de sucesso?

### 3. Transferência (1 minuto)
- Clique: "Transferência"
- Selecione:
  - De: **Benefício A** (R$ 1.000)
  - Para: **Benefício B** (R$ 500)
  - Valor: **100**
- Clique: "Transferir"
- ✅ Vê mensagem de sucesso?

### 4. Verificar Resultado (1 minuto)
- Clique: "Beneficiários"
- ✅ Saldos atualizados?
  - Benefício A: **R$ 900,00** (diminuiu)
  - Benefício B: **R$ 600,00** (aumentou)

### 5. Testar API Docs (30 segundos)
- Abra: `http://localhost:8080/swagger-ui.html`
- ✅ Vê os 6 endpoints?

---

## ⚡ TESTE AVANÇADO (5 MINUTOS)

### 6. Validação de Saldo
- Clique: "Transferência"
- De: **Benefício B** (R$ 600)
- Para: **Benefício A** (R$ 900)
- Valor: **1000** (maior que o saldo)
- ✅ Campo fica vermelho?
- ✅ Botão desabilitado?
- ✅ Não executa transferência?

### 7. Editar Beneficiário
- Clique em "Beneficiários"
- Clique no ícone "Editar" em Benefício A
- Altere nome para: **Benefício A V2**
- Clique: "Atualizar"
- ✅ Vê mensagem de sucesso?
- ✅ Nome atualizado na lista?

### 8. Deletar Beneficiário
- Clique no ícone "Deletar" em Teste 123
- Confirme na janela
- ✅ Desaparece da tabela?

---

## 📊 TESTE TÉCNICO (3 MINUTOS)

### 9. Testar via Swagger
- Abra: `http://localhost:8080/swagger-ui.html`
- Clique em: **GET /api/v1/beneficios**
- Clique em: "Try it out"
- Clique em: "Execute"
- ✅ Vê JSON com beneficiários?

### 10. Testar Database
- Abra: `http://localhost:8080/h2-console`
- Clique: "Connect"
- Execute SQL:
  ```sql
  SELECT * FROM BENEFICIO;
  ```
- ✅ Vê todos os beneficiários?

---

## 🧪 TESTES AUTOMATIZADOS (2 MINUTOS)

### Terminal 3 (Novo)
```powershell
cd backend-module
mvn clean test
```

### Esperado
```
[INFO] Tests run: 33, Failures: 0, Errors: 0
[INFO] BUILD SUCCESS
```

✅ Todos os 33 testes passam?

---

## 🎉 RESULTADO FINAL

Se tudo passou:

```
✅ Frontend funcionando
✅ Backend respondendo
✅ Transferências funcionando
✅ Validações funcionando
✅ API Swagger documentada
✅ Database persistindo dados
✅ 33 testes passando
```

**🎊 APLICAÇÃO 100% FUNCIONAL! 🎊**

---

## 📖 MAIS DETALHES

Para testes mais completos, veja: `TESTE_E2E.md` (14 testes detalhados)

---

## ❓ ALGO NÃO FUNCIONOU?

### Frontend não carrega
```powershell
cd frontend
rm -r node_modules .angular
npm install
npm start
```

### Backend com erro
```powershell
cd backend-module
mvn clean install -DskipTests
mvn spring-boot:run
```

### Testes falhando
```powershell
cd backend-module
mvn clean test -X
```

---

**Tempo total estimado: 10-15 minutos** ⏱️

**Dúvidas?** Consulte `TESTE_E2E.md` para guia completo com 14 testes

