package com.integritylabs.attendsecure.controller;

import com.integritylabs.attendsecure.dto.FacultySubjectResponse;
import com.integritylabs.attendsecure.exception.ResourceNotFoundException;
import com.integritylabs.attendsecure.repository.FacultyRepository;
import com.integritylabs.attendsecure.repository.StudentRepository;
import com.integritylabs.attendsecure.service.FacultySubjectService;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/** "Who am I?" endpoints. The identity always comes from the token, never from the request. */
@RestController
@RequestMapping("/api/v1/me")
public class MeController {

    private final StudentRepository studentRepository;
    private final FacultyRepository facultyRepository;
    private final FacultySubjectService facultySubjectService;

    public MeController(StudentRepository studentRepository, FacultyRepository facultyRepository,
            FacultySubjectService facultySubjectService) {
        this.studentRepository = studentRepository;
        this.facultyRepository = facultyRepository;
        this.facultySubjectService = facultySubjectService;
    }

    @PreAuthorize("isAuthenticated()")
    @GetMapping
    public Map<String, Object> me(Authentication auth) {
        String role = auth.getAuthorities().iterator().next().getAuthority().replace("ROLE_", "");
        Map<String, Object> me = new LinkedHashMap<>();
        me.put("role", role);
        me.put("email", auth.getName());
        if (role.equals("STUDENT")) {
            var student = studentRepository.findByEmail(auth.getName())
                    .orElseThrow(() -> new ResourceNotFoundException("Student not found"));
            me.put("id", student.getStudentId());
            me.put("name", student.getFullName());
        } else if (role.equals("FACULTY")) {
            var faculty = facultyRepository.findByEmail(auth.getName())
                    .orElseThrow(() -> new ResourceNotFoundException("Faculty not found"));
            me.put("id", faculty.getFacultyId());
            me.put("name", faculty.getFullName());
        }
        return me;
    }

    @PreAuthorize("hasRole('FACULTY')")
    @GetMapping("/subjects")
    public List<FacultySubjectResponse> mySubjects(Authentication auth) {
        var faculty = facultyRepository.findByEmail(auth.getName())
                .orElseThrow(() -> new ResourceNotFoundException("Faculty not found"));
        return facultySubjectService.getAssignmentsByFaculty(faculty.getFacultyId());
    }
}
