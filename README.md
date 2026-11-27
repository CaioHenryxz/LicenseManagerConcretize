# Concretize — API de licenças

Serviço de gerenciamento de licenças por identificador de entidade, com consulta, desativação e simulação de prazo.

## Recursos da API

- `GET /api/licenses/{entityId}`
- `GET /api/licenses/deactivate/{entityId}`
- `GET /api/licenses/simulate/{entityId}/{days}`

## Executar localmente

Use o JDK 21. Configure a conexão MySQL usando `DB_HOST`, `DB_PORT`, `DB_NAME`, `DB_USER` e `DB_PASSWORD`. As configurações ficam em [src/main/resources](src/main/resources).

No PowerShell, execute na raiz:

```powershell
.\mvnw.cmd spring-boot:run
```

No Linux ou macOS, use `sh mvnw spring-boot:run`. Para hospedagem, planeje um serviço com runtime Java e configure a conexão com o banco no ambiente de destino.
