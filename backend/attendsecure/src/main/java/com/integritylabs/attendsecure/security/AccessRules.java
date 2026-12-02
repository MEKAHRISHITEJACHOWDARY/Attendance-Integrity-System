package com.integritylabs.attendsecure.security;

import com.integritylabs.attendsecure.repository.AttendanceRepository;
import com.integritylabs.attendsecure.repository.FacultyRepository;
import com.integritylabs.attendsecure.repository.FacultySubjectRepository;
import com.integritylabs.attendsecure.repository.StudentRepository;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Component;

/** Ownership checks used by @PreAuthorize: does the logged-in user own this record? */
@Component("access")
public class AccessRules {

    private final StudentRepository students;
    private final FacultyRepository faculty;
    private final FacultySubjectRepository assignments;
    private final AttendanceRepository attendance;

    public AccessRules(StudentRepository students, FacultyRepository faculty,
            FacultySubjectRepository assignments, AttendanceRepository attendance) {
        this.students = students;
        this.faculty = faculty;
        this.assignments = assignments;
        this.attendance = attendance;
    }

    public boolean isStudent(Authentication auth, Long studentId) {
        return hasRole(auth, "STUDENT") && students.findByEmail(auth.getName())
                .map(s -> s.getStudentId().equals(studentId)).orElse(false);
    }

    public boolean isFaculty(Authentication auth, Long facultyId) {
        return hasRole(auth, "FACULTY") && faculty.findByEmail(auth.getName())
                .map(f -> f.getFacultyId().equals(facultyId)).orElse(false);
    }

    public boolean teaches(Authentication auth, Long subjectId) {
        return hasRole(auth, "FACULTY") && faculty.findByEmail(auth.getName())
                .map(f -> assignments.existsByFacultyFacultyIdAndSubjectSubjectIdAndActiveTrue(
                        f.getFacultyId(), subjectId))
                .orElse(false);
    }

    public boolean ownsAttendance(Authentication auth, Long attendanceId) {
        return attendance.findById(attendanceId)
                .map(a -> isFaculty(auth, a.getFaculty().getFacultyId())).orElse(false);
    }

    private boolean hasRole(Authentication auth, String role) {
        return auth.getAuthorities().stream()
                .anyMatch(a -> a.getAuthority().equals("ROLE_" + role));
    }
}
