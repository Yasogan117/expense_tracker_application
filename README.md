# 💰 Expense Tracker Application

A Full Stack Expense Tracker built using **Java, Spring Boot, React.js, and PostgreSQL**, with JWT-based authentication and AI integration using Spring AI and Ollama.

The application is designed to help users manage their personal finances, organize expenses, and understand their spending through a modern web interface.

---

## 📌 1. Project Overview

**Project Name:** Expense Tracker Application

**Project Type:** Full Stack Web Application

**Backend:** Java 17 + Spring Boot 4.0.1

**Frontend:** React.js 19 + Vite

**Database:** PostgreSQL

**Authentication:** JWT Authentication

**AI Integration:** Spring AI + Ollama

### Objective

The main objective of this project is to provide a centralized platform for managing personal expenses and improving financial awareness through digital expense tracking and AI-assisted functionality.

## ✨ 2. Technologies Used

### Backend Technologies

| Technology | Purpose |
|---|---|
| Java 17 | Programming Language |
| Spring Boot 4.0.1 | Backend Framework |
| Spring Data JPA | Database Operations |
| Spring Security | Security |
| JWT | Authentication |
| PostgreSQL | Database |
| Hibernate | ORM |
| Spring AI | AI Integration |
| Ollama | Local LLM Integration |
| Maven | Build Management |

### Frontend Technologies

| Technology | Purpose |
|---|---|
| React.js 19 | UI Development |
| Vite | Development Server |
| Axios | API Communication |
| React Router 7 | Navigation |
| Recharts | Data Visualization |
| Framer Motion | Animations |
| Lucide React | Icons |
| React Hot Toast | Notifications |
| Tailwind CSS | Styling |

## 🏗️ 3. Project Structure

```text
expense_tracker_application/
│
├── expense-tracker-backend/
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/
│   │   │   └── resources/
│   │   │       └── application.properties
│   │   └── test/
│   └── pom.xml
│
├── expense-tracker-frontend/
│   ├── public/
│   ├── src/
│   ├── package.json
│   ├── vite.config.js
│   └── index.html
│
└── README.md
```

## 🔐 4. Authentication Workflow

The application uses JWT-based authentication with Spring Security.

1. User opens the application.
2. User registers an account.
3. User enters login credentials.
4. Frontend sends authentication details to the backend.
5. Backend validates the credentials.
6. Backend generates an authentication token when login succeeds.
7. Frontend uses the token for protected API requests.
8. Backend validates the token before allowing protected operations.

### Authentication Flowchart

```mermaid
flowchart TD
    A([Start]) --> B[Open Application]
    B --> C{Existing User?}
    C -->|No| D[Register Account]
    C -->|Yes| E[Login]
    D --> E
    E --> F[Send Credentials to Backend]
    F --> G[Validate Credentials]
    G --> H{Valid?}
    H -->|No| I[Display Error]
    I --> E
    H -->|Yes| J[Generate JWT Token]
    J --> K[Store Authentication State]
    K --> L[Access Protected Pages]
    L --> M([End])
```

## 💸 5. Expense Management Workflow

The expense management module is intended to support the central expense-tracking process.

Typical workflow:

1. User logs in.
2. User opens the expense management section.
3. User enters expense information.
4. Frontend sends the request using Axios.
5. Spring Boot receives the request.
6. Backend validates the submitted data.
7. Service layer processes the business logic.
8. Repository layer communicates with PostgreSQL.
9. Backend returns the response.
10. Frontend updates the displayed information.

### Expense Management Flowchart

```mermaid
flowchart TD
    A([Start]) --> B[User Login]
    B --> C[Open Dashboard]
    C --> D[Expense Management]
    D --> E[Enter Expense Details]
    E --> F[Submit Request]
    F --> G[Backend Validation]
    G --> H{Valid Data?}
    H -->|No| I[Return Error]
    I --> E
    H -->|Yes| J[Service Layer]
    J --> K[Repository Layer]
    K --> L[(PostgreSQL Database)]
    L --> M[Return Response]
    M --> N[Update Frontend]
    N --> O([End])
```

## 🤖 6. AI Integration

The backend includes Spring AI and the Ollama model starter.

The configured local AI model is:

**Llama 3.2**

AI service configuration:

- Spring AI
- Ollama
- Local model execution
- Configurable model temperature

Ollama provides a way to run supported language models locally.

The AI functionality can be used for financial assistance and expense-related insights where
