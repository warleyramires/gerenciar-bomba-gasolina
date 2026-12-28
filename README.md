# API de Gerenciamento de Posto de Combustível

API REST para gerenciar tipos de combustível, bombas e abastecimentos de um posto. O valor de cada abastecimento é calculado automaticamente a partir do preço por litro do combustível vinculado à bomba.

## Funcionalidades

- CRUD de tipos de combustível, com nome e preço por litro
- CRUD de bombas, cada uma vinculada a um tipo de combustível
- Registro de abastecimentos com data e valor total calculados pelo servidor
- Validação de nome obrigatório, preço não negativo e combustível obrigatório na bomba
- Documentação interativa com Swagger

## Tecnologias

- Java 21
- Spring Boot (Web MVC e Data JPA)
- H2 (banco em memória)
- springdoc-openapi (Swagger UI)
- Lombok
- Maven

## Arquitetura

```
controller/                  → endpoints REST
service/                     → validações e regras de negócio
infrastructure/repository/   → acesso a dados (Spring Data JPA)
infrastructure/entities/     → entidades JPA
```

### Modelo de dados

```
TipoDeCombustivel 1 ─── N BombaDeCombustivel 1 ─── N Abastecimento
(nome, preço/litro)       (nome)                      (data, litros, valor total)
```

## Como executar

Pré-requisito: Java 21. Não é preciso instalar banco de dados, pois o H2 roda em memória e os dados são perdidos ao encerrar a aplicação.

```bash
git clone https://github.com/warleyramires/gerenciar-bomba-gasolina.git
cd gerenciar-bomba-gasolina
./mvnw spring-boot:run
```

No Windows, use `mvnw.cmd spring-boot:run`.

| Recurso | Endereço |
|---|---|
| API | http://localhost:8080/api |
| Swagger UI | http://localhost:8080/swagger-ui.html |
| Console H2 | http://localhost:8080/h2-console |

Para acessar o console H2, use a JDBC URL `jdbc:h2:mem:postodb`, o usuário `sa` e a senha em branco.

## Endpoints

| Método | Rota | Descrição |
|---|---|---|
| POST | `/api/tipo-de-combustivel` | Cadastra um tipo de combustível |
| GET | `/api/tipo-de-combustivel` | Lista os tipos |
| GET | `/api/tipo-de-combustivel/{id}` | Busca por id |
| PUT | `/api/tipo-de-combustivel/{id}` | Atualiza |
| DELETE | `/api/tipo-de-combustivel/{id}` | Remove |
| POST | `/api/bombas-de-combustivel` | Cadastra uma bomba |
| GET | `/api/bombas-de-combustivel` | Lista as bombas |
| GET | `/api/bombas-de-combustivel/{id}` | Busca por id |
| PUT | `/api/bombas-de-combustivel/{id}` | Atualiza |
| DELETE | `/api/bombas-de-combustivel/{id}` | Remove |
| POST | `/api/abastecimento?idBomba={id}&quantidadeEmLitros={litros}` | Registra um abastecimento |
| GET | `/api/abastecimento` | Lista os abastecimentos |

### Exemplo de uso

```bash
# 1. Cadastrar o combustível
curl -X POST http://localhost:8080/api/tipo-de-combustivel \
  -H "Content-Type: application/json" \
  -d '{"nome": "Gasolina Comum", "precoPorLitro": 5.89}'

# 2. Cadastrar a bomba
curl -X POST http://localhost:8080/api/bombas-de-combustivel \
  -H "Content-Type: application/json" \
  -d '{"nome": "Bomba 01", "tipoDeCombustivel": {"id": 1}}'

# 3. Abastecer 20 litros
curl -X POST "http://localhost:8080/api/abastecimento?idBomba=1&quantidadeEmLitros=20"

# 4. Consultar
curl http://localhost:8080/api/abastecimento
```

Resposta da consulta:

```json
[
  {
    "id": 1,
    "bombaDeCombustivel": {
      "id": 1,
      "nome": "Bomba 01",
      "tipoDeCombustivel": {
        "id": 1,
        "nome": "Gasolina Comum",
        "precoPorLitro": 5.89
      }
    },
    "dataAbastecimento": "2026-12-28",
    "quantidadeLitros": 20.0,
    "valorTotal": 117.8
  }
]
```

## Próximos passos

- Tratamento global de exceções, com respostas 400 e 404
- Testes unitários da camada de serviço

## Autor

Desenvolvido individualmente por [Warley Ramires](https://github.com/warleyramires) em fevereiro de 2026.
