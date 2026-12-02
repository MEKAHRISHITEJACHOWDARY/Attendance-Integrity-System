package com.integritylabs.attendsecure.controller;

import org.springframework.security.access.prepost.PreAuthorize;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.integritylabs.attendsecure.dto.FacultyRequest;
import com.integritylabs.attendsecure.dto.FacultyResponse;
import com.integritylabs.attendsecure.service.FacultyService;

@RestController
@RequestMapping("/api/v1/faculty")
public class FacultyController {

    @Autowired
    private FacultyService facultyService;

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping
    public FacultyResponse createFaculty(@RequestBody FacultyRequest request) {
        System.out.println("========== CREATE FACULTY HIT ==========");
        System.out.println(request.getEmail());

        return facultyService.createFaculty(request);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping
    public List<FacultyResponse> getAllFaculty() {
        return facultyService.getAllFaculty();
    }

    @PreAuthorize("hasRole('ADMIN') or @access.isFaculty(authentication, #id)")
    @GetMapping("/{id}")
    public FacultyResponse getFacultyById(@PathVariable Long id) {
        return facultyService.getFacultyById(id);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/{id}")
    public FacultyResponse updateFaculty(@PathVariable Long id,
            @RequestBody FacultyRequest request) {
        return facultyService.updateFaculty(id, request);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{id}")
    public String deleteFaculty(@PathVariable Long id) {
        return facultyService.deleteFaculty(id);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/page")
    public Page<FacultyResponse> getFaculty(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size) {

        return facultyService.getFaculty(page, size);
    }
}