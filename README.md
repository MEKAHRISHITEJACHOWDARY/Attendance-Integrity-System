# AttendSecure - Attendance Integrity System

Spring Boot backend, React frontend, PostgreSQL database.

## First-time setup
1. Create a PostgreSQL database named `attendsecure_db`.
2. In `backend/attendsecure/src/main/resources`, copy `application-local.properties.example`
   to `application-local.properties` and fill in your database password and a random `jwt.secret`.
   This file is not stored in Git.
3. In `frontend/attendsecure-frontend`, run `npm install`.

## Run
- Backend: run `AttendsecureApplication` from your IDE (port 8080).
- Frontend: in `frontend/attendsecure-frontend`, run `npm run dev` (http://localhost:5173).

## Use
1. Admin: add faculty, students and subjects, then assign subjects to faculty
   and enrol students in each subject (Subject Enrolment). Only enrolled students can be marked.
2. Faculty: Attendance > choose a subject > Show QR code. Afterwards mark the rest absent.
   Use Correct on a record you marked to fix a mistake; a reason is required.
3. Student: Attendance > scan the code or type it. Codes expire after 30 seconds.

There is no screen for creating the first admin account.

Everyone can change their own password from **Change password** in the menu.

## Known limits
- A student can send the QR code to someone absent, who can use it before it expires.
- One attendance record per student, subject and day.
- Failed scans lower the trust score: expired code 5, invalid code 2, repeat scan 2.
- The server address is fixed to localhost; phone camera use also needs HTTPS.
