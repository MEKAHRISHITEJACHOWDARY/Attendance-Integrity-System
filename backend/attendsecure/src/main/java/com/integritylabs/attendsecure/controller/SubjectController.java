package com.integritylabs.attendsecure.controller;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.integritylabs.attendsecure.dto.SubjectRequest;
import com.integritylabs.attendsecure.dto.SubjectResponse;
import com.integritylabs.attendsecure.service.SubjectService;

@RestController
@RequestMapping("/api/v1/subjects")
public class SubjectController {


    private final SubjectService subjectService;


    public SubjectController(SubjectService subjectService) {
        this.subjectService = subjectService;
    }



    // CREATE SUBJECT
    @PostMapping
    public ResponseEntity<SubjectResponse> createSubject(
            @RequestBody SubjectRequest request) {

        return new ResponseEntity<>(
                subjectService.createSubject(request),
                HttpStatus.CREATED
        );
    }



    // GET ALL SUBJECTS
    @GetMapping
    public ResponseEntity<List<SubjectResponse>> getAllSubjects() {

        return ResponseEntity.ok(
                subjectService.getAllSubjects()
        );
    }



    // GET SUBJECT BY ID
    @GetMapping("/{id}")
    public ResponseEntity<SubjectResponse> getSubjectById(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                subjectService.getSubjectById(id)
        );
    }



    // UPDATE SUBJECT
    @PutMapping("/{id}")
    public ResponseEntity<SubjectResponse> updateSubject(
            @PathVariable Long id,
            @RequestBody SubjectRequest request) {

        return ResponseEntity.ok(
                subjectService.updateSubject(id, request)
        );
    }



    // DELETE SUBJECT
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteSubject(
            @PathVariable Long id) {

        subjectService.deleteSubject(id);

        return ResponseEntity.ok(
                "Subject deleted successfully."
        );
    }
@GetMapping("/page")
public Page<SubjectResponse> getSubjects(
        @RequestParam(defaultValue = "0") int page,
        @RequestParam(defaultValue = "5") int size) {

    return subjectService.getSubjects(page, size);
}
}