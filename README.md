# Student Management Service

A Spring Boot–based microservice for managing student data with complete CRUD operations, DTO mapping, global exception handling, and structured logging. This service is designed to be integration-ready and follows clean architecture principles.

---

## 🚀 Features
- CRUD APIs for Student entity
- DTO ↔ Entity mapping using ModelMapper (or custom mapping)
- Global exception handling with custom API error structure
- Service + Repository layered architecture
- Logging for every service method
- Validations using Javax/Spring Validation
- Swagger/OpenAPI integration
- Easily extensible for larger microservices architecture

---

## 🏗️ Tech Stack

| Layer | Technology |
|------|------------|
| Language | Java 17+ |
| Framework | Spring Boot |
| DB Layer | Spring Data JPA, Hibernate |
| Database | MySQL / PostgreSQL |
| Build Tool | Maven |
| Utilities | Lombok, ModelMapper |
| API Docs | Swagger / SpringDoc OpenAPI |

---

## 📁 Project Structure
```
student-management-svc
 ├── src/main/java
 │   └── com.example.student
 │       ├── controller
 │       ├── service
 │       ├── serviceImpl
 │       ├── repository
 │       ├── dto
 │       ├── entity
 │       ├── exception
 │       └── StudentManagementSvcApplication
 ├── src/main/resources
 │   ├── application.properties
 ├── pom.xml
 └── README.md
```

---

## ⚙️ Running the Application

### 1️⃣ Clone the repository
```bash
git clone https://github.com/<your-username>/student-management-svc.git
cd student-management-svc
```

### 2️⃣ Configure Database
Update `src/main/resources/application.properties`:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/studentdb
spring.datasource.username=root
spring.datasource.password=yourpassword

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

### 3️⃣ Run the application
```bash
mvn spring-boot:run
```

OR run main class:

```
StudentManagementSvcApplication.java
```

---

## 📘 API Documentation

See full docs here → [API Documentation](API_DOCUMENTATION.md)

➡️ If Swagger is enabled, visit:
```
http://localhost:8080/swagger-ui/index.html
```

---

## 🧪 Testing (via cURL or Postman)

Example Create Request:

```bash
curl -X POST http://localhost:8080/api/students \
  -H "Content-Type: application/json" \
  -d '{
        "firstName": "Devika",
        "lastName": "Kalepalli",
        "email": "devika@test.com",
        "age": 22
      }'
```

---

## 🏷️ License
This project is open-source and available under the MIT License.

