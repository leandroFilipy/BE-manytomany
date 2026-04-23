# 🔗 Backend Many-to-Many - API REST 🚀

![Java](https://img.shields.io/badge/Java-Backend-ED8B00?style=for-the-badge&logo=java&logoColor=white)
![Spring](https://img.shields.io/badge/Spring-Boot-green?style=for-the-badge)
![JPA](https://img.shields.io/badge/JPA-Hibernate-blue?style=for-the-badge)
![MySQL](https://img.shields.io/badge/MySQL-Database-orange?style=for-the-badge)

---

# 🚀 Sobre o Projeto

Este projeto é uma **API backend em Java com Spring Boot**, focada na implementação de relacionamento **Many-to-Many (N:N)** utilizando **JPA/Hibernate**.

Esse tipo de relacionamento é muito comum em sistemas reais, onde várias entidades se relacionam entre si.

---

# 🎯 Objetivo

O projeto foi desenvolvido para praticar:

✔ Relacionamento **Many-to-Many**  
✔ Uso de **tabela intermediária (Join Table)**  
✔ Estruturação de API REST  
✔ Boas práticas de backend  

---

# 🧠 O que é Many-to-Many?

No relacionamento **N:N**, várias entidades podem se relacionar com várias outras.

### 📌 Exemplo clássico:

```
Aluno ↔ Curso
```

Ou seja:

- Um aluno pode estar em vários cursos  
- Um curso pode ter vários alunos  

---

# 🔗 Tabela Intermediária

Para funcionar no banco, o Many-to-Many utiliza uma tabela auxiliar:

```
aluno_curso
```

Com:

- aluno_id  
- curso_id  

---

# 🏗 Estrutura do Projeto

```
src
│
├── controller
├── service
├── repository
├── model
└── dto
```

---

# 📂 Camadas

## 🌐 Controller

Expõe os endpoints da API.

```http
GET /alunos
POST /cursos
```

---

## ⚙ Service

Regras de negócio.

✔ valida dados  
✔ gerencia relações  

---

## 🗄 Repository

Comunicação com o banco.

✔ CRUD automático  

---

## 📦 Model

Define as entidades e o relacionamento.

Exemplo:

```java
@ManyToMany
@JoinTable(
    name = "aluno_curso",
    joinColumns = @JoinColumn(name = "aluno_id"),
    inverseJoinColumns = @JoinColumn(name = "curso_id")
)
private List<Curso> cursos;
```

---

## 🔄 DTO

Controla dados enviados/recebidos.

---

# 🔄 Fluxo da Aplicação

```
Cliente → Controller → Service → Repository → Banco
```

---

# 🌐 Endpoints

```http
GET /dados
POST /dados
PUT /dados/{id}
DELETE /dados/{id}
```

---

# 🛠 Tecnologias Utilizadas

- ☕ Java  
- 🌱 Spring Boot  
- 🗄 JPA / Hibernate  
- 🐬 MySQL  
- 📄 JSON  

---

# 💻 Como Rodar

### 1️⃣ Clonar

```bash
git clone https://github.com/seu-repositorio/backend-manytomany.git
```

---

### 2️⃣ Configurar banco

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/seu_banco
spring.datasource.username=root
spring.datasource.password=senha
```

---

### 3️⃣ Executar

Rodar a aplicação.

---

# 🔥 Melhorias Futuras

✨ Paginação  
✨ Filtros avançados  
✨ DTOs mais específicos  
✨ Swagger  
✨ Autenticação JWT  

---

# 👨‍💻 Autor

**Leandro Mogador ++ 🚀**

---

# ⭐ Conclusão

Este projeto demonstra como implementar corretamente um relacionamento **Many-to-Many**, essencial em sistemas reais.

---

🔥 Fundamental para dominar modelagem de banco e APIs profissionais!
