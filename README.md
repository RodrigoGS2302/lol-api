# 🎮 LOL API

![Java](https://img.shields.io/badge/Java-17-orange)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-4.x-brightgreen)
![PostgreSQL](https://img.shields.io/badge/PostgreSQL-Database-blue)
![Maven](https://img.shields.io/badge/Maven-Build-red)

API REST desenvolvida com **Java** e **Spring Boot** para consumir dados públicos dos campeões do **League of Legends** através da API **Data Dragon**, armazená-los em um banco de dados **PostgreSQL** e disponibilizar endpoints próprios para consulta.

---

# 📖 Sobre o projeto

Este projeto foi desenvolvido com o objetivo de praticar conceitos fundamentais do desenvolvimento Back-End utilizando Java e Spring Boot.

Durante o desenvolvimento foram aplicados conceitos como:

- Consumo de API externa
- Desserialização de JSON
- Spring Boot
- Spring Data JPA
- PostgreSQL
- Desenvolvimento de APIs REST
- DTOs
- Persistência de dados
- Regras de negócio
- Organização em camadas (Controller, Service e Repository)

---

# 🚀 Tecnologias utilizadas

- Java 17
- Spring Boot
- Spring Web
- Spring Data JPA
- PostgreSQL
- OpenFeign
- Jackson
- Maven
- Git
- GitHub
- DBeaver

---

# 📂 Estrutura do projeto

```text
src
├── client
│   ├── dto
│   └── DataDragonClient
│
├── controller
│
├── models
│   ├── dto
│   └── entity
│
├── repositories
│
├── service
│
└── resources
    └── application.properties
```

---

# 🌐 API Externa

Os dados dos campeões são obtidos através da API pública do League of Legends (**Data Dragon**).

Consultar versões:

```http
GET https://ddragon.leagueoflegends.com/api/versions.json
```

Consultar campeões:

```http
GET https://ddragon.leagueoflegends.com/cdn/{version}/data/pt_BR/champion.json
```

Documentação oficial:

https://developer.riotgames.com/docs/lol

---

# 📡 Endpoints

## Buscar um campeão na API e salvar no banco

```http
GET /champion/{name}
```

Exemplo:

```http
GET /champion/lux
```

---

## Listar todos os campeões salvos

```http
GET /champion
```

---

## Consultar atributos de um campeão por nível

```http
GET /champion/{name}/stats?level={level}
```

Exemplo:

```http
GET /champion/lux/stats?level=5
```

Resposta:

```json
{
  "name": "Lux",
  "level": 5,
  "hp": 976.0,
  "mp": 532.0,
  "moveSpeed": 330,
  "armor": 41.8,
  "spellBlock": 35.2,
  "attackRange": 550,
  "hpRegen": 7.7,
  "mpRegen": 12.2,
  "crit": 0.0,
  "attackDamage": 54.0,
  "attackSpeed": 12.669
}
```

---

# 🧠 Regra de negócio

Os atributos do campeão são calculados dinamicamente de acordo com o nível informado.

Fórmula utilizada:

```text
atributoFinal = atributoInicial + (atributoPorNivel × (nível - 1))
```

Exemplo:

```text
HP inicial = 560

HP por nível = 104

Nível = 5

560 + (104 × 4)

HP final = 976
```

---

# ▶️ Como executar o projeto

Clone o repositório:

```bash
git clone https://github.com/RodrigoGS2302/lol-api.git
```

Entre na pasta do projeto:

```bash
cd lol-api
```

Configure o banco PostgreSQL no arquivo:

```properties
application.properties
```

Execute a aplicação:

```bash
./mvnw spring-boot:run
```

ou execute a classe:

```text
LolApiApplication
```

---

# 🗄️ Banco de Dados

O projeto utiliza PostgreSQL para persistência dos campeões.

Exemplo de configuração:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/lolapidb
spring.datasource.username=root
spring.datasource.password=root

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

---

# 📸 Demonstração

### Consulta de campeão por nível

> Adicione aqui um print do Postman.

```
images/postman.png
```

---

### Banco de dados PostgreSQL

> Adicione aqui um print da tabela no DBeaver.

```
images/database.png
```

---

# 👨‍💻 Autor

**Rodrigo Gomes Santos**

📍 Brasília - DF

### Contato

- LinkedIn: https://linkedin.com/in/rodrigo-gomes-31911994
- GitHub: https://github.com/RodrigoGS2302

---

⭐ Caso tenha gostado do projeto, fique à vontade para deixar uma estrela no repositório.
