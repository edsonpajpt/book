# ledger (sample)

Aplicação exemplo: serviço REST que expõe APIs mínimas para um ledger (depósitos, saques, saldo e histórico), usando Spring Boot + JPA + H2 (in-memory).

Como rodar

- Pré-requisitos: JDK 17 e Maven instalados.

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
curl -s -X POST localhost:8080/api/transactions -H "Content-Type: application/json" -d '{"type":"DEPOSIT","amount":100.00}'

# withdraw 40
curl -s -X POST localhost:8080/api/transactions -H "Content-Type: application/json" -d '{"type":"WITHDRAW","amount":40.00}'

# get balance
curl -s localhost:8080/api/balance
```

Notas e suposições

- Uso H2 em memória para simplicidade; dados desaparecem ao reiniciar.
- Não há autenticação.
- Validações mínimas: amount > 0, impede saque se saldo insuficiente.

Testes

```bash
mvn test
```
