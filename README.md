# AttendSecure - Attendance Integrity System

A role-based attendance system with QR check-in. Administrators manage the college data,
faculty run attendance sessions, and students mark themselves present with a short-lived code.

## Features

**Administrator**
- Manage students, faculty and subjects
- Assign subjects to faculty and enrol students in subjects
- Dashboard, attendance records and analytics

**Faculty**
- Show a QR code that renews every 30 seconds, with a live list of who has been marked
- Mark the remaining students absent
- Correct a wrong entry, with a reason
- See each student's attendance and trust score

**Student**
- Mark attendance by scanning the code or typing it
- Attendance chart, per-subject percentage and a warning below 75%
- Profile and attendance history

**Rules enforced by the backend**
- Login with JWT and role-based permissions; passwords are stored as BCrypt hashes
- Faculty can take attendance only for subjects assigned to them
- Only enrolled students can be marked, once per subject per day
- Failed scans lower the trust score: expired code 5, invalid code 2, repeat scan 2

## Tech stack

| Part | Technology |
|---|---|
| Backend | Java 21, Spring Boot 3.5, Spring Security, Spring Data JPA, Maven |
| Frontend | React 19, Vite 8, Material UI, React Router, Axios |
| Database | PostgreSQL |
| QR codes | ZXing (generate), jsQR (scan) |

## Project structure

```
backend/attendsecure             Spring Boot REST API
frontend/attendsecure-frontend   React web app
```

## Setup

You need Java 21, Node.js (20.19+ or 22.12+) and PostgreSQL.

1. Create a PostgreSQL database named `attendsecure_db` (user `postgres`, port 5432).
2. In `backend/attendsecure/src/main/resources`, copy `application-local.properties.example`
   to `application-local.properties`, then fill in your database password and a random
   `jwt.secret` of at least 32 characters. Git ignores this file.
3. In `frontend/attendsecure-frontend`, run `npm install`.

There is no screen for creating the first admin account. Add it to the `admins` table
with a BCrypt-hashed password and the role `ADMIN`, after the backend has run once.

## Run

1. Backend: open `backend/attendsecure` in your IDE and run `AttendsecureApplication` (port 8080).
2. Frontend: in `frontend/attendsecure-frontend`, run `npm run dev`.
3. Open http://localhost:5173.

## How to use

1. **Admin:** add faculty, students and subjects. Assign each subject to a faculty member
   and enrol its students under **Subject Enrolment**.
2. **Faculty:** open **Attendance**, choose a subject and click **Show QR code**.
3. **Student:** open **Attendance**, then scan the code or type it.
4. **Faculty:** stop the session, mark the others absent and correct any mistakes.

Everyone can change their own password from **Change password** in the menu.
