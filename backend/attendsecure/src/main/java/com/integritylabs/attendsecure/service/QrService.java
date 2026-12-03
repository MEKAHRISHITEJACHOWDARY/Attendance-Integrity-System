package com.integritylabs.attendsecure.service;

import java.util.function.DoubleUnaryOperator;
import com.integritylabs.attendsecure.repository.FacultySubjectRepository;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;

import org.springframework.stereotype.Service;

import com.integritylabs.attendsecure.dto.AttendanceRequest;
import com.integritylabs.attendsecure.dto.AttendanceResponse;
import com.integritylabs.attendsecure.dto.QrGenerateRequest;
import com.integritylabs.attendsecure.dto.QrResponse;
import com.integritylabs.attendsecure.dto.QrValidateRequest;
import com.integritylabs.attendsecure.entity.Attendance;
import com.integritylabs.attendsecure.entity.AttendanceVerification;
import com.integritylabs.attendsecure.entity.Faculty;
import com.integritylabs.attendsecure.entity.QrSession;
import com.integritylabs.attendsecure.entity.Student;
import com.integritylabs.attendsecure.entity.Subject;
import com.integritylabs.attendsecure.enums.AttendanceStatus;
import com.integritylabs.attendsecure.enums.QrValidationStatus;
import com.integritylabs.attendsecure.exception.QrValidationException;
import com.integritylabs.attendsecure.exception.ResourceNotFoundException;
import com.integritylabs.attendsecure.repository.AttendanceRepository;
import com.integritylabs.attendsecure.repository.AttendanceVerificationRepository;
import com.integritylabs.attendsecure.repository.FacultyRepository;
import com.integritylabs.attendsecure.repository.QrSessionRepository;
import com.integritylabs.attendsecure.repository.StudentRepository;
import com.integritylabs.attendsecure.repository.SubjectRepository;

import com.integritylabs.attendsecure.util.QRCodeGenerator;
import com.google.zxing.WriterException;
import java.io.IOException;

@Service
public class QrService {

        private final QrSessionRepository qrSessionRepository;

        private final FacultyRepository facultyRepository;

        private final SubjectRepository subjectRepository;

        private final AttendanceService attendanceService;

        private final AttendanceRepository attendanceRepository;
        private final TrustScoreService trustScoreService;
        private final AttendanceRiskService attendanceRiskService;
        private final AttendanceVerificationRepository attendanceVerificationRepository;
        private final StudentRepository studentRepository;
        private final FacultySubjectRepository facultySubjectRepository;

        public QrService(
                        QrSessionRepository qrSessionRepository,
                        FacultyRepository facultyRepository,
                        SubjectRepository subjectRepository,
                        AttendanceService attendanceService,
                        AttendanceRepository attendanceRepository, TrustScoreService trustScoreService,
                        AttendanceRiskService attendanceRiskService,
                        AttendanceVerificationRepository attendanceVerificationRepository,
                        StudentRepository studentRepository,
                        FacultySubjectRepository facultySubjectRepository) {
                this.facultySubjectRepository = facultySubjectRepository;

                this.qrSessionRepository = qrSessionRepository;
                this.facultyRepository = facultyRepository;
                this.subjectRepository = subjectRepository;
                this.attendanceService = attendanceService;
                this.attendanceRepository = attendanceRepository;
                this.trustScoreService = trustScoreService;
                this.attendanceRiskService = attendanceRiskService;
                this.attendanceVerificationRepository = attendanceVerificationRepository;
                this.studentRepository = studentRepository;
        }

        public QrResponse generateQr(QrGenerateRequest request) {

                Faculty faculty = facultyRepository.findById(request.getFacultyId())
                                .orElseThrow(() -> new ResourceNotFoundException("Faculty not found"));

                Subject subject = subjectRepository.findById(request.getSubjectId())
                                .orElseThrow(() -> new ResourceNotFoundException("Subject not found"));

                if (!facultySubjectRepository.existsByFacultyFacultyIdAndSubjectSubjectIdAndActiveTrue(
                                faculty.getFacultyId(), subject.getSubjectId())) {
                        throw new ResponseStatusException(HttpStatus.FORBIDDEN,
                                        "Faculty member is not assigned to this subject");
                }
                QrSession qrSession = new QrSession();

                qrSession.setFaculty(faculty);
                qrSession.setSubject(subject);

                String qrCode = "ATTEND-" + UUID.randomUUID()
                                .toString()
                                .substring(0, 8)
                                .toUpperCase();

                qrSession.setQrCode(qrCode);

                LocalDateTime now = LocalDateTime.now();

                qrSession.setGeneratedAt(now);

                qrSession.setExpiresAt(
                                now.plusSeconds(30));

                qrSession.setActive(true);

                QrSession savedSession = qrSessionRepository.save(qrSession);

                return convertToResponse(savedSession);
        }

        private QrResponse convertToResponse(QrSession qrSession) {

                QrResponse response = new QrResponse();

                response.setQrSessionId(
                                qrSession.getQrSessionId());

                response.setQrCode(
                                qrSession.getQrCode());

                try {

    response.setQrImage(
        QRCodeGenerator.generateQRCodeImage(
            qrSession.getQrCode()
        )
    );

}
catch (WriterException | IOException e) {

    throw new RuntimeException(
        "QR image generation failed"
    );

}

                response.setFacultyId(
                                qrSession.getFaculty().getFacultyId());

                response.setSubjectId(
                                qrSession.getSubject().getSubjectId());

                response.setGeneratedAt(
                                qrSession.getGeneratedAt());

                response.setExpiresAt(
                                qrSession.getExpiresAt());

                response.setActive(
                                qrSession.isActive());

                return response;
        }

        /** Lowers the student's trust score for a failed scan and returns the error to throw. */
        private QrValidationException penalized(Long studentId, DoubleUnaryOperator penalty,
                        QrValidationStatus status, String message) {
                Student student = studentRepository.findById(studentId)
                                .orElseThrow(() -> new ResourceNotFoundException("Student not found"));
                double before = student.getTrustScore();
                double after = penalty.applyAsDouble(before);
                student.setTrustScore(after);
                studentRepository.save(student);
                String note = before > after
                                ? String.format(" (trust score reduced by %.1f)", before - after)
                                : "";
                return new QrValidationException(status, message + note);
        }

        public AttendanceResponse validateQr(QrValidateRequest request) {

                QrSession qrSession = qrSessionRepository
                                .findByQrCode(request.getQrCode())
                                .orElseThrow(() -> penalized(request.getStudentId(),
                                                trustScoreService::penalizeInvalidQr,
                                                QrValidationStatus.INVALID_QR,
                                                "Invalid QR Code"));

                if (!qrSession.isActive()) {

                        throw new QrValidationException(
                                        QrValidationStatus.INACTIVE_QR,
                                        "QR is inactive");

                }

                if (qrSession.getExpiresAt()
                                .isBefore(LocalDateTime.now())) {

                        throw penalized(request.getStudentId(),
                                        trustScoreService::penalizeExpiredQr,
                                        QrValidationStatus.EXPIRED_QR,
                                        "QR code has expired");

                }

                LocalDate today = LocalDate.now();

                boolean alreadyMarked = attendanceRepository
                                .existsByStudentStudentIdAndSubjectSubjectIdAndAttendanceDate(
                                                request.getStudentId(),
                                                qrSession.getSubject().getSubjectId(),
                                                today);

                if (alreadyMarked) {

                        throw penalized(request.getStudentId(),
                                        trustScoreService::penalizeDuplicateQr,
                                        QrValidationStatus.DUPLICATE_ATTENDANCE,
                                        "Attendance already marked for today");

                }

                AttendanceRequest attendanceRequest = new AttendanceRequest();

                attendanceRequest.setStudentId(
                                request.getStudentId());

                attendanceRequest.setFacultyId(
                                qrSession.getFaculty().getFacultyId());

                attendanceRequest.setSubjectId(
                                qrSession.getSubject().getSubjectId());

                attendanceRequest.setAttendanceDate(
                                today);

                attendanceRequest.setStatus(
                                AttendanceStatus.PRESENT);

                attendanceRequest.setRemarks(
                                "Marked through QR");

                double riskScore = attendanceRiskService.calculateRisk(
                                true, // QR valid
                                false, // duplicate attendance
                                true // within expiry time
                );

                String riskStatus = attendanceRiskService.getRiskStatus(riskScore);

                System.out.println(
                                "Attendance Risk Score: "
                                                + riskScore
                                                + " Status: "
                                                + riskStatus);

                AttendanceResponse attendanceResponse = attendanceService.createAttendance(attendanceRequest);
                Student student = studentRepository.findById(request.getStudentId())
                                .orElseThrow(() -> new ResourceNotFoundException("Student not found"));

                Attendance attendance = attendanceRepository.findById(attendanceResponse.getAttendanceId())
                                .orElseThrow(() -> new ResourceNotFoundException("Attendance not found"));

                AttendanceVerification verification = new AttendanceVerification();

                verification.setAttendance(attendance);

                verification.setStudent(student);

                verification.setVerificationMethod("QR");

                verification.setRiskScore(riskScore);

                verification.setVerificationStatus(riskStatus);

                verification.setVerificationTime(LocalDateTime.now());

                attendanceVerificationRepository.save(verification);

                return attendanceResponse;

        }

}