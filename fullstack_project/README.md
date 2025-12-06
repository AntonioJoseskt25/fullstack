# Fullstack Demo Project (React + Spring Boot)

## Structure
- backend/  -> Spring Boot application (Maven)
- frontend/ -> React (Vite)

## How to run locally (development)
### Backend
- Java 17+
- mvn spring-boot:run

### Frontend
- Node 18+
- npm install
- npm run dev

## Notes
- The backend includes simple register/login endpoints (mock token returned).
- To enable real JWT, extend AuthController and SecurityConfig with JWT filter (placeholders present).
- Configure Aiven MySQL by setting environment variables:
  - JDBC_DATABASE_URL
  - JDBC_DATABASE_USERNAME
  - JDBC_DATABASE_PASSWORD
