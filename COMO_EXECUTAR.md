# 🚀 GUIA PRÁTICO - COMO EXECUTAR O PROJETO

## ⚠️ ERRO COMUM

Você tentou executar Maven no diretório **raiz** do projeto:
```powershell
C:\...\bip-teste-integrado-main> mvn clean install
❌ ERRO: MissingProjectException - No POM found
```

## ✅ SOLUÇÃO CORRETA

Maven deve ser executado **dentro do `backend-module`**:

---

## 🔧 OPÇÃO 1: Windows PowerShell/CMD

### Passo 1: Entrar no diretório backend-module
```powershell
cd backend-module
```

### Passo 2: Compilar com Maven
```powershell
mvn clean install
```

### Passo 3: Executar o Backend
```powershell
mvn spring-boot:run
```

✅ Aguarde a mensagem: `Tomcat started on port(s): 8080`

---

## 📋 COMANDO COMPLETO (Windows)

Copie e cole tudo de uma vez:

```powershell
cd backend-module && mvn clean install && mvn spring-boot:run
```

---

## 🎯 PASSOS COMPLETOS (3 TERMINAIS)

### Terminal 1 - BACKEND
```powershell
cd backend-module
mvn clean install
mvn spring-boot:run
```
✅ Disponível em: `http://localhost:8080`

### Terminal 2 - FRONTEND
```powershell
cd frontend
npm install
npm start
```
✅ Disponível em: `http://localhost:4200`

### Terminal 3 - TESTES (opcional)
```powershell
cd backend-module
mvn clean test
```
✅ Executa 33 testes

---

## 🌐 APÓS INICIAR

Acesse:
- **Frontend**: http://localhost:4200
- **API Docs**: http://localhost:8080/swagger-ui.html
- **Database**: http://localhost:8080/h2-console (user: `sa`, password: vazio)

---

## 📁 ESTRUTURA DO PROJETO

```
bip-teste-integrado-main/
├── backend-module/          ← AQUI executa Maven
│   ├── pom.xml             ← Este arquivo
│   ├── src/
│   └── README.md
├── frontend/               ← Aqui executa npm
│   ├── package.json
│   ├── src/
│   └── README.md
├── db/                     ← Scripts SQL
├── ejb-module/             ← EJB (corrigido)
├── QUICKSTART.md
├── README.md
└── start.bat / start.sh    ← Scripts de automação
```

---

## 🐛 TROUBLESHOOTING

### "MissingProjectException"
```
❌ Você está no diretório errado
✅ Solução: cd backend-module
```

### "Java version mismatch"
```
❌ Java 17+ não está instalado
✅ Solução: java -version (deve ser 17+)
```

### "Port 8080 already in use"
```
❌ Outro serviço usando porta 8080
✅ Solução: mvn spring-boot:run -Dspring-boot.run.arguments="--server.port=8081"
```

### "npm not found"
```
❌ Node.js não está instalado
✅ Solução: Instalar Node.js 18+ em https://nodejs.org
```

---

## 💡 DICAS IMPORTANTES

1. **Sempre** execute Maven dentro de `backend-module/`
2. **Frontend** requer Node.js instalado
3. **Use 3 terminais diferentes** para não bloquear
4. **Deixe ambos rodando** para testar a integração
5. **Se der erro**, verifique a porta (8080 para backend, 4200 para frontend)

---

## ✅ CHECKLIST DE VERIFICAÇÃO

- [ ] Estou no diretório `backend-module`
- [ ] Maven 3.8+ está instalado: `mvn --version`
- [ ] Java 17+ está instalado: `java -version`
- [ ] Backend compilou com sucesso: `BUILD SUCCESS`
- [ ] Backend iniciou na porta 8080: `Tomcat started`
- [ ] Node.js 18+ está instalado: `node --version`
- [ ] npm está instalado: `npm --version`
- [ ] Frontend instalou dependências: `npm install`
- [ ] Frontend iniciou na porta 4200: `✔ Compiled successfully`

---

## 🎉 TUDO PRONTO!

Quando ver essas mensagens, está funcionando:

**Backend:**
```
Tomcat started on port(s): 8080 (http)
```

**Frontend:**
```
✔ Compiled successfully
```

Acesse: **http://localhost:4200** 🎊

---

**Dúvidas?** Consulte:
- `QUICKSTART.md` - Início rápido (5 min)
- `README.md` - Documentação completa
- `backend-module/README.md` - Detalhes do backend
- `frontend/README.md` - Detalhes do frontend

