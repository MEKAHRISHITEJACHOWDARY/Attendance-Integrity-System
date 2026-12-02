package com.integritylabs.attendsecure.service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.integritylabs.attendsecure.dto.SubjectRequest;
import com.integritylabs.attendsecure.dto.SubjectResponse;
import com.integritylabs.attendsecure.entity.Subject;
import com.integritylabs.attendsecure.exception.ResourceNotFoundException;
import com.integritylabs.attendsecure.repository.SubjectRepository;

@Service
public class SubjectService {

    private final SubjectRepository subjectRepository;

    public SubjectService(SubjectRepository subjectRepository) {
        this.subjectRepository = subjectRepository;
    }

    // CREATE SUBJECT
    public SubjectResponse createSubject(SubjectRequest request) {

        Subject subject = new Subject();
        subject.setSubjectCode(request.getSubjectCode());
        subject.setSubjectName(request.getSubjectName());
        subject.setDepartment(request.getDepartment());
        subject.setYear(request.getYear());
        subject.setSemester(request.getSemester());
        subject.setActive(true);
        subject.setCreatedAt(LocalDateTime.now());
        subject.setUpdatedAt(LocalDateTime.now());
        subject.setCredits(request.getCredits());
        
        Subject savedSubject = subjectRepository.save(subject);

        return convertToResponse(savedSubject);
    }

    // GET ALL SUBJECTS
    public List<SubjectResponse> getAllSubjects() {

        return subjectRepository.findAll()
                .stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());
    }

    // GET SUBJECT BY ID
    public SubjectResponse getSubjectById(Long id) {

        Subject subject = subjectRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Subject not found"));

        return convertToResponse(subject);
    }


    // UPDATE SUBJECT
    public SubjectResponse updateSubject(Long id, SubjectRequest request) {

        Subject subject = subjectRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Subject not found"));


        subject.setSubjectCode(request.getSubjectCode());
        subject.setSubjectName(request.getSubjectName());
        subject.setDepartment(request.getDepartment());
        subject.setYear(request.getYear());
        subject.setSemester(request.getSemester());
        subject.setUpdatedAt(LocalDateTime.now());
        subject.setCredits(request.getCredits());

        Subject updatedSubject = subjectRepository.save(subject);

        return convertToResponse(updatedSubject);
    }


    // DELETE SUBJECT
    public void deleteSubject(Long id) {

        Subject subject = subjectRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Subject not found"));

        subjectRepository.delete(subject);
    }



    // ENTITY → DTO CONVERSION
    private SubjectResponse convertToResponse(Subject subject) {

        SubjectResponse response = new SubjectResponse();

        response.setSubjectId(subject.getSubjectId());
        response.setSubjectCode(subject.getSubjectCode());
        response.setSubjectName(subject.getSubjectName());
        response.setDepartment(subject.getDepartment());
        response.setYear(subject.getYear());
        response.setSemester(subject.getSemester());
        response.setActive(subject.getActive());
        response.setCreatedAt(subject.getCreatedAt());
        response.setUpdatedAt(subject.getUpdatedAt());
            response.setCredits(subject.getCredits());
        return response;
    }

    public Page<SubjectResponse> getSubjects(int page, int size) {

    Pageable pageable = PageRequest.of(page, size);

    Page<Subject> subjects = subjectRepository.findAll(pageable);

    return subjects.map(this::convertToResponse);
}
}