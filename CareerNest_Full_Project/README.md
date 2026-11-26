# CareerNest — Full-Stack Job Portal

CareerNest is a Java 21, Spring Boot 3.4.5 and MySQL job portal. The project keeps the frontend pages in Spring Boot static resources and separates backend code into controllers, DTOs, entities, repositories, services and utilities.

## Implemented features

### Authentication and roles
- Recruiter and Job Seeker registration and login.
- BCrypt password hashing and HTTP session-based authentication.
- Role checks are performed on the server for recruiter and job-seeker endpoints.

### Recruiter workspace
- Create, view, edit and delete the signed-in recruiter's own job posts.
- Recruiters can only view or modify jobs linked to their own account.
- View applicants for owned jobs, including candidate name, email, phone, profile details, applied job, applied date and application status.
- Shortlist, accept or reject an application.
- View/download an applicant resume only when the application belongs to one of the recruiter's jobs.
- Save and reload recruiter name, company name, website, location and company description through the Company Profile section.

### Job Seeker workspace
- Browse active jobs posted by recruiters.
- Apply once per job and see application history/status in My Applications.
- Save jobs in browser local storage.
- Save name, phone, location, skills, education and experience in My Profile.
- Upload and download a PDF, DOC or DOCX resume (maximum 5 MB).

### Application integrity
- A database unique constraint prevents duplicate applications for the same job and applicant.
- The service handles duplicate requests, including concurrent submissions, with a conflict response.
- Recruiter applicant lists are filtered by the recruiter ID stored in the authenticated session.
- Posted-job count and applicant count are separate metrics. Applying to a job increases its applicant count, not the recruiter's number of posted jobs.

## Project structure

```text
CareerNest_Full_Project/
├── pom.xml
├── README.md
├── src/
│   └── main/
│       ├── java/com/example/job_portal/
│       │   ├── JobPortalApplication.java
│       │   ├── config/          # Spring configuration
│       │   ├── controller/      # HTTP endpoints
│       │   ├── dto/             # Request and response records
│       │   ├── entity/          # JPA entities and enums
│       │   ├── repository/      # Spring Data JPA repositories
│       │   ├── service/         # Business logic and file storage
│       │   └── util/            # Session helpers
│       └── resources/
│           ├── application.properties
│           └── static/          # HTML, CSS and browser JavaScript
└── uploads/resumes/             # Created at runtime; not committed
```

## Requirements
- JDK 21
- Maven 3.9+
- MySQL 8+
- IntelliJ IDEA or another Java IDE

## Run locally

1. Start MySQL.
2. Create the database if it does not already exist:
   ```sql
   CREATE DATABASE job_portal_db;
   ```
3. Set database credentials in environment variables. For PowerShell:
   ```powershell
   $env:DB_USERNAME = "root"
   $env:DB_PASSWORD = "your-local-mysql-password"
   ```
4. Open the project root (the folder containing `pom.xml`) in IntelliJ as a Maven project.
5. Wait for Maven dependencies to download and run `JobPortalApplication` with JDK 21.
6. Open `http://localhost:8080/`.

The default JDBC URL is configured in `application.properties`. Hibernate uses `ddl-auto=update` for local development. Back up an existing database before running schema updates. Legacy jobs that do not have a valid `recruiter_id` need to be migrated deliberately; do not assign them to an arbitrary recruiter.

## Suggested end-to-end test

1. Register Recruiter A and post a job.
2. Register Recruiter B and post a different job. Confirm each recruiter sees only their own posts.
3. Register a Job Seeker, complete the profile and upload a resume.
4. Apply to Recruiter A's job. Confirm the application appears in My Applications.
5. Log in as Recruiter A and open Applicants. Confirm candidate details and resume access are visible.
6. Shortlist, accept or reject the application and confirm the status updates.
7. Log in as Recruiter B and confirm Recruiter A's applicant is not visible and its resume endpoint is denied/not found.
8. Save the Company Profile, refresh the page and log in again to confirm the details persist.
9. Try applying twice to the same job and confirm the second request is rejected as already applied.

## API endpoints

| Method | Endpoint | Access |
|---|---|---|
| POST | `/api/auth/register` | Public |
| POST | `/api/auth/login` | Public |
| GET | `/api/auth/me` | Logged in |
| POST | `/api/auth/logout` | Logged in |
| GET | `/api/jobs` | Public active jobs |
| GET | `/api/jobs/my-jobs` | Recruiter |
| POST | `/api/jobs` | Recruiter |
| PUT | `/api/jobs/{id}` | Owning recruiter |
| DELETE | `/api/jobs/{id}` | Owning recruiter; blocked if applications exist |
| POST | `/api/applications/{jobId}` | Job Seeker |
| GET | `/api/applications/my` | Job Seeker |
| GET | `/api/applications/recruiter` | Recruiter; own jobs only |
| PATCH | `/api/applications/{id}/status` | Owning recruiter |
| GET | `/api/applications/{id}/resume` | Owning recruiter |
| GET / PUT | `/api/profile` | Job Seeker |
| POST | `/api/profile/resume` | Job Seeker |
| GET | `/api/profile/resume` | Job Seeker |
| GET / PUT | `/api/company-profile` | Recruiter |

## Notes and verification status

- Resume files are stored on the local filesystem under `uploads/resumes`. Use persistent storage and HTTPS in a production deployment.
- Saved jobs are stored in browser local storage on the current browser/device; they are not synchronized across devices.
- This project has been source-reviewed and reformatted. Java compilation and live MySQL integration tests must still be run on a machine with Maven and MySQL available. The editing environment did not have Maven or a MySQL server, so do not treat this ZIP as runtime-certified until the end-to-end test above passes locally.
- Database credentials are read from `DB_USERNAME` and `DB_PASSWORD`; do not commit real credentials to source control.
