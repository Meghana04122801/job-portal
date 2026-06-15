# PS-13 Job Portal Run Guide

This project keeps the same structure:

- `backend/backend` - Spring Boot REST API with PostgreSQL/JPA
- `gateway/gateway-fastapi` - FastAPI gateway
- `frontend/frontend-react` - React + Vite frontend

## Features Implemented

- Job posting and listing
- Job detail view
- User registration and login
- Job discovery by search, skills, interests, and location
- Application submission
- Application status tracking by applicant email
- Application status update from the UI
- Sample jobs seeded automatically when the database is empty

## Start Order

1. Start PostgreSQL and create the database:

```sql
CREATE DATABASE jobportal;
```

2. Start Spring Boot backend from `backend/backend`.

If Maven is installed:

```powershell
mvn spring-boot:run
```

Or run `BackendApplication.java` from your IDE.

3. Start FastAPI gateway from `gateway/gateway-fastapi`.

```powershell
venv\Scripts\activate
uvicorn app.main:app --reload --port 8000
```

4. Start React frontend from `frontend/frontend-react`.

```powershell
npm run dev
```

Open:

```text
http://localhost:5173
```

## Main API Flow

Frontend calls FastAPI:

```text
React -> http://localhost:8000
```

FastAPI forwards requests to Spring Boot:

```text
FastAPI -> http://localhost:8080
```

Spring Boot saves data in PostgreSQL:

```text
Spring Boot -> jobportal database
```
