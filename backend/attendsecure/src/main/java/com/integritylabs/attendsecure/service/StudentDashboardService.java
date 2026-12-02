package com.integritylabs.attendsecure.service;

import org.springframework.stereotype.Service;

import com.integritylabs.attendsecure.dto.dashboard.StudentDashboardResponse;
import com.integritylabs.attendsecure.entity.Attendance;
import com.integritylabs.attendsecure.enums.AttendanceStatus;
import com.integritylabs.attendsecure.entity.Student;
import com.integritylabs.attendsecure.exception.StudentNotFoundException;
import com.integritylabs.attendsecure.repository.AttendanceRepository;
import com.integritylabs.attendsecure.repository.StudentRepository;

import java.util.List;

@Service
public class StudentDashboardService {

    private final StudentRepository studentRepository;
    private final AttendanceRepository attendanceRepository;

    public StudentDashboardService(
            StudentRepository studentRepository,
            AttendanceRepository attendanceRepository
    ) {
        this.studentRepository = studentRepository;
        this.attendanceRepository = attendanceRepository;
    }

    public StudentDashboardResponse getStudentDashboard(Long studentId) {

        Student student = studentRepository
                .findById(studentId)
                .orElseThrow(() ->
                        new StudentNotFoundException(
                                "Student not found with ID : " + studentId
                        ));

        List<Attendance> attendanceList =
                attendanceRepository.findByStudentStudentId(studentId);

        long totalClasses = attendanceList.size();

        long presentClasses = attendanceList.stream()
                .filter(attendance ->
                        attendance.getStatus() == AttendanceStatus.PRESENT)
                .count();

        long absentClasses = attendanceList.stream()
                .filter(attendance ->
                        attendance.getStatus() == AttendanceStatus.ABSENT)
                .count();

        double attendancePercentage = 0.0;

        if (totalClasses > 0) {
            attendancePercentage =
                    (presentClasses * 100.0) / totalClasses;
        }

        StudentDashboardResponse response =
                new StudentDashboardResponse();

        response.setStudentId(student.getStudentId());
        response.setStudentName(student.getFullName());
        response.setDepartment(student.getDepartment());
        response.setYear(student.getYear());
        response.setSection(student.getSection());

        response.setTotalClasses(totalClasses);
        response.setPresentClasses(presentClasses);
        response.setAbsentClasses(absentClasses);

        response.setAttendancePercentage(attendancePercentage);
        response.setTrustScore(student.getTrustScore());

        return response;
    }
}