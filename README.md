# Sistema de Gestão de Chamados de Manutenção Hospitalar

Arquitetura cliente-servidor com:
- **Backend:** Java Spring Boot + PostgreSQL
- **Frontend:** React responsivo (estilo app)
- **Segurança:** JWT + BCrypt + RBAC por perfil
- **Integrações:** leitura de QR Code e código de barras

## Funcionalidades entregues

### Colaborador
- Login JWT
- Home com resumo de chamados
- Scanner por câmera para QR Code
- Abertura de chamado com local automático, urgência, descrição, foto (URL) e patrimônio por código de barras
- Listagem dos próprios chamados

### Administrador
- CRUD de usuários com perfis
- CRUD de tipos de manutenção, locais e equipamentos
- Criação de QR Code por local/equipamento
- Gestão de chamados (filtros, troca de status, responsável, prazo e solução)
- Dashboard com indicadores

## Estrutura

- `backend/` API RESTful com camadas Controller, Service e Repository
- `frontend/` App React (Vite)
- `db/` scripts SQL de schema e seed
- `docker-compose.yml` para execução local/interna

## Execução

```bash
docker compose up --build
```

Acesse:
- Swagger: http://localhost:8080/swagger-ui/index.html
- Frontend: http://localhost:5173

## Credenciais seed
- Admin: `admin@hospital.com` / `123456`
- Usuário: `user@hospital.com` / `123456`
