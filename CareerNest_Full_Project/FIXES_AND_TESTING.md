# Final project changes and test checklist

## Code organization and formatting
- Java sources have been expanded into readable, consistently indented blocks.
- Imports are one per line and sorted.
- `SessionUtil` is in the dedicated `util` package.
- Recruiter company-profile persistence is in `CompanyProfileService` rather than directly in the controller.
- Job-seeker profile persistence is in `ProfileService`.
- Resume upload/download and recruiter ownership checks are in `ResumeService`.
- Controllers focus on HTTP routing, validation, session role checks and response delegation.
- Maven XML, HTML markup, CSS blocks and embedded JavaScript have been reformatted for readability.

## Functional flows included
- Recruiter registration/login and recruiter-owned job CRUD.
- Job seeker registration/login, active job browsing and one application per job.
- Recruiter applicant listing with profile details and status decisions.
- Resume upload and recruiter-only resume download for their own applicants.
- Job seeker profile save/load.
- Recruiter company profile save/load.
- Separate posted-job and applicant metrics.

## Manual test checklist

- [ ] Start MySQL and set `DB_USERNAME` / `DB_PASSWORD`.
- [ ] Run `mvn clean test`.
- [ ] Start `JobPortalApplication`.
- [ ] Register two recruiters and confirm each sees only their own jobs.
- [ ] Register a job seeker and save their profile.
- [ ] Upload a PDF/DOC/DOCX resume no larger than 5 MB.
- [ ] Apply to one recruiter's job and confirm My Applications shows it.
- [ ] Confirm the owning recruiter sees the candidate in Applicants.
- [ ] Confirm another recruiter cannot see that candidate or download the resume.
- [ ] Update application status to Shortlisted, Accepted and Rejected.
- [ ] Confirm the updated status appears in both dashboards.
- [ ] Save recruiter Company Profile, refresh, and confirm fields persist.
- [ ] Apply a second time to the same job and confirm a duplicate-application conflict.

## Environment limitation
The source and browser JavaScript were checked in the editing environment, but Maven and MySQL were not installed. Run the test checklist locally before using this as a production deployment.
