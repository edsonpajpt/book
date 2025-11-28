# ledger (sample)

Aplicação exemplo: serviço REST que expõe APIs mínimas para um ledger (depósitos, saques, saldo e histórico), usando Spring Boot + JPA + H2 (in-memory).

Como rodar

- Pré-requisitos: JDK 17+ e Maven instalados.

1. Build e executar:

```bash
mvn -q -DskipTests package
mvn spring-boot:run
```

2. Endpoints disponíveis (HTTP):

- `POST /api/transactions` — criar transação (payload JSON):

```json
{
	"type": "DEPOSIT",
	"amount": 100.00,
	"description": "initial deposit"
}
```

- `GET /api/balance` — retorna `{ "balance": 100.00 }`
- `GET /api/transactions` — lista todas transações

Exemplos curl

```bash
# deposit 100
curl -s -X POST localhost:8080/api/transactions -H "Content-Type: application/json" -d '{"type":"DEPOSIT","amount":100.00,"description":"initial deposit"}'

# withdraw 40
curl -s -X POST localhost:8080/api/transactions -H "Content-Type: application/json" -d '{"type":"WITHDRAW","amount":40.00,"description":"buy"}'

# get balance
curl -s localhost:8080/api/balance

# list transactions
curl -s localhost:8080/api/transactions
```

Notas e suposições

- Uso H2 em memória para simplicidade; dados desaparecem ao reiniciar.
- Não há autenticação/autorizaçã o.
- Validações mínimas: `amount` deve ser > 0; saque é bloqueado se saldo insuficiente.

Testes

```bash
mvn test
```

Próximos passos sugeridos

- Adicionar mais testes (casos de erro, validações de payload).
- Adicionar `Dockerfile` para facilitar execução em contêiner.
- Adicionar CI (GitHub Actions) para build e testes automáticos.

Contato

Abra um PR para mudanças maiores e descreva o objetivo das alterações.
