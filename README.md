# sfz-agenda

Sus Fila Zero - Agendamento e cancelamento de consultas.

## Executar

Requisitos: Java 21 ou superior e Maven 3.9.15 ou superior.

```bash
mvn spring-boot:run
```

A aplicação inicia em `http://localhost:8081`.

## Testar a API com Postman

Inicie a aplicação e importe `postman/sfz-agenda.postman_collection.json` no Postman. A coleção usa `http://localhost:8081` como endereço padrão.

Execute **Criar agendamento** primeiro. A requisição gera uma data/hora futura e salva automaticamente o ID retornado; use esse ID nas requisições **Buscar agendamento por ID** e **Cancelar agendamento**. **Listar agendamentos** retorna todos os registros.

| Método | Endpoint | Descrição |
| --- | --- | --- |
| `POST` | `/api/agendamentos` | Cria um agendamento com `nomePaciente`, `especialidade` e `dataHora` futura no formato ISO, por exemplo `2030-05-20T14:30:00`. |
| `GET` | `/api/agendamentos` | Lista os agendamentos. |
| `GET` | `/api/agendamentos/{id}` | Consulta um agendamento pelo ID. |
| `POST` | `/api/agendamentos/{id}/cancelamento` | Cancela um agendamento ativo. |

Os agendamentos são armazenados em memória e serão perdidos ao reiniciar a aplicação.

Exemplo do corpo para criar um agendamento:

```json
{
  "nomePaciente": "Maria Silva",
  "especialidade": "Cardiologia",
  "dataHora": "2030-05-20T14:30:00"
}
```
