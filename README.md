# 🏦 Bank Account Management System

A RESTful API built with **Spring Boot** for managing bank accounts with full CRUD operations, Validation, and Exception Handling.

---

## 🛠️ Tech Stack

| Technology | Version |
|---|---|
| Java | 17 |
| Spring Boot | 3.5.x |
| Spring Data JPA | - |
| MySQL | 8.x |
| Lombok | - |
| Maven | - |

---

## 📁 Project Structure

```
com.mm.BankAccountManagementSystem
├── entity
│   └── Account.java
├── repository
│   └── AccountRepository.java
├── service
│   └── AccountService.java
├── controller
│   └── AccountController.java
└── exception
    ├── AccountNotFoundException.java
    ├── InsufficientBalanceException.java
    └── GlobalExceptionHandler.java
```

---

## ⚙️ Setup & Installation

### 1. Clone the repository
```bash
git clone https://github.com/mayurdmali/Bank-Account-Management-System.git
cd BankAccountManagementSystem
```

### 2. Configure `application.properties`
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/bankdb?createDatabaseIfNotExist=true
spring.datasource.username=root
spring.datasource.password=yourpassword
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
server.port=8081
```

### 3. Run the application
```bash
mvn spring-boot:run
```

> Database and tables will be created **automatically** on startup.

---

## 📋 Account APIs

### Create Account
```
POST http://localhost:8080/accounts

{
    "holderName": "Mayur Mali",
    "balance": 5000.0,
    "accountType": "SAVINGS"
}
```

### Get All Accounts
```
GET http://localhost:8080/accounts
```

### Get Account by ID
```
GET http://localhost:8080/accounts/{id}
```

### Deposit Money
```
PUT http://localhost:8080/accounts/{id}/deposit

{
    "amount": 1000.0
}
```

### Withdraw Money
```
PUT http://localhost:8080/accounts/{id}/withdraw

{
    "amount": 500.0
}
```

### Transfer Money
```
PUT http://localhost:8080/accounts/transfer

{
    "fromId": 1,
    "toId": 2,
    "amount": 1000.0
}
```

### Delete Account
```
DELETE http://localhost:8080/accounts/{id}
```

### Search by Name
```
GET http://localhost:8080/accounts/search/name?name=john
```

### Search by Account Type
```
GET http://localhost:8080/accounts/search/type?accountType=SAVINGS
```

---

## 📊 API Endpoints Summary

| Method | URL | Description |
|---|---|---|
| POST | `/accounts` | Create account |
| GET | `/accounts` | Get all accounts |
| GET | `/accounts/{id}` | Get by id |
| PUT | `/accounts/{id}/deposit` | Deposit money |
| PUT | `/accounts/{id}/withdraw` | Withdraw money |
| PUT | `/accounts/transfer` | Transfer money |
| DELETE | `/accounts/{id}` | Delete account |
| GET | `/accounts/search/name?name=` | Search by name |
| GET | `/accounts/search/type?accountType=` | Search by type |

---

## ✅ Validations

| Field | Validation |
|---|---|
| `holderName` | Not null, Size 2-50 characters |
| `balance` | Cannot be negative |
| `accountType` | Not null, SAVINGS or CURRENT |

**Validation Error Response:**
```json
{
    "holderName": "Name must be between 2 and 50 characters",
    "balance": "Balance cannot be negative"
}
```

---

## ⚠️ Exception Handling

| Exception | HTTP Status | Message |
|---|---|---|
| Account Not Found | 404 | `Account not found with id: 99` |
| Insufficient Balance | 400 | `Insufficient balance! Available balance: 500.0` |
| Validation Error | 400 | Field wise error messages |
| Generic Error | 500 | `Something went wrong!` |

---

## 📦 Dependencies

```xml
<dependencies>
    <dependency>
        <groupId>org.springframework.boot</groupId>
        <artifactId>spring-boot-starter-web</artifactId>
    </dependency>
    <dependency>
        <groupId>org.springframework.boot</groupId>
        <artifactId>spring-boot-starter-data-jpa</artifactId>
    </dependency>
    <dependency>
        <groupId>org.springframework.boot</groupId>
        <artifactId>spring-boot-starter-validation</artifactId>
    </dependency>
    <dependency>
        <groupId>com.mysql</groupId>
        <artifactId>mysql-connector-j</artifactId>
        <scope>runtime</scope>
    </dependency>
    <dependency>
        <groupId>org.projectlombok</groupId>
        <artifactId>lombok</artifactId>
        <optional>true</optional>
    </dependency>
</dependencies>
```

---

## 👨‍💻 Author

**Your Name**
- GitHub: https://github.com/mayurdmali
- LinkedIn: www.linkedin.com/in/mayurmali16

---

## 📄 License

This project is open source and available under the [MIT License](LICENSE).
