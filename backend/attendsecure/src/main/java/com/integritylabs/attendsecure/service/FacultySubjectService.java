
package com.integritylabs.attendsecure.service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import com.integritylabs.attendsecure.dto.FacultySubjectRequest;
import com.integritylabs.attendsecure.dto.FacultySubjectResponse;
import com.integritylabs.attendsecure.entity.Faculty;
import com.integritylabs.attendsecure.entity.FacultySubject;
import com.integritylabs.attendsecure.entity.Subject;
import com.integritylabs.attendsecure.repository.FacultyRepository;
import com.integritylabs.attendsecure.repository.FacultySubjectRepository;
import com.integritylabs.attendsecure.repository.SubjectRepository;

@Service
@Transactional
public class FacultySubjectService {

    private final FacultySubjectRepository facultySubjectRepository;
    private final FacultyRepository facultyRepository;
    private final SubjectRepository subjectRepository;

    public FacultySubjectService(
            FacultySubjectRepository facultySubjectRepository,
            FacultyRepository facultyRepository,
            SubjectRepository subjectRepository) {

        this.facultySubjectRepository = facultySubjectRepository;
        this.facultyRepository = facultyRepository;
        this.subjectRepository = subjectRepository;
    }

    // CREATE FACULTY-SUBJECT ASSIGNMENT
    public FacultySubjectResponse createAssignment(
            FacultySubjectRequest request) {

        Faculty faculty = getFaculty(request.getFacultyId());
        Subject subject = getSubject(request.getSubjectId());

        validateActiveRecords(faculty, subject);

        var existing = facultySubjectRepository
                .findByFacultyFacultyIdAndSubjectSubjectId(
                        faculty.getFacultyId(),
                        subject.getSubjectId());

        if (existing.isPresent()) {

            FacultySubject assignment = existing.get();

            if (Boolean.TRUE.equals(assignment.getActive())) {
                throw new ResponseStatusException(
                        HttpStatus.CONFLICT,
                        "This faculty-subject assignment already exists.");
            }

            // Reactivate previously deactivated assignment
            assignment.setActive(true);

            assignment.setAssignedDate(
                    request.getAssignedDate() != null
                            ? request.getAssignedDate()
                            : LocalDate.now());

            return mapToResponse(
                    facultySubjectRepository.save(assignment));
        }

        FacultySubject assignment = new FacultySubject();

        assignment.setFaculty(faculty);
        assignment.setSubject(subject);

        assignment.setAssignedDate(
                request.getAssignedDate() != null
                        ? request.getAssignedDate()
                        : LocalDate.now());

        assignment.setActive(true);

        FacultySubject savedAssignment =
                facultySubjectRepository.save(assignment);

        return mapToResponse(savedAssignment);
    }

    // GET ALL ASSIGNMENTS
    @Transactional(readOnly = true)
    public List<FacultySubjectResponse> getAllAssignments() {

        return facultySubjectRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    // GET ASSIGNMENT BY ID
    @Transactional(readOnly = true)
    public FacultySubjectResponse getAssignmentById(Long id) {

        FacultySubject assignment =
                facultySubjectRepository.findById(id)
                        .orElseThrow(() -> new ResponseStatusException(
                                HttpStatus.NOT_FOUND,
                                "Faculty-subject assignment not found."));

        return mapToResponse(assignment);
    }

    // UPDATE ASSIGNMENT
    public FacultySubjectResponse updateAssignment(
            Long id,
            FacultySubjectRequest request) {

        FacultySubject assignment =
                facultySubjectRepository.findById(id)
                        .orElseThrow(() -> new ResponseStatusException(
                                HttpStatus.NOT_FOUND,
                                "Faculty-subject assignment not found."));

        Faculty faculty = getFaculty(request.getFacultyId());
        Subject subject = getSubject(request.getSubjectId());

        validateActiveRecords(faculty, subject);

        var existing = facultySubjectRepository
                .findByFacultyFacultyIdAndSubjectSubjectId(
                        faculty.getFacultyId(),
                        subject.getSubjectId());

        if (existing.isPresent()
                && !existing.get().getAssignmentId().equals(id)) {

            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Another assignment already exists for this faculty and subject.");
        }

        assignment.setFaculty(faculty);
        assignment.setSubject(subject);

        if (request.getAssignedDate() != null) {
            assignment.setAssignedDate(request.getAssignedDate());
        }

        FacultySubject updatedAssignment =
                facultySubjectRepository.save(assignment);

        return mapToResponse(updatedAssignment);
    }

    // DEACTIVATE ASSIGNMENT
    public String deleteAssignment(Long id) {

        FacultySubject assignment =
                facultySubjectRepository.findById(id)
                        .orElseThrow(() -> new ResponseStatusException(
                                HttpStatus.NOT_FOUND,
                                "Faculty-subject assignment not found."));

        if (!Boolean.TRUE.equals(assignment.getActive())) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Assignment is already inactive.");
        }

        assignment.setActive(false);

        facultySubjectRepository.save(assignment);

        return "Faculty-subject assignment deactivated successfully.";
    }

    // GET ACTIVE SUBJECTS ASSIGNED TO A FACULTY MEMBER
    @Transactional(readOnly = true)
    public List<FacultySubjectResponse> getAssignmentsByFaculty(
            Long facultyId) {

        getFaculty(facultyId);

        return facultySubjectRepository
                .findByFacultyFacultyIdAndActiveTrue(facultyId)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    // GET ACTIVE FACULTY ASSIGNED TO A SUBJECT
    @Transactional(readOnly = true)
    public List<FacultySubjectResponse> getAssignmentsBySubject(
            Long subjectId) {

        getSubject(subjectId);

        return facultySubjectRepository
                .findBySubjectSubjectIdAndActiveTrue(subjectId)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    // FIND FACULTY
    private Faculty getFaculty(Long facultyId) {

        return facultyRepository.findById(facultyId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Faculty not found."));
    }

    // FIND SUBJECT
    private Subject getSubject(Long subjectId) {

        return subjectRepository.findById(subjectId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Subject not found."));
    }

    // VALIDATE FACULTY AND SUBJECT STATUS
    private void validateActiveRecords(
            Faculty faculty,
            Subject subject) {

        if (!Boolean.TRUE.equals(faculty.getActive())) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Cannot assign a subject to an inactive faculty member.");
        }

        if (!Boolean.TRUE.equals(subject.getActive())) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Cannot assign an inactive subject.");
        }
    }

    // CONVERT ENTITY TO RESPONSE DTO
    private FacultySubjectResponse mapToResponse(
            FacultySubject assignment) {

        FacultySubjectResponse response =
                new FacultySubjectResponse();

        response.setAssignmentId(assignment.getAssignmentId());

        response.setFacultyId(
                assignment.getFaculty().getFacultyId());

        response.setFacultyName(
                assignment.getFaculty().getFullName());

        response.setEmployeeId(
                assignment.getFaculty().getEmployeeId());

        response.setSubjectId(
                assignment.getSubject().getSubjectId());

        response.setSubjectName(
                assignment.getSubject().getSubjectName());

        response.setSubjectCode(
                assignment.getSubject().getSubjectCode());

        response.setAssignedDate(assignment.getAssignedDate());

        response.setActive(assignment.getActive());

        response.setCreatedAt(assignment.getCreatedAt());

        response.setUpdatedAt(assignment.getUpdatedAt());

        return response;
    }
}
