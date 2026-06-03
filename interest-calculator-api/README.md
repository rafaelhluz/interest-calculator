# Interest Calculator

API REST em **Java 21 + Spring Boot 3.3** que implementa o cálculo da
calculadora de empréstimos descrita no desafio.

> Apenas back-end. Sem persistência: o cálculo é feito em memória e o
> resultado é devolvido na resposta da chamada.

---

## Como rodar

Pré-requisitos: JDK 21+ e Maven Wrapper já incluído no repositório.

```bash
./mvnw spring-boot:run
```

A aplicação sobe em `http://localhost:8080`. Para mudar a porta:

```bash
SERVER_PORT=9090 ./mvnw spring-boot:run
```

### Rodar os testes

```bash
./mvnw test
```

---

## Endpoint

### `POST /api/loans/calculate`

Recebe os parâmetros do empréstimo e devolve a grid completa.

#### Request

```json
{
  "dataInicial": "2024-01-15",
  "dataFinal": "2024-12-31",
  "primeiroPagamento": "2024-02-15",
  "valorEmprestimo": 10000.00,
  "taxaJuros": 12.0
}
```

| Campo               | Regra                                                                 |
|---------------------|-----------------------------------------------------------------------|
| `dataInicial`       | obrigatório                                                           |
| `dataFinal`         | obrigatório, **maior** que `dataInicial`                              |
| `primeiroPagamento` | obrigatório, **entre** `dataInicial` e `dataFinal` (exclusivo)        |
| `valorEmprestimo`   | obrigatório, > 0                                                      |
| `taxaJuros`         | obrigatório, > 0 e ≤ 1000 — **percentual ao ano** (12.0 = 12% a.a.)   |

#### Response (200 OK)

```json
{
  "valorEmprestimo": 10000.00,
  "parcelas": [
    {
      "dataCompetencia": "2024-01-15",
      "saldoDevedor": 10000.00,
      "numeroParcela": null,
      "totalParcelas": null,
      "total": 0.00,
      "amortizacao": 0.00,
      "saldo": 10000.00,
      "provisao": 0.00,
      "acumulado": 0.00,
      "pago": 0.00
    },
    "..."
  ]
}
```

#### Erros (400 Bad Request)

```json
{
  "timestamp": "2026-06-02T10:15:30Z",
  "status": 400,
  "error": "Bad Request",
  "message": "A data final deve ser maior que a data inicial.",
  "violations": []
}
```

---

## Arquitetura

```
controller/
  LoanController              # camada HTTP
  dto/request                 # CreateLoanRequest (Bean Validation)
  dto/response                # LoanCalculationResponse, InstallmentResponse
service/
  LoanCalculationService      # orquestrador
  LoanValidator               # regras de datas
  PaymentScheduleGenerator    # gera datas da grid e datas de parcelas
  InstallmentCalculator       # cálculo financeiro (Price + provisão diária)
exception/
  GlobalExceptionHandler      # @RestControllerAdvice
  InvalidLoanRequestException
  ApiError                    # payload padrão
```

### Decisões

- **Sem JPA/banco**: o desafio pede apenas o cálculo. Persistência foi
  removida para simplificar e remover dependências externas.
- **Sem Lombok**: classes explícitas (uso de `record` para DTOs imutáveis).
- **`taxaJuros` em % a.a.**: documentado no DTO. A conversão para mensal
  equivalente é feita por `(1 + i_a)^(1/12) − 1` em
  `InstallmentCalculator#monthlyEquivalent`.
- **Day-count 360**: a célula F2 da planilha é aplicada como base do
  cálculo da provisão (`saldo × taxa × dias / 360`).
- **Quantidade total de parcelas (G2)**: corresponde ao número de datas de
  pagamento entre `primeiroPagamento` e `dataFinal` (inclusive).

### Pendência

A lógica financeira em `InstallmentCalculator` ainda **precisa ser
conferida célula a célula** contra a planilha
`Calculadora_Emprestimos.xlsx`. A estrutura de classes está pronta para
receber esses ajustes sem impacto no resto do código.

