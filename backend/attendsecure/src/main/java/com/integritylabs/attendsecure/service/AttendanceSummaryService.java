package com.integritylabs.attendsecure.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.integritylabs.attendsecure.dto.AttendanceSummaryResponse;
import com.integritylabs.attendsecure.entity.Attendance;
import com.integritylabs.attendsecure.entity.Student;
import com.integritylabs.attendsecure.enums.AttendanceStatus;
import com.integritylabs.attendsecure.repository.AttendanceRepository;
import com.integritylabs.attendsecure.repository.StudentRepository;

@Service
public class AttendanceSummaryService {

    private final AttendanceRepository attendanceRepository;
    private final StudentRepository studentRepository;


    public AttendanceSummaryService(
            AttendanceRepository attendanceRepository,
            StudentRepository studentRepository) {

        this.attendanceRepository = attendanceRepository;
        this.studentRepository = studentRepository;
    }


    public AttendanceSummaryResponse getStudentSummary(Long studentId) {


        Student student = studentRepository.findById(studentId)
                .orElseThrow(() -> 
                new RuntimeException("Student not found"));


        List<Attendance> attendanceList =
                attendanceRepository.findByStudentStudentId(studentId);


        int totalClasses = attendanceList.size();

        int presentClasses = 0;
        int absentClasses = 0;

for (Attendance attendance : attendanceList) {

    if (AttendanceStatus.PRESENT.equals(attendance.getStatus())) {
        presentClasses++;
    }
    else if (AttendanceStatus.ABSENT.equals(attendance.getStatus())) {
        absentClasses++;
    }
}

        double percentage = 0;

        if (totalClasses > 0) {
            percentage =
                    ((double) presentClasses / totalClasses) * 100;
        }


        AttendanceSummaryResponse response =
                new AttendanceSummaryResponse();


        response.setStudentId(studentId);

        response.setTotalClasses(totalClasses);

        response.setPresentClasses(presentClasses);

        response.setAbsentClasses(absentClasses);

        response.setAttendancePercentage(
                Math.round(percentage * 100.0) / 100.0
        );


        response.setTrustScore(
                student.getTrustScore()
        );


        if (student.getTrustScore() >= 80) {
            response.setRiskLevel("LOW");
        }
        else if (student.getTrustScore() >= 50) {
            response.setRiskLevel("MEDIUM");
        }
        else {
            response.setRiskLevel("HIGH");
        }


        return response;
    }
}