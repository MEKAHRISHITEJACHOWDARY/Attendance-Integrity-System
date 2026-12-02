
package com.integritylabs.attendsecure.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.integritylabs.attendsecure.dto.FacultySubjectRequest;
import com.integritylabs.attendsecure.dto.FacultySubjectResponse;
import com.integritylabs.attendsecure.service.FacultySubjectService;

@RestController
@RequestMapping("/api/v1/faculty-subjects")
public class FacultySubjectController {

    private final FacultySubjectService facultySubjectService;

    public FacultySubjectController(
            FacultySubjectService facultySubjectService) {

        this.facultySubjectService = facultySubjectService;
    }

    // CREATE ASSIGNMENT
    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping
    public ResponseEntity<FacultySubjectResponse> createAssignment(
            @RequestBody FacultySubjectRequest request) {

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(facultySubjectService.createAssignment(request));
    }

    // GET ALL ASSIGNMENTS
    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping
    public ResponseEntity<List<FacultySubjectResponse>> getAllAssignments() {

        return ResponseEntity.ok(
                facultySubjectService.getAllAssignments());
    }

    // GET ASSIGNMENT BY ID
    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/{id}")
    public ResponseEntity<FacultySubjectResponse> getAssignmentById(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                facultySubjectService.getAssignmentById(id));
    }

    // UPDATE ASSIGNMENT
    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/{id}")
    public ResponseEntity<FacultySubjectResponse> updateAssignment(
            @PathVariable Long id,
            @RequestBody FacultySubjectRequest request) {

        return ResponseEntity.ok(
                facultySubjectService.updateAssignment(id, request));
    }

    // DEACTIVATE ASSIGNMENT
    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteAssignment(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                facultySubjectService.deleteAssignment(id));
    }

    // GET ASSIGNMENTS BY FACULTY
    @PreAuthorize("hasAnyRole('ADMIN')")
    @GetMapping("/faculty/{facultyId}")
    public ResponseEntity<List<FacultySubjectResponse>>
            getAssignmentsByFaculty(@PathVariable Long facultyId) {

        return ResponseEntity.ok(
                facultySubjectService.getAssignmentsByFaculty(facultyId));
    }

    // GET ASSIGNMENTS BY SUBJECT
    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/subject/{subjectId}")
    public ResponseEntity<List<FacultySubjectResponse>>
            getAssignmentsBySubject(@PathVariable Long subjectId) {

        return ResponseEntity.ok(
                facultySubjectService.getAssignmentsBySubject(subjectId));
    }
}
