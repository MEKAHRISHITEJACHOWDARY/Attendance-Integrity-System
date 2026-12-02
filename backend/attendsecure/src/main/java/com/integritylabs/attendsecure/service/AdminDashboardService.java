package com.integritylabs.attendsecure.service;

import java.time.LocalDate;

import org.springframework.stereotype.Service;

import com.integritylabs.attendsecure.dto.AdminDashboardResponse;
import com.integritylabs.attendsecure.repository.AttendanceRepository;
import com.integritylabs.attendsecure.repository.AttendanceVerificationRepository;
import com.integritylabs.attendsecure.repository.FacultyRepository;
import com.integritylabs.attendsecure.repository.QrSessionRepository;
import com.integritylabs.attendsecure.repository.StudentRepository;
import com.integritylabs.attendsecure.repository.SubjectRepository;


@Service
public class AdminDashboardService {


    private final StudentRepository studentRepository;
    private final FacultyRepository facultyRepository;
    private final SubjectRepository subjectRepository;
    private final AttendanceRepository attendanceRepository;
    private final QrSessionRepository qrSessionRepository;
    private final AttendanceVerificationRepository attendanceVerificationRepository;


    public AdminDashboardService(
            StudentRepository studentRepository,
            FacultyRepository facultyRepository,
            SubjectRepository subjectRepository,
            AttendanceRepository attendanceRepository,
            QrSessionRepository qrSessionRepository,
            AttendanceVerificationRepository attendanceVerificationRepository) {

        this.studentRepository = studentRepository;
        this.facultyRepository = facultyRepository;
        this.subjectRepository = subjectRepository;
        this.attendanceRepository = attendanceRepository;
        this.qrSessionRepository = qrSessionRepository;
        this.attendanceVerificationRepository = attendanceVerificationRepository;
    }


    public AdminDashboardResponse getDashboard() {


        AdminDashboardResponse response =
                new AdminDashboardResponse();


        response.setTotalStudents(
                studentRepository.count()
        );


        response.setTotalFaculty(
                facultyRepository.count()
        );


        response.setTotalSubjects(
                subjectRepository.count()
        );


        response.setTotalAttendanceRecords(
                attendanceRepository.count()
        );


        response.setTodayAttendance(
                attendanceRepository
                .countByAttendanceDate(LocalDate.now())
        );


        response.setAverageTrustScore(
                Math.round(
                studentRepository.getAverageTrustScore() * 100.0
                ) / 100.0
        );


        response.setActiveQrSessions(
                qrSessionRepository.countByActiveTrue()
        );


        response.setAttendanceVerificationRecords(
                attendanceVerificationRepository.count()
        );


        return response;
    }

}