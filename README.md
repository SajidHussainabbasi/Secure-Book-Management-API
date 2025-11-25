# 📚 Secure Book Management API

## 🧩 Description
A secure **Spring Boot REST API** for managing books.  
Users can register, login, and manage their own books. All operations are protected using **JWT authentication**, and passwords are securely hashed with **BCrypt**.

Each book stored includes:  
`id`, `title`, `author`, `publishedYear`, `user_id` (owner).

---

## ⚙️ Features
- **POST /api/auth/register** → Register a new user (**200 OK**)
- **POST /api/auth/login** → Login and receive JWT token (**200 OK**)

- **POST /api/books** → Create a new book for the authenticated user (**200 OK**)
- **GET /api/books** → Retrieve all books for the authenticated user (**200 OK**)
- **GET /api/books/{id}** → Retrieve a single book by ID (**200 OK**)
- **PUT /api/books/{id}** → Update a book (only if owned by the user) (**200 OK**)
- **DELETE /api/books/{id}** → Delete a book (only if owned by the user) (**200 OK**)

---

## 💡 Concepts Used
- **Spring Boot** for building RESTful backend services
- **JWT (JSON Web Tokens)** for authentication
- **BCrypt** for password hashing
- **Spring Data JPA** for ORM and database persistence
- **DTO Mapping** → JSON → DTO → Entity
- **Custom Exceptions** (`RuntimeException` used for simplicity, can be extended)
- **Global Exception Handling** for clean API error responses
- **Security Layer** → `JwtAuthenticationFilter` validates JWT and sets Spring Security context
- **Clean Layered Architecture**  
  `Controller → Service → Repository → Entity → DTO → Security → Exception`

---

## 🔁 User & Book Flow
1. **User Registration**
    - Send POST request to `/api/auth/register` with username, email, and password
    - Password is hashed and user is saved in the database
2. **User Login**
    - Send POST request to `/api/auth/login` with username and password
    - If valid, receive a JWT token
3. **Access Book Routes**
    - Send the JWT in the `Authorization` header:
      ```
      Authorization: Bearer <your_jwt_token>
      ```
    - Only authenticated users can access `/api/books` routes
    - Users can only view, update, or delete their own books

---

## 🧠 Learning Focus
- JWT-based **stateless authentication**
- Password security with **BCrypt**
- Proper **authorization** checks for user-specific resources
- RESTful CRUD operations for a protected resource
- Mapping between **DTOs and entities**
- Exception handling for clean API responses

---

## 🧑‍💻 Developed By
**Name:** Sajid Hussain  
**Project:** Secure Book Management API  
**Language:** ☕ Java  
**Date:** 25 November 2025
