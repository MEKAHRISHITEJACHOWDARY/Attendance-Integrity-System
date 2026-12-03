package com.integritylabs.attendsecure.service;

import com.integritylabs.attendsecure.repository.EnrollmentRepository;
import com.integritylabs.attendsecure.dto.AttendanceCorrectionRequest;
import org.springframework.transaction.annotation.Transactional;
import com.integritylabs.attendsecure.repository.FacultySubjectRepository;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.integritylabs.attendsecure.dto.AttendancePercentageResponse;
import com.integritylabs.attendsecure.dto.AttendanceRequest;
import com.integritylabs.attendsecure.dto.AttendanceResponse;
import com.integritylabs.attendsecure.entity.Attendance;
import com.integritylabs.attendsecure.entity.Faculty;
import com.integritylabs.attendsecure.entity.Student;
import com.integritylabs.attendsecure.entity.Subject;
import com.integritylabs.attendsecure.enums.AttendanceStatus;
import com.integritylabs.attendsecure.exception.ResourceNotFoundException;
import com.integritylabs.attendsecure.repository.AttendanceRepository;
import com.integritylabs.attendsecure.repository.FacultyRepository;
import com.integritylabs.attendsecure.repository.StudentRepository;
import com.integritylabs.attendsecure.repository.SubjectRepository;

@Service
public class AttendanceService {

        private final AttendanceRepository attendanceRepository;

        private final StudentRepository studentRepository;

        private final SubjectRepository subjectRepository;

        private final FacultyRepository facultyRepository;
        private final TrustScoreService trustScoreService;
        private final FacultySubjectRepository facultySubjectRepository;
        private final EnrollmentRepository enrollmentRepository;

        public AttendanceService(
                        AttendanceRepository attendanceRepository,
                        StudentRepository studentRepository,
                        SubjectRepository subjectRepository,
                        FacultyRepository facultyRepository, TrustScoreService trustScoreService,
                        FacultySubjectRepository facultySubjectRepository,
                        EnrollmentRepository enrollmentRepository) {
                this.enrollmentRepository = enrollmentRepository;
                this.facultySubjectRepository = facultySubjectRepository;

                this.attendanceRepository = attendanceRepository;
                this.studentRepository = studentRepository;
                this.subjectRepository = subjectRepository;
                this.facultyRepository = facultyRepository;
                this.trustScoreService = trustScoreService;

        }

        public AttendanceResponse createAttendance(AttendanceRequest request) {

                Student student = studentRepository.findById(request.getStudentId())
                                .orElseThrow(() -> new ResourceNotFoundException("Student not found"));

                Subject subject = subjectRepository.findById(request.getSubjectId())
                                .orElseThrow(() -> new ResourceNotFoundException("Subject not found"));

                Faculty faculty = facultyRepository.findById(request.getFacultyId())
                                .orElseThrow(() -> new ResourceNotFoundException("Faculty not found"));
                requireAssignment(faculty, subject);
                requireEnrolment(student, subject);
                if (attendanceRepository.existsByStudentStudentIdAndSubjectSubjectIdAndAttendanceDate(
                                student.getStudentId(), subject.getSubjectId(), request.getAttendanceDate())) {
                        throw new ResponseStatusException(HttpStatus.CONFLICT,
                                        "Attendance is already recorded for this student, subject and date");
                }

                Attendance attendance = new Attendance();

                attendance.setStudent(student);
                attendance.setSubject(subject);
                attendance.setFaculty(faculty);

                attendance.setAttendanceDate(request.getAttendanceDate());
                attendance.setStatus(request.getStatus());
                attendance.setRemarks(request.getRemarks());

                attendance.setMarkedAt(LocalDateTime.now());

                Attendance savedAttendance = attendanceRepository.save(attendance);

                // Update Trust Score
                double updatedScore;

                if (request.getStatus() == AttendanceStatus.ABSENT) {
                        updatedScore = trustScoreService.penalizeAbsent(student.getTrustScore());
                } else if ("Marked through QR".equals(request.getRemarks())) {
                        updatedScore = trustScoreService.rewardValidQrAttendance(
                                        student.getTrustScore());
                } else {
                        updatedScore = trustScoreService.rewardManualAttendance(
                                        student.getTrustScore());
                }

                student.setTrustScore(updatedScore);

                studentRepository.save(student);

                return convertToResponse(savedAttendance);
        }

        public List<AttendanceResponse> getAllAttendance() {

                return attendanceRepository.findAll()
                                .stream()
                                .map(this::convertToResponse)
                                .collect(Collectors.toList());
        }

        public AttendanceResponse getAttendanceById(Long id) {

                Attendance attendance = attendanceRepository.findById(id)
                                .orElseThrow(() -> new ResourceNotFoundException("Attendance not found"));

                return convertToResponse(attendance);
        }

        public AttendanceResponse updateAttendance(
                        Long id,
                        AttendanceRequest request) {

                Attendance attendance = attendanceRepository.findById(id)
                                .orElseThrow(() -> new ResourceNotFoundException("Attendance not found"));

                Student student = studentRepository.findById(request.getStudentId())
                                .orElseThrow(() -> new ResourceNotFoundException("Student not found"));

                Subject subject = subjectRepository.findById(request.getSubjectId())
                                .orElseThrow(() -> new ResourceNotFoundException("Subject not found"));

                Faculty faculty = facultyRepository.findById(request.getFacultyId())
                                .orElseThrow(() -> new ResourceNotFoundException("Faculty not found"));
                requireAssignment(faculty, subject);
                requireEnrolment(student, subject);

                attendance.setStudent(student);
                attendance.setSubject(subject);
                attendance.setFaculty(faculty);

                attendance.setAttendanceDate(request.getAttendanceDate());
                attendance.setStatus(request.getStatus());
                attendance.setRemarks(request.getRemarks());

                attendance.setMarkedAt(LocalDateTime.now());

                Attendance updatedAttendance = attendanceRepository.save(attendance);

                return convertToResponse(updatedAttendance);
        }
        /** Changes only the status of an existing record, with a reason, and adjusts the trust score. */
        @Transactional
        public AttendanceResponse correctAttendance(Long id, AttendanceCorrectionRequest request) {
                Attendance attendance = attendanceRepository.findById(id)
                                .orElseThrow(() -> new ResourceNotFoundException("Attendance not found"));
                requireAssignment(attendance.getFaculty(), attendance.getSubject());
                String reason = request.getReason() == null ? "" : request.getReason().trim();
                if (request.getStatus() == null || reason.isEmpty() || reason.length() > 150) {
                        throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                                        "A status and a reason of up to 150 characters are required");
                }
                AttendanceStatus previous = attendance.getStatus();
                if (previous == request.getStatus()) {
                        throw new ResponseStatusException(HttpStatus.CONFLICT,
                                        "The record already has that status");
                }
                Student student = attendance.getStudent();
                boolean wasQr = "Marked through QR".equals(attendance.getRemarks());
                student.setTrustScore(trustScoreService.correct(
                                student.getTrustScore(), previous, request.getStatus(), wasQr));
                studentRepository.save(student);
                attendance.setStatus(request.getStatus());
                attendance.setRemarks("Corrected from " + previous + ": " + reason);
                return convertToResponse(attendanceRepository.save(attendance));
        }


        public void deleteAttendance(Long id) {

                Attendance attendance = attendanceRepository.findById(id)
                                .orElseThrow(() -> new ResourceNotFoundException("Attendance not found"));

                attendanceRepository.delete(attendance);
        }


        public Page<AttendanceResponse> getAttendance(
        int page,
        int size) {

    Pageable pageable =
            PageRequest.of(page, size);

    Page<Attendance> attendance =
            attendanceRepository.findAll(pageable);

    return attendance.map(this::convertToResponse);
}
        private void requireEnrolment(Student student, Subject subject) {
                if (!enrollmentRepository.existsByStudentStudentIdAndSubjectSubjectId(
                                student.getStudentId(), subject.getSubjectId())) {
                        throw new ResponseStatusException(HttpStatus.FORBIDDEN,
                                        "Student is not enrolled in this subject");
                }
        }

        private void requireAssignment(Faculty faculty, Subject subject) {
                if (!facultySubjectRepository.existsByFacultyFacultyIdAndSubjectSubjectIdAndActiveTrue(
                                faculty.getFacultyId(), subject.getSubjectId())) {
                        throw new ResponseStatusException(HttpStatus.FORBIDDEN,
                                        "Faculty member is not assigned to this subject");
                }
        }

        private AttendanceResponse convertToResponse(Attendance attendance) {

                AttendanceResponse response = new AttendanceResponse();

                response.setAttendanceId(attendance.getAttendanceId());

                response.setStudentId(
                                attendance.getStudent().getStudentId());

                response.setStudentName(
                                attendance.getStudent().getFullName());

                response.setSubjectId(
                                attendance.getSubject().getSubjectId());

                response.setSubjectName(
                                attendance.getSubject().getSubjectName());

                response.setFacultyId(
                                attendance.getFaculty().getFacultyId());

                response.setFacultyName(
                                attendance.getFaculty().getFullName());

                response.setAttendanceDate(
                                attendance.getAttendanceDate());

                response.setStatus(
                                attendance.getStatus());

                response.setMarkedAt(
                                attendance.getMarkedAt());

                response.setRemarks(
                                attendance.getRemarks());

                return response;
        }

        public List<AttendanceResponse> getStudentAttendance(Long studentId) {
                return attendanceRepository.findByStudentStudentId(studentId).stream()
                                .map(this::convertToResponse)
                                .collect(Collectors.toList());
        }

        public List<AttendanceResponse> getFacultyAttendance(Long facultyId) {
                return attendanceRepository.findByFacultyFacultyId(facultyId).stream()
                                .map(this::convertToResponse)
                                .collect(Collectors.toList());

        }

        public AttendancePercentageResponse getAttendancePercentage(Long studentId) {

                long totalClasses = attendanceRepository.countByStudentStudentId(studentId);

                long presentClasses = attendanceRepository
                                .countByStudentStudentIdAndStatus(
                                                studentId,
                                                AttendanceStatus.PRESENT);

                long absentClasses = totalClasses - presentClasses;

                double percentage = 0;

                if (totalClasses > 0) {
                        percentage = ((double) presentClasses / totalClasses) * 100;
                }

                return new AttendancePercentageResponse(
                                studentId,
                                totalClasses,
                                presentClasses,
                                absentClasses,
                                percentage);
        }

        public List<AttendanceResponse> getSubjectAttendance(Long subjectId) {
                return attendanceRepository.findBySubjectSubjectId(subjectId).stream()
                                .map(this::convertToResponse)
                                .collect(Collectors.toList());

        }
}