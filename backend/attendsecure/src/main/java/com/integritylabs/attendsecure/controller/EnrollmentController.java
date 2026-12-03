package com.integritylabs.attendsecure.controller;

import com.integritylabs.attendsecure.entity.Enrollment;
import com.integritylabs.attendsecure.exception.ResourceNotFoundException;
import com.integritylabs.attendsecure.repository.EnrollmentRepository;
import com.integritylabs.attendsecure.repository.StudentRepository;
import com.integritylabs.attendsecure.repository.SubjectRepository;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/api/v1/subjects/{subjectId}/students")
public class EnrollmentController {

    public record EnrolledStudent(Long studentId, String rollNumber, String fullName,
            String department, Integer year, String section) {
    }

    private final EnrollmentRepository enrollmentRepository;
    private final StudentRepository studentRepository;
    private final SubjectRepository subjectRepository;

    public EnrollmentController(EnrollmentRepository enrollmentRepository,
            StudentRepository studentRepository, SubjectRepository subjectRepository) {
        this.enrollmentRepository = enrollmentRepository;
        this.studentRepository = studentRepository;
        this.subjectRepository = subjectRepository;
    }

    @PreAuthorize("hasRole('ADMIN') or @access.teaches(authentication, #subjectId)")
    @GetMapping
    public List<EnrolledStudent> list(@PathVariable Long subjectId) {
        return enrollmentRepository.findBySubjectSubjectIdOrderByStudentRollNumber(subjectId).stream()
                .map(Enrollment::getStudent)
                .map(s -> new EnrolledStudent(s.getStudentId(), s.getRollNumber(), s.getFullName(),
                        s.getDepartment(), s.getYear(), s.getSection()))
                .toList();
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping("/{studentId}")
    @ResponseStatus(HttpStatus.CREATED)
    public void enrol(@PathVariable Long subjectId, @PathVariable Long studentId) {
        var subject = subjectRepository.findById(subjectId)
                .orElseThrow(() -> new ResourceNotFoundException("Subject not found"));
        var student = studentRepository.findById(studentId)
                .orElseThrow(() -> new ResourceNotFoundException("Student not found"));
        if (enrollmentRepository.existsByStudentStudentIdAndSubjectSubjectId(studentId, subjectId)) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Student is already enrolled");
        }
        Enrollment enrollment = new Enrollment();
        enrollment.setStudent(student);
        enrollment.setSubject(subject);
        enrollmentRepository.save(enrollment);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{studentId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void remove(@PathVariable Long subjectId, @PathVariable Long studentId) {
        enrollmentRepository.delete(enrollmentRepository
                .findByStudentStudentIdAndSubjectSubjectId(studentId, subjectId)
                .orElseThrow(() -> new ResourceNotFoundException("Enrolment not found")));
    }
}
