package com.integritylabs.attendsecure.service;

import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.integritylabs.attendsecure.dto.auth.LoginRequest;
import com.integritylabs.attendsecure.dto.auth.LoginResponse;
import com.integritylabs.attendsecure.entity.Admin;
import com.integritylabs.attendsecure.entity.Faculty;
import com.integritylabs.attendsecure.entity.Student;
import com.integritylabs.attendsecure.repository.AdminRepository;
import com.integritylabs.attendsecure.repository.FacultyRepository;
import com.integritylabs.attendsecure.repository.StudentRepository;
import com.integritylabs.attendsecure.security.JwtService;

@Service
public class AuthService {

    private final StudentRepository studentRepository;
    private final FacultyRepository facultyRepository;
    private final AdminRepository adminRepository;
    private final JwtService jwtService;
private final PasswordEncoder passwordEncoder;

    public AuthService(
        StudentRepository studentRepository,
        FacultyRepository facultyRepository,
        AdminRepository adminRepository,
        JwtService jwtService,
        PasswordEncoder passwordEncoder) {

    this.studentRepository = studentRepository;
    this.facultyRepository = facultyRepository;
    this.adminRepository = adminRepository;
    this.jwtService = jwtService;
    this.passwordEncoder = passwordEncoder;
}

    public LoginResponse login(LoginRequest request) {

        // Student Login
        Student student = studentRepository
                .findByEmail(request.getEmail())
                .orElse(null);


       if (student != null &&
        passwordEncoder.matches(
                request.getPassword(),
                student.getPassword())) {
                        
            String token = jwtService.generateToken(
                    student.getEmail(),
                    "STUDENT"
            );

            return new LoginResponse(
                    token,
                    "STUDENT",
                    "Login successful"
            );
        }


        // Faculty Login
        Faculty faculty = facultyRepository
                .findByEmail(request.getEmail())
                .orElse(null);


        if (faculty != null && passwordEncoder.matches(
        request.getPassword(),
        faculty.getPassword())) {

            String token = jwtService.generateToken(
                    faculty.getEmail(),
                    "FACULTY"
            );

            return new LoginResponse(
                    token,
                    "FACULTY",
                    "Login successful"
            );
        }


        // Admin Login
        Admin admin = adminRepository
                .findByEmail(request.getEmail())
                .orElse(null);


        if (admin != null &&
                passwordEncoder.matches(
        request.getPassword(),
        admin.getPassword())) {

            String token = jwtService.generateToken(
                    admin.getEmail(),
                    "ADMIN"
            );

            return new LoginResponse(
                    token,
                    "ADMIN",
                    "Login successful"
            );
        }


        throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Invalid email or password");
    }
}