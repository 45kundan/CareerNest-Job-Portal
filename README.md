# 🚀 CareerNest – Job Portal

**CareerNest** is a full-stack Job Portal application developed using Java, Spring Boot, Spring Security, MySQL, and modern frontend technologies.

The platform connects job seekers with recruiters by providing job discovery, job posting, and application management features.

## 🛠️ Tech Stack

### Backend
- Java
- Spring Boot
- Spring Security
- Spring Data JPA
- Hibernate
- REST APIs

### Frontend
- HTML5
- CSS3
- JavaScript
- Bootstrap

### Database
- MySQL

### Development Tools
- IntelliJ IDEA
- Maven
- Git & GitHub
- Postman

## ✨ Features

### 👨‍💻 Job Seeker
- User registration and login
- Browse available job opportunities
- View job details
- Apply for jobs
- Track application status
- Manage personal profile

### 🏢 Recruiter
- Recruiter registration and login
- Create and manage job postings
- View posted jobs
- View job applicants
- Manage applications
- Update application status

### 🔐 Security
- Role-based authentication and authorization
- Password encryption
- Separate access for Job Seekers and Recruiters

## 📂 Project Structure

```text
CareerNest/
│
├── src/
│   └── main/
│       ├── java/
│       │   └── com/example/job_portal/
│       │       ├── config/
│       │       ├── controller/
│       │       ├── dto/
│       │       ├── entity/
│       │       ├── repository/
│       │       └── service/
│       │
│       └── resources/
│           ├── static/
│           ├── templates/
│           └── application.properties
│
├── pom.xml
├── .gitignore
└── README.md
```

## ⚙️ Installation & Setup

### 1. Clone Repository

```bash
git clone https://github.com/45kundan/CareerNest-Job-Portal.git
```

### 2. Open Project

Open the cloned project in IntelliJ IDEA.

### 3. Configure MySQL

Create a database:

```sql
CREATE DATABASE job_portal_db;
```

Configure your local MySQL username and password in the application configuration.

### 4. Run Application

Run the Spring Boot main application class from IntelliJ IDEA.

Make sure Java, Maven, and MySQL are installed and configured.

## 🔒 Security Notice

- Never commit actual database credentials.
- Configure your own database credentials locally.
- Do not upload personal database backups or sensitive user information.

## 🎯 Project Objective

The objective of CareerNest is to simplify the recruitment process by providing a centralized platform for job seekers and recruiters.

## 👨‍💻 Developer

**Kundan Kumar**

MCA Student | Aspiring Java Backend Developer

GitHub: [45kundan](https://github.com/45kundan)

---

⭐ If you find this project interesting, don't forget to give it a star!
