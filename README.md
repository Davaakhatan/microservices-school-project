# 🧩 Spring Boot Microservices Monorepo

This monorepo includes the following microservices built using Spring Boot and Spring Cloud:

### 📦 Services Included:
| Service           | Port  | Description                                 |
|------------------|-------|---------------------------------------------|
| `config-server`   | 8888  | Centralized configuration using Spring Cloud Config |
| `discovery-server`| 8761  | Eureka Discovery Server                     |
| `gateway`         | 8222  | API Gateway (Spring Cloud Gateway)          |
| `students`        | 8090  | Student Microservice                        |
| `schools`         | 8070  | School Microservice                         |

---

## 📁 Project Structure

```
spring-microservices-monorepo/
│
├── config-server/
├── discovery-server/
├── gateway/
├── students/
└── schools/
```

---

## 🚀 How to Run Each Service

### 1️⃣ Start Config Server
```bash
cd config-server
mvn spring-boot:run
```

### 2️⃣ Start Eureka Discovery Server
```bash
cd discovery-server
mvn spring-boot:run
```

### 3️⃣ Start Students Microservice
```bash
cd students
mvn spring-boot:run
```

### 4️⃣ Start Schools Microservice
```bash
cd schools
mvn spring-boot:run
```

### 5️⃣ Start Gateway
```bash
cd gateway
mvn spring-boot:run
```

---

## 🌐 API Endpoints

| Service     | Endpoint                             |
|-------------|--------------------------------------|
| Students    | `GET /api/v1/students`               |
|             | `POST /api/v1/students`              |
| Schools     | `GET /api/v1/schools`                |
|             | `POST /api/v1/schools`               |
|             | `GET /api/v1/schools/with-students/{id}` |
| Gateway     | Routes traffic based on `/api/v1/...` |
| Discovery   | Dashboard at `http://localhost:8761` |
| Config      | Loads config from `config-repo`      |

---

## 🛠️ Prerequisites

- Java 17 or higher
- Maven
- Git
- Spring Boot 3.2.x (not 3.5.x)
- Spring Cloud 2025.0.x (official release)

---

## ✅ Git Setup (Monorepo)

```bash
git init
git add .
git commit -m "Initial commit - All 5 Spring Boot microservices"
git remote add origin https://github.com/your-username/spring-microservices-monorepo.git
git push -u origin main
```

---

## 📚 Notes

- All configs are managed via `config-server` from a remote or local Git repo.
- Services use Eureka for service discovery.
- Gateway automatically routes to `students` and `schools` services using `Path` predicates.

---

## 👨‍💻 Author

Davaakhatan Zorigtbaatar  
Built with ❤️ using Spring Boot