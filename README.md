# CareerConnect-AI

CareerConnect-AI is a Spring Boot REST API project developed for managing campus placements. It allows administrators to manage students, companies, placement drives, and job applications. The project also includes AI Career Assistant integration using Ollama for placement guidance and interview preparation.

---

## Features

- Student Management
- Company Management
- Placement Drive Management
- Job Application Management
- Eligibility Validation
- REST APIs
- AI Career Assistant (Ollama)
- H2 In-Memory Database

---

## Technology Stack

- Java 21
- Spring Boot
- Maven
- H2 Database
- REST API
- Ollama (Local LLM)

---

## Project Structure

```
src/main/java/com/careerconnect
├── controller
├── service
├── repository
├── entity
├── dto
├── policy
├── config
├── chat
├── util
└── exception
```

---

## Installation & Setup

1. Clone the repository.
2. Open the project in VS Code or IntelliJ IDEA.
3. Run:

```bash
mvn spring-boot:run
```

4. The application starts on:

```
http://localhost:8080
```

---

## API Endpoints

### Students

- GET /students
- GET /students/{id}
- POST /students
- PUT /students
- DELETE /students/{id}

### Companies

- GET /companies
- GET /companies/{id}
- POST /companies
- PUT /companies
- DELETE /companies/{id}

### Placement Drives

- GET /drives
- GET /drives/{id}
- POST /drives
- PUT /drives
- DELETE /drives/{id}

### Applications

- GET /applications
- GET /applications/{id}
- POST /applications
- PUT /applications
- DELETE /applications/{id}

---

## AI Career Assistant

The project integrates Ollama as a local Large Language Model (LLM) to provide:

- Placement guidance
- Interview preparation
- Placement FAQs
- Career assistance

---

## Sample API Response

```json
{
  "id": "S001",
  "name": "Harshit Chauhan",
  "email": "harshit@gmail.com"
}
```

---

## Design Patterns Used

- Repository Pattern
- Strategy Pattern
- Adapter Pattern

---

## Future Enhancements

- JWT Authentication
- MySQL Integration
- React Frontend
- Email Notifications
- Docker Deployment

---

## Author

**Harshit Chauhan**
