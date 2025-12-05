# API de Tarefas (Spring Boot)

API REST simples para cadastrar, listar, buscar, atualizar e remover tarefas, contendo nome, data de entrega e responsavel. O requisito de mostrar o RU vale apenas para os prints do Postman; a API nao tem campo especifico para isso.

## Endpoints
- `POST /api/tarefas` - cria tarefa.
- `GET /api/tarefas` - lista todas.
- `GET /api/tarefas/{id}` - busca por id.
- `PUT /api/tarefas/{id}` - atualiza.
- `DELETE /api/tarefas/{id}` - remove.

## Exemplo de payload
```json
{
  "nome": "Trabalho de BD",
  "dataEntrega": "2025-12-10",
  "responsavel": "Fulano"
}
```

## Como rodar
- Requisitos: Java 17 e MySQL locais.
- Configure credenciais via variaveis de ambiente (ou edite `src/main/resources/application.properties`):
  - `DB_URL` (padrao: `jdbc:mysql://localhost:3306/tarefasdb?createDatabaseIfNotExist=true&useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC`)
  - `DB_USER` (padrao: `root`)
  - `DB_PASS` (padrao: `password`)
- Subir API: `./mvnw spring-boot:run`
- Testes de integracao (MockMvc + H2 em memoria): `./mvnw test`

## Postman / evidencias do trabalho
- Para os prints exigidos (create/list/update/delete), inclua seu nome e RU em `nome` ou `responsavel` (ex.: `Fulano - RU123456`). Isso basta para comprovar cada etapa no PDF do trabalho.

## Exemplos curl
- Criar: `curl -X POST http://localhost:8080/api/tarefas -H "Content-Type: application/json" -d '{"nome":"Trabalho","dataEntrega":"2025-12-10","responsavel":"Fulano"}'`
- Listar: `curl http://localhost:8080/api/tarefas`
- Atualizar: `curl -X PUT http://localhost:8080/api/tarefas/1 -H "Content-Type: application/json" -d '{"nome":"Trabalho 2","dataEntrega":"2025-12-15","responsavel":"Beltrano"}'`
- Remover: `curl -X DELETE http://localhost:8080/api/tarefas/1`
