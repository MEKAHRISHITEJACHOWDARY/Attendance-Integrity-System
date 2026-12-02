package com.integritylabs.attendsecure.repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.integritylabs.attendsecure.entity.Attendance;
import com.integritylabs.attendsecure.enums.AttendanceStatus;

public interface AttendanceRepository
                extends JpaRepository<Attendance, Long> {

        long countByStudentStudentId(Long studentId);
        long countByStudentStudentIdAndStatus(Long studentId, AttendanceStatus status);

        boolean existsByStudentStudentIdAndSubjectSubjectIdAndAttendanceDate(
                        Long studentId,
                        Long subjectId,
                        LocalDate attendanceDate);
        
        List<Attendance> findByStudentStudentId(Long studentId);
        List<Attendance> findByFacultyFacultyId(Long facultyId);
        List<Attendance> findBySubjectSubjectId(Long subjectId);
 long countByFacultyFacultyId(Long facultyId);
 long countByFacultyFacultyIdAndAttendanceDate(
        Long facultyId,
        LocalDate attendanceDate
);

@Query("""
SELECT COUNT(DISTINCT a.subject.subjectId)
FROM Attendance a
WHERE a.faculty.facultyId = :facultyId
""")
long countDistinctSubjectsByFaculty(Long facultyId);

@Query("""
SELECT COUNT(a)
FROM Attendance a
WHERE a.subject.subjectId = :subjectId
AND a.status = com.integritylabs.attendsecure.enums.AttendanceStatus.PRESENT
""")
long countPresentBySubject(Long subjectId);


@Query("""
SELECT COUNT(a)
FROM Attendance a
WHERE a.subject.subjectId = :subjectId
AND a.status = com.integritylabs.attendsecure.enums.AttendanceStatus.ABSENT
""")
long countAbsentBySubject(Long subjectId);
long countByAttendanceDate(LocalDate attendanceDate);
@Query("""
SELECT a
FROM Attendance a
JOIN FETCH a.student
JOIN FETCH a.subject
JOIN FETCH a.faculty
WHERE a.faculty.facultyId = :facultyId
""")
List<Attendance> findByFacultyWithDetails(
        @Param("facultyId") Long facultyId
);

}