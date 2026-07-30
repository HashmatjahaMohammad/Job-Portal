# Job Portal — Full Stack Web Application

A full-stack Job Portal built with **Spring Boot** (backend) and **React** (frontend).

## Features
- Job Seeker can register, browse jobs, apply and track application status
- Employer can post jobs, view applicants, accept or reject them
- JWT-ready authentication with role-based access (EMPLOYER / SEEKER)
- Profile management — update name, password, delete account
- Real-time applicant notification badge for employers

## Tech Stack
**Backend:** Java, Spring Boot 3, Spring Security, Spring Data JPA, MySQL, REST APIs

**Frontend:** React 18, Vite, Axios, React Router v6, React Icons

## Project Structure
- `controller/` — REST API endpoints
- `model/` — Database entities
- `repository/` — JPA repositories
- `src/pages/` — React page components
- `src/services/` — Axios API calls

## Setup Instructions

### Backend
1. Clone the repo
2. Create MySQL database: `CREATE DATABASE jobportal;`
3. Update `application.properties` with your MySQL credentials
4. Run `JobPortalApplication.java` in IntelliJ

## Frontend Repository
https://github.com/HashmatjahaMohammad/Job-portal-frontend

### To run frontend locally
1. Clone the frontend repo
2. Run `npm install`
3. Run `npm run dev`
4. Open `http://localhost:5173`

## Developer
Mohammad Hashmat Jaha — B.Tech CSE, RGUKT Ongole
