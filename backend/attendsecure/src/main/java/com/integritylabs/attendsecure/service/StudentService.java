package com.integritylabs.attendsecure.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.integritylabs.attendsecure.dto.StudentRequest;
import com.integritylabs.attendsecure.dto.StudentResponse;
import com.integritylabs.attendsecure.dto.TrustScoreResponse;
import com.integritylabs.attendsecure.entity.Student;
import com.integritylabs.attendsecure.exception.ResourceNotFoundException;
import com.integritylabs.attendsecure.repository.StudentRepository;

@Service
public class StudentService {

    @Autowired
    private StudentRepository studentRepository;
    @Autowired
    private PasswordEncoder passwordEncoder;

    public StudentResponse createStudent(StudentRequest request) {

        Student student = new Student();

        student.setRollNumber(request.getRollNumber());
        student.setFullName(request.getFullName());
        student.setEmail(request.getEmail());
        student.setPassword(
                passwordEncoder.encode(
                        request.getPassword()));
        student.setPhoneNumber(request.getPhoneNumber());
        student.setDepartment(request.getDepartment());
        student.setYear(request.getYear());
        student.setSection(request.getSection());

        Student savedStudent = studentRepository.save(student);

        return convertToResponse(savedStudent);
    }

    public List<StudentResponse> getAllStudents() {

        return studentRepository.findAll()
                .stream()
                .map(this::convertToResponse)
                .toList();
    }

    public StudentResponse getStudentById(Long studentId) {

        Student student = studentRepository.findById(studentId)
                .orElseThrow(() -> new ResourceNotFoundException("Student not found"));
        return convertToResponse(student);
    }

    public StudentResponse updateStudent(Long studentId, StudentRequest request) {

        Student student = studentRepository.findById(studentId)
                .orElseThrow(() -> new ResourceNotFoundException("Student not found"));

        student.setRollNumber(request.getRollNumber());
        student.setFullName(request.getFullName());
        student.setEmail(request.getEmail());
        if (request.getPassword() != null && !request.getPassword().isBlank()) {
            student.setPassword(passwordEncoder.encode(request.getPassword()));
        }
        student.setPhoneNumber(request.getPhoneNumber());
        student.setDepartment(request.getDepartment());
        student.setYear(request.getYear());
        student.setSection(request.getSection());

        Student updatedStudent = studentRepository.save(student);

        return convertToResponse(updatedStudent);
    }

    public String deleteStudent(Long studentId) {

        Student student = studentRepository.findById(studentId)
                .orElseThrow(() -> new ResourceNotFoundException("Student not found"));

        studentRepository.delete(student);

        return "Student deleted successfully.";
    }

    public TrustScoreResponse getTrustScore(Long studentId) {

        Student student = studentRepository.findById(studentId)
                .orElseThrow(() -> new RuntimeException("Student not found"));

        Double score = student.getTrustScore();

        String status;

        if (score >= 80) {
            status = "GOOD";
        } else if (score >= 50) {
            status = "AVERAGE";
        } else {
            status = "LOW";
        }

        return new TrustScoreResponse(
                student.getStudentId(),
                score,
                status);
    }

    public Page<StudentResponse> getStudents(
            int page,
            int size) {

        Pageable pageable = PageRequest.of(page, size);

        Page<Student> students = studentRepository.findAll(pageable);

        return students.map(this::convertToResponse);
    }

    private StudentResponse convertToResponse(Student student) {

        StudentResponse response = new StudentResponse();

        response.setStudentId(student.getStudentId());
        response.setRollNumber(student.getRollNumber());
        response.setFullName(student.getFullName());
        response.setEmail(student.getEmail());
        response.setPhoneNumber(student.getPhoneNumber());
        response.setDepartment(student.getDepartment());
        response.setYear(student.getYear());
        response.setSection(student.getSection());
        response.setTrustScore(student.getTrustScore());
        response.setQrEnabled(student.getQrEnabled());

        return response;
    }
}