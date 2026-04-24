# 📚 API de Cursos - Spring Boot

## 📌 Sobre o projeto

Este projeto é uma API REST desenvolvida em Spring Boot para gerenciamento de cursos de programação.

A aplicação permite realizar operações de CRUD (Create, Read, Update, Delete), além de funcionalidades extras como filtro de busca e ativação/desativação de cursos.

---

## 🚀 Funcionalidades

A API possui as seguintes funcionalidades:

- Criar um novo curso
- Listar todos os cursos
- Atualizar um curso pelo ID
- Remover um curso pelo ID
- Ativar/Desativar um curso (toggle)

---

## 🧱 Estrutura da entidade Curso

A entidade Curso possui os seguintes atributos:

- `id` → Identificador único (UUID)
- `name` → Nome do curso
- `category` → Categoria do curso
- `professor` → Professor responsável
- `active` → Status do curso (ativo/inativo)
- `created_at` → Data de criação (automática)
- `updated_at` → Data de atualização (automática)

---

## 🌐 Endpoints da API

### 🔹 Criar curso
**POST** `/cursos`

Body:
```json
{
  "name": "Java Spring Boot",
  "category": "Backend",
  "professor": "Freitas"
}