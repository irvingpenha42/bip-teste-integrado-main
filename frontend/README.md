# 🎨 Frontend Angular - Gerenciador de Beneficiários

## 📋 Descrição

Frontend moderno em Angular 17 para gerenciamento de beneficiários e transferências seguras com interface intuitiva e responsiva.

---

## 🚀 Início Rápido

### Pré-requisitos
- Node.js 18+
- Angular CLI 17+
- Backend rodando em `http://localhost:8080`

### Instalação

```bash
cd frontend
npm install
```

### Executar em Desenvolvimento

```bash
npm start
```

Acessar em: `http://localhost:4200`

### Build para Produção

```bash
npm run build
```

Saída em: `dist/beneficiarios-frontend/`

---

## 📦 Estrutura de Pastas

```
src/
├── app/
│   ├── components/
│   │   ├── beneficio-list/          # Listagem de beneficiários
│   │   ├── beneficio-form/          # Criar/Editar beneficiário
│   │   ├── beneficio-detail/        # Detalhes do beneficiário
│   │   └── transfer/                # Transferência entre beneficiários
│   ├── services/
│   │   ├── beneficio.service.ts     # Integração com API
│   │   └── notification.service.ts  # Notificações do usuário
│   ├── models/
│   │   └── beneficio.ts             # Interfaces TypeScript
│   ├── app.module.ts                # Módulo principal
│   ├── app-routing.module.ts        # Rotas da aplicação
│   ├── app.component.ts             # Componente raiz
│   ├── app.component.html
│   └── app.component.css
├── index.html                        # HTML raiz
├── styles.css                        # Estilos globais
├── main.ts                          # Bootstrap da aplicação
├── polyfills.ts                     # Polyfills
└── environments/
    ├── environment.ts
    └── environment.prod.ts

```

---

## 🎯 Rotas Disponíveis

| Rota | Componente | Descrição |
|------|-----------|-----------|
| `/` | BeneficioListComponent | Home - Listagem |
| `/beneficios` | BeneficioListComponent | Listagem de todos |
| `/beneficios/novo` | BeneficioFormComponent | Criar novo |
| `/beneficios/:id` | BeneficioDetailComponent | Detalhes |
| `/beneficios/:id/editar` | BeneficioFormComponent | Editar |
| `/transferencia` | TransferComponent | Transferência |

---

## 🔧 Serviços

### BeneficioService

Gerencia todas as operações com a API REST.

```typescript
// Listar todos
beneficioService.listarTodos(): Observable<Beneficio[]>

// Buscar por ID
beneficioService.buscarPorId(id: number): Observable<Beneficio>

// Criar novo
beneficioService.criar(beneficio: Beneficio): Observable<Beneficio>

// Atualizar
beneficioService.atualizar(id: number, beneficio: Beneficio): Observable<Beneficio>

// Deletar
beneficioService.deletar(id: number): Observable<void>

// Transferir
beneficioService.transferir(request: TransferRequest): Observable<any>
```

### NotificationService

Gerencia notificações em tempo real.

```typescript
notificationService.success(message: string, duration?: number): void
notificationService.error(message: string, duration?: number): void
notificationService.info(message: string, duration?: number): void
notificationService.warning(message: string, duration?: number): void
```

---

## 💻 Componentes

### 1. BeneficioListComponent
**Funcionalidade**: Listagem com tabela interativa
- ✅ Listar todos os beneficiários
- ✅ Visualizar detalhes
- ✅ Editar beneficiário
- ✅ Deletar beneficiário
- ✅ Formatar valores em moeda BRL
- ✅ Status visual (Ativo/Inativo)

### 2. BeneficioFormComponent
**Funcionalidade**: Criar e editar beneficiários
- ✅ Validação de formulário reativa
- ✅ Modo criar/editar automático
- ✅ Validações customizadas
- ✅ Feedback visual de erros
- ✅ Loading states

### 3. BeneficioDetailComponent
**Funcionalidade**: Visualizar detalhes e gerenciar
- ✅ Exibição formatada dos dados
- ✅ Saldo visual em destaque
- ✅ Versão para locking otimista
- ✅ Botões de edição e deleção

### 4. TransferComponent
**Funcionalidade**: Transferência com validações
- ✅ Validação de saldo
- ✅ Impede transferência para mesma conta
- ✅ Resumo antes de confirmar
- ✅ Carrega apenas beneficiários ativos
- ✅ Mensagens de erro detalhadas

---

## 🎨 Design

### Tecnologias
- **Framework**: Angular 17
- **Linguagem**: TypeScript 5.2
- **Estilos**: Bootstrap 5.3 + CSS Customizado
- **Ícones**: Font Awesome 6.4
- **Reatividade**: RxJS

### Features de UX
- ✅ Navbar responsiva com navegação
- ✅ Notificações toast customizadas
- ✅ Estados de loading
- ✅ Mensagens de erro/sucesso
- ✅ Confirmação de ações críticas
- ✅ Validação em tempo real
- ✅ Formatação de moeda BRL
- ✅ Spinner de carregamento
- ✅ Responsive em mobile/tablet/desktop

---

## 🔌 Integração com Backend

### Configuração da API

```typescript
// Em: src/app/services/beneficio.service.ts
private apiUrl = 'http://localhost:8080/api/v1/beneficios';
```

### CORS
Backend habilitado com `@CrossOrigin(origins = "*")` para aceitar requisições do frontend.

### Tratamento de Erros
- Captura erros HTTP com status codes
- Exibe mensagens customizadas
- Reexperimento automático em alguns casos
- Logging de erros em console

---

## 📝 Exemplo de Uso

### Criar Beneficiário

```typescript
const beneficio: Beneficio = {
  nome: 'João Silva',
  descricao: 'Beneficiário ativo',
  valor: 1000.00,
  ativo: true
};

this.beneficioService.criar(beneficio).subscribe({
  next: (novo) => {
    this.notificationService.success('Criado com sucesso!');
    this.router.navigate(['/beneficios', novo.id]);
  },
  error: (erro) => {
    this.notificationService.error('Erro: ' + erro.message);
  }
});
```

### Realizar Transferência

```typescript
const request: TransferRequest = {
  fromId: 1,
  toId: 2,
  amount: 100.00
};

this.beneficioService.transferir(request).subscribe({
  next: () => {
    this.notificationService.success('Transferência realizada!');
    this.router.navigate(['/beneficios']);
  },
  error: (erro) => {
    this.notificationService.error('Transferência falhou: ' + erro.message);
  }
});
```

---

## 🧪 Testes

### Executar Testes

```bash
npm test
```

### Cobertura

```bash
npm test -- --code-coverage
```

Relatório em: `coverage/`

---

## 📱 Responsividade

Testado em:
- ✅ Desktop (1920x1080, 1366x768)
- ✅ Tablet (768px)
- ✅ Mobile (320px+)

---

## 🌐 Deployment

### Opção 1: Nginx

```nginx
server {
  listen 80;
  server_name seu_dominio.com;
  
  root /var/www/beneficiarios-frontend;
  index index.html;
  
  location / {
    try_files $uri $uri/ /index.html;
  }
}
```

### Opção 2: Docker

```dockerfile
FROM node:18 AS build
WORKDIR /app
COPY package*.json ./
RUN npm install
COPY . .
RUN npm run build

FROM nginx:alpine
COPY --from=build /app/dist/beneficiarios-frontend /usr/share/nginx/html
EXPOSE 80
CMD ["nginx", "-g", "daemon off;"]
```

### Opção 3: Firebase Hosting

```bash
npm install -g firebase-tools
firebase init hosting
firebase deploy
```

---

## 🔐 Segurança

- ✅ HttpClientModule para requisições seguras
- ✅ Validação client-side em formulários
- ✅ Tratamento de erros seguro
- ✅ Sem armazenamento de senhas
- ✅ CORS habilitado no backend

---

## 🐛 Troubleshooting

### "Cannot GET /" após build
**Solução**: Configurar servidor para redirecionar para `index.html`

### Erros CORS
**Solução**: Verificar se backend tem `@CrossOrigin` habilitado

### Notificações não aparecem
**Solução**: Verificar console para erros, garantir Bootstrap CSS importado

### API não responde
**Solução**: Verificar se backend está rodando em `http://localhost:8080`

---

## 📚 Recursos

- [Angular Docs](https://angular.io)
- [Bootstrap 5](https://getbootstrap.com)
- [RxJS](https://rxjs.dev)
- [Font Awesome](https://fontawesome.com)

---

## ✨ Features Implementadas

- ✅ CRUD completo (Create, Read, Update, Delete)
- ✅ Transferência com validações
- ✅ Notificações em tempo real
- ✅ Validação reativa de formulários
- ✅ Tratamento robusto de erros
- ✅ Interface responsiva
- ✅ Loading states
- ✅ Formatação de moeda
- ✅ Integração com Swagger
- ✅ TypeScript strict mode

---

## 🎓 Próximos Passos

1. Adicionar autenticação (JWT)
2. Implementar paginação
3. Adicionar filtros de busca
4. Implementar gráficos de saldo
5. Adicionar histórico de transferências
6. Tema customizável (light/dark)
7. PWA (Progressive Web App)
8. Offline support com Service Workers

---

**Status**: ✅ Completo e Funcional

**Última Atualização**: 2024


