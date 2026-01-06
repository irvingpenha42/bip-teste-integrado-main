# 🧪 GUIA COMPLETO - TESTE DE PONTA A PONTA (E2E)

## 🎯 O Que Você Vai Testar

```
FRONTEND (Angular)
       ↓ HTTP
BACKEND (Spring Boot)
       ↓ JPA
DATABASE (H2)
```

---

## 📋 PRÉ-REQUISITOS

- ✅ Backend compilado: `mvn clean install` (já feito)
- ✅ Backend rodando na porta 8080
- ✅ Node.js 18+ instalado
- ✅ npm instalado

---

## 🚀 PASSO 1: INICIAR BACKEND (Se não está rodando)

### Terminal 1
```powershell
cd backend-module
mvn spring-boot:run
```

**Aguarde até ver:**
```
Tomcat started on port(s): 8080 (http)
```

✅ Backend pronto em: `http://localhost:8080`

---

## 🎨 PASSO 2: INICIAR FRONTEND

### Terminal 2
```powershell
cd frontend
npm install
npm start
```

**Aguarde até ver:**
```
✔ Compiled successfully
```

✅ Frontend pronto em: `http://localhost:4200`

---

## ✅ PASSO 3: ACESSAR A APLICAÇÃO

Abra seu navegador e acesse:

### 🌐 Frontend
```
http://localhost:4200
```

**Você verá:**
- Navbar com "Beneficiários" e "Transferência"
- Tabela com 2 beneficiários iniciais:
  - Benefício A: R$ 1.000,00 (Ativo)
  - Benefício B: R$ 500,00 (Ativo)

---

## 🧪 TESTE 1: VER LISTAGEM DE BENEFICIÁRIOS

### Passos
1. Acessar: http://localhost:4200
2. Clicar em "Beneficiários" (já está na página)

### Esperado
```
✅ Tabela mostrando:
   - Benefício A | Saldo: R$ 1.000,00 | Status: Ativo | v0
   - Benefício B | Saldo: R$ 500,00  | Status: Ativo | v0
✅ 3 botões por linha: Visualizar, Editar, Deletar
✅ 2 botões no topo: "Novo Beneficiário", "Transferência"
```

---

## 🧪 TESTE 2: CRIAR NOVO BENEFICIÁRIO

### Passos
1. Clicar em "Novo Beneficiário"
2. Preencher:
   ```
   Nome: João Silva
   Descrição: Beneficiário teste
   Saldo: 750.50
   Status: Ativo (marcar checkbox)
   ```
3. Clicar em "Criar"

### Esperado
```
✅ Mensagem de sucesso: "Beneficiário criado com sucesso"
✅ Redirecionado para detalhes do novo beneficiário
✅ ID: 3 (novo)
✅ Saldo: R$ 750,50
```

---

## 🧪 TESTE 3: VISUALIZAR DETALHES

### Passos
1. Voltar para "Beneficiários"
2. Clicar no ícone "Visualizar" (olho) em Benefício A

### Esperado
```
✅ Card com detalhes:
   Nome: Beneficio A
   Descrição: Descrição A
   Saldo: R$ 1.000,00
   Status: Ativo
   ID: 1
   Versão: v0 (para locking otimista)
✅ 2 botões: "Deletar", "Editar"
```

---

## 🧪 TESTE 4: EDITAR BENEFICIÁRIO

### Passos
1. Clicar em "Editar"
2. Alterar:
   ```
   Nome: Beneficio A Editado
   Saldo: 2000.00
   Status: Manter Ativo
   ```
3. Clicar em "Atualizar"

### Esperado
```
✅ Mensagem de sucesso: "Beneficiário atualizado com sucesso"
✅ Redirecionado para detalhes
✅ Nome atualizado: "Beneficio A Editado"
✅ Saldo atualizado: R$ 2.000,00
✅ Versão incrementada: v1 (confirmando locking otimista)
```

---

## 🧪 TESTE 5: TRANSFERÊNCIA ENTRE BENEFICIÁRIOS

### Passos
1. Ir para "Beneficiários"
2. Clicar em "Transferência"
3. Preencher:
   ```
   Transferir De: Beneficio A Editado (R$ 2.000,00)
   Transferir Para: Beneficio B (R$ 500,00)
   Valor: 100.00
   ```
4. Ver resumo:
   ```
   De: Beneficio A Editado
   Para: Beneficio B
   Valor: R$ 100,00
   ```
5. Clicar em "Transferir"

### Esperado
```
✅ Mensagem de sucesso: "Transferência realizada com sucesso!"
✅ Redirecionado para listagem após 1.5s
✅ Saldos atualizados:
   - Benefício A: R$ 1.900,00 (era R$ 2.000)
   - Benefício B: R$ 600,00 (era R$ 500)
✅ Versões incrementadas (locking otimista funcionando)
```

---

## 🧪 TESTE 6: VALIDAÇÃO DE SALDO INSUFICIENTE

### Passos
1. Ir para "Transferência"
2. Tentar transferir:
   ```
   De: Beneficio B (R$ 600,00)
   Para: Beneficio A (R$ 1.900,00)
   Valor: 1000.00 (maior que o saldo)
   ```

### Esperado
```
❌ Campo de valor fica vermelho
❌ Mensagem: "Saldo insuficiente para esta transferência"
❌ Botão "Transferir" desabilitado
❌ NÃO executa transferência
```

---

## 🧪 TESTE 7: VALIDAÇÃO - MESMA CONTA

### Passos
1. Ir para "Transferência"
2. Tentar transferir:
   ```
   De: Beneficio A
   Para: Beneficio A (mesma)
   Valor: 100.00
   ```
3. Clicar em "Transferir"

### Esperado
```
❌ Mensagem de erro: "Não é possível transferir para a mesma conta"
❌ NÃO executa transferência
```

---

## 🧪 TESTE 8: DELETAR BENEFICIÁRIO

### Passos
1. Ir para "Beneficiários"
2. Clicar no ícone "Deletar" (lixeira) em João Silva
3. Confirmar na janela: "Tem certeza?"

### Esperado
```
✅ Mensagem de sucesso: "Beneficiário deletado com sucesso"
✅ Beneficiário removido da listagem
✅ João Silva não aparece mais na tabela
```

---

## 🧪 TESTE 9: API SWAGGER (Backend)

### Passos
1. Abrir: http://localhost:8080/swagger-ui.html

### Esperado
```
✅ Página do Swagger carregando
✅ Seção "Beneficiário Controller" com 6 endpoints:
   - GET /api/v1/beneficios
   - GET /api/v1/beneficios/{id}
   - POST /api/v1/beneficios
   - PUT /api/v1/beneficios/{id}
   - DELETE /api/v1/beneficios/{id}
   - POST /api/v1/beneficios/transfer
```

---

## 🧪 TESTE 10: TESTAR API DIRETAMENTE (Swagger)

### Teste GET - Listar Todos
1. Abrir Swagger
2. Clicar em "GET /api/v1/beneficios"
3. Clicar em "Try it out"
4. Clicar em "Execute"

### Esperado
```
✅ Status 200 OK
✅ Response mostrando JSON com todos os beneficiários:
{
  "id": 1,
  "nome": "Beneficio A Editado",
  "valor": 1900.00,
  "ativo": true,
  "version": 2
}
```

---

## 🧪 TESTE 11: TESTAR TRANSFERÊNCIA VIA SWAGGER

### Passos
1. Abrir Swagger
2. Clicar em "POST /api/v1/beneficios/transfer"
3. Clicar em "Try it out"
4. Preencher no Request Body:
```json
{
  "fromId": 1,
  "toId": 2,
  "amount": 50.00
}
```
5. Clicar em "Execute"

### Esperado
```
✅ Status 200 OK
✅ Response: {"mensagem": "Transferência realizada com sucesso"}
✅ No Frontend, saldos atualizados
```

---

## 🧪 TESTE 12: TESTAR ERRO DE SALDO VIA SWAGGER

### Passos
1. Abrir Swagger
2. Clicar em "POST /api/v1/beneficios/transfer"
3. Clicar em "Try it out"
4. Tentar transferir valor maior que saldo:
```json
{
  "fromId": 2,
  "toId": 1,
  "amount": 10000.00
}
```
5. Clicar em "Execute"

### Esperado
```
❌ Status 400 Bad Request
❌ Response: {"erro": "Saldo insuficiente. Saldo atual: X, Solicitado: 10000.00"}
```

---

## 🧪 TESTE 13: DATABASE H2 CONSOLE

### Passos
1. Abrir: http://localhost:8080/h2-console
2. Conexão deve estar pré-preenchida
3. Clicar em "Connect"

### Esperado
```
✅ Login bem-sucedido
✅ Tabelas no painel esquerdo:
   - BENEFICIO
✅ Executar SQL: SELECT * FROM BENEFICIO;
```

### Esperado na Query
```sql
ID | NOME | DESCRICAO | VALOR | ATIVO | VERSION
1  | Beneficio A Editado | ... | 1900.00 | TRUE | 2
2  | Beneficio B | ... | 600.00 | TRUE | 1
```

---

## 🧪 TESTE 14: RODAR TESTES AUTOMATIZADOS

### Terminal 3
```powershell
cd backend-module
mvn clean test
```

### Esperado
```
[INFO] Tests run: 33, Failures: 0, Errors: 0, Skipped: 0
[INFO] BUILD SUCCESS
```

---

## 📊 CHECKLIST DE TESTES E2E

### Frontend ✅
- [ ] Listar beneficiários
- [ ] Criar novo beneficiário
- [ ] Visualizar detalhes
- [ ] Editar beneficiário
- [ ] Transferência com sucesso
- [ ] Validação de saldo
- [ ] Validação de mesma conta
- [ ] Deletar beneficiário
- [ ] Notificações funcionando
- [ ] Interface responsiva

### Backend ✅
- [ ] GET /beneficios retorna 200
- [ ] GET /beneficios/{id} retorna 200
- [ ] POST /beneficios cria com sucesso
- [ ] PUT /beneficios/{id} atualiza
- [ ] DELETE /beneficios/{id} deleta
- [ ] POST /transfer realiza transferência
- [ ] Validação de saldo no transfer
- [ ] Locking otimista funcionando (version incrementa)
- [ ] Swagger documentação carregando
- [ ] H2 Console acessível

### Testes Automatizados ✅
- [ ] 33 testes passando
- [ ] BeneficioServiceTest: 13 ✅
- [ ] BeneficioRepositoryTest: 7 ✅
- [ ] BeneficioControllerTest: 13 ✅
- [ ] Cobertura ~85%

---

## 🔍 DICAS DE DEBUGGING

### Se algo não funcionar:

#### Frontend não inicia
```powershell
cd frontend
rm -r node_modules dist .angular
npm install
npm start
```

#### Backend com erro
```powershell
cd backend-module
mvn clean install -X
mvn spring-boot:run
```

#### Ver logs do Backend
```powershell
# Aumentar verbosidade
mvn spring-boot:run -X
```

#### Limpar H2 Database
```powershell
# Delete: target/h2db/
# Reinicie o backend
```

---

## 🎉 RESULTADO ESPERADO

Ao final de todos os testes:

```
✅ Frontend funcionando perfeitamente em http://localhost:4200
✅ Backend respondendo em http://localhost:8080
✅ Swagger documentando todos os endpoints
✅ Database H2 persistindo dados
✅ Transferências com locking otimista
✅ Validações funcionando corretamente
✅ 33 testes passando com sucesso
✅ Interface responsiva e intuitiva
✅ Notificações em tempo real funcionando

🎊 APLICAÇÃO 100% FUNCIONAL E TESTADA! 🎊
```

---

## 📞 PRÓXIMOS PASSOS

1. Seguir os testes acima em ordem
2. Anotar qualquer erro encontrado
3. Se tudo passar, a solução está **pronta para produção**

**Boa sorte! 🚀**

