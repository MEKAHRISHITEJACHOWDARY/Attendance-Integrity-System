import { BrowserRouter, Navigate, Route, Routes } from "react-router-dom";

import Login from "./pages/Login";
import ProtectedRoute from "./components/ProtectedRoute";
import StudentManagement from "./pages/admin/StudentManagement";
import FacultyManagement from "./pages/admin/FacultyManagement";
import SubjectManagement from "./pages/admin/SubjectManagement";
import FacultySubjectManagement from "./pages/admin/FacultySubjectManagement";
import { AdminAnalytics, AdminAttendance, AdminHome } from "./pages/admin/Reports";
import Enrolments from "./pages/admin/Enrolments";
import { FacultyAttendance, FacultyHome, FacultyStudents, FacultySubjects } from "./pages/faculty/FacultyPages";
import { StudentAttendance, StudentHome, StudentProfile } from "./pages/student/StudentPages";

const routes = [
  ["/admin", "ADMIN", AdminHome],
  ["/admin/students", "ADMIN", StudentManagement],
  ["/admin/faculty", "ADMIN", FacultyManagement],
  ["/admin/subjects", "ADMIN", SubjectManagement],
  ["/admin/faculty-subjects", "ADMIN", FacultySubjectManagement],
  ["/admin/enrolments", "ADMIN", Enrolments],
  ["/admin/attendance", "ADMIN", AdminAttendance],
  ["/admin/analytics", "ADMIN", AdminAnalytics],
  ["/faculty", "FACULTY", FacultyHome],
  ["/faculty/attendance", "FACULTY", FacultyAttendance],
  ["/faculty/subjects", "FACULTY", FacultySubjects],
  ["/faculty/students", "FACULTY", FacultyStudents],
  ["/student", "STUDENT", StudentHome],
  ["/student/attendance", "STUDENT", StudentAttendance],
  ["/student/profile", "STUDENT", StudentProfile],
];

function App() {
  return (
    <BrowserRouter>
      <Routes>
        <Route path="/" element={<Login />} />
        {routes.map(([path, role, Screen]) => (
          <Route
            key={path}
            path={path}
            element={
              <ProtectedRoute allowedRole={role}>
                <Screen />
              </ProtectedRoute>
            }
          />
        ))}
        <Route path="*" element={<Navigate to="/" replace />} />
      </Routes>
    </BrowserRouter>
  );
}

export default App;
