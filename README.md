# VaultSafe — React + Spring Boot + MySQL Password Manager

Portfolio project using:
- React + Vite
- Spring Boot 3
- Spring Security
- JWT authentication
- MySQL + JPA/Hibernate
- BCrypt password hashing
- AES-GCM encryption for saved credential passwords

## Prerequisites
- Java 17+
- Maven 3.9+
- Node.js 18+
- MySQL 8+

## 1. Create the MySQL database

```sql
CREATE DATABASE vaultsafe;
```

## 2. Configure the backend

Edit `backend/src/main/resources/application.properties`:

```properties
spring.datasource.username=root
spring.datasource.password=YOUR_MYSQL_PASSWORD
app.jwt.secret=change-this-to-a-long-random-secret-at-least-32-characters
app.encryption.key=change-this-to-a-32-byte-base64-key
```

For a real deployment, use environment variables/secrets instead of committing keys.

## 3. Start Spring Boot

From `backend`:

```bash
mvn spring-boot:run
```

The API runs on `http://localhost:8080`.

## 4. Start React

From `frontend`:

```bash
npm install
npm run dev
```

Open the Vite URL, usually `http://localhost:5173`.

## Features
- Register/login
- JWT protected API
- BCrypt password hashing
- Add, edit, delete credentials
- Search credentials
- Secure random password generator
- AES-GCM encryption of stored credential passwords
- MySQL persistence
- Responsive React dashboard

This is a portfolio/learning project. Do not use it for real secrets without a professional security review.
