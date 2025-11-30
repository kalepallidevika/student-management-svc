# 📚 Student Management Service – API Documentation

Base URL:
```
/api/students
```

---

## 1️⃣ **Create Student**
### **POST** `/api/students`

#### Request Body
```json
{
  "firstName": "Devika",
  "lastName": "Kalepalli",
  "email": "devika@test.com",
  "age": 22
}
```

#### Response (201 Created)
```json
{
  "id": 1,
  "firstName": "Devika",
  "lastName": "Kalepalli",
  "email": "devika@test.com",
  "age": 22
}
```

---

## 2️⃣ **Get All Students**
### **GET** `/api/students`

#### Response
```json
[
  {
    "id": 1,
    "firstName": "Devika",
    "lastName": "Kalepalli",
    "email": "devika@test.com",
    "age": 22
  }
]
```

---

## 3️⃣ **Get Student by ID**
### **GET** `/api/students/{id}`

#### Response
```json
{
  "id": 1,
  "firstName": "Devika",
  "lastName": "Kalepalli",
  "email": "devika@test.com",
  "age": 22
}
```

#### Error (404)
```json
{
  "error": "STUDENT_NOT_FOUND",
  "message": "Student with ID 10 not found",
  "status": 404,
  "timestamp": "2025-01-01T10:00:00Z"
}
```

---

## 4️⃣ **Update Student**
### **PUT** `/api/students/{id}`

#### Request Body
```json
{
  "firstName": "Devika",
  "lastName": "K",
  "email": "devika@test.com",
  "age": 23
}
```

#### Response
```json
{
  "id": 1,
  "firstName": "Devika",
  "lastName": "K",
  "email": "devika@test.com",
  "age": 23
}
```

---

## 5️⃣ **Delete Student**
### **DELETE** `/api/students/{id}`

#### Response (204 No Content)

---

## 6️⃣ **Search Student by Email**
### **GET** `/api/students/search?email=devika@test.com`

#### Response
```json
{
  "id": 1,
  "firstName": "Devika",
  "lastName": "Kalepalli",
  "email": "devika@test.com",
  "age": 22
}
```

---

## 🛑 Error Structure (Global Exceptions)
Every error returns:

```json
{
  "error": "STUDENT_NOT_FOUND",
  "message": "Student with ID 10 not found",
  "status": 404,
  "timestamp": "2025-01-01T10:00:00Z",
  "path": "/api/students/10"
}
```

---

## ✔️ Supported HTTP Status Codes
| Code | Meaning |
|------|---------|
| 200 | OK |
| 201 | Created |
| 204 | No Content |
| 400 | Bad Request |
| 404 | Not Found |
| 500 | Internal Server Error |

