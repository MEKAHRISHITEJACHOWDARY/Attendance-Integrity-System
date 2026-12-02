package com.integritylabs.attendsecure.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.integritylabs.attendsecure.dto.FacultyRequest;
import com.integritylabs.attendsecure.dto.FacultyResponse;
import com.integritylabs.attendsecure.entity.Faculty;
import com.integritylabs.attendsecure.enums.UserRole;
import com.integritylabs.attendsecure.exception.ResourceNotFoundException;
import com.integritylabs.attendsecure.repository.FacultyRepository;

@Service
public class FacultyService {

    @Autowired
    private FacultyRepository facultyRepository;
    @Autowired
    private BCryptPasswordEncoder passwordEncoder;

    public FacultyResponse createFaculty(FacultyRequest request) {
System.out.println("FacultyService.createFaculty()");
        Faculty faculty = new Faculty();

        faculty.setEmployeeId(request.getEmployeeId());
        faculty.setFullName(request.getFullName());
        faculty.setEmail(request.getEmail());
        faculty.setPhoneNumber(request.getPhoneNumber());
        faculty.setDepartment(request.getDepartment());
        faculty.setDesignation(request.getDesignation());

        faculty.setPassword(passwordEncoder.encode(request.getPassword()));
        faculty.setRole(UserRole.FACULTY);

        faculty.setActive(true);
      
        Faculty savedFaculty = facultyRepository.save(faculty);

        return mapToResponse(savedFaculty);
    }

    public List<FacultyResponse> getAllFaculty() {

        return facultyRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    public FacultyResponse getFacultyById(Long id) {

        Faculty faculty = facultyRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Faculty not found"));

        return mapToResponse(faculty);
    }

    public FacultyResponse updateFaculty(Long id, FacultyRequest request) {

        Faculty faculty = facultyRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Faculty not found"));

        faculty.setEmployeeId(request.getEmployeeId());
        faculty.setFullName(request.getFullName());
        faculty.setEmail(request.getEmail());
        faculty.setPhoneNumber(request.getPhoneNumber());
        faculty.setDepartment(request.getDepartment());
        faculty.setDesignation(request.getDesignation());

        Faculty updatedFaculty = facultyRepository.save(faculty);

        return mapToResponse(updatedFaculty);
    }

    public String deleteFaculty(Long id) {

        Faculty faculty = facultyRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Faculty not found"));

        facultyRepository.delete(faculty);

        return "Faculty deleted successfully.";
    }

    private FacultyResponse mapToResponse(Faculty faculty) {

        FacultyResponse response = new FacultyResponse();

        response.setFacultyId(faculty.getFacultyId());
        response.setEmployeeId(faculty.getEmployeeId());
        response.setFullName(faculty.getFullName());
        response.setEmail(faculty.getEmail());
        response.setPhoneNumber(faculty.getPhoneNumber());
        response.setDepartment(faculty.getDepartment());
        response.setDesignation(faculty.getDesignation());
        response.setActive(faculty.getActive());

        return response;
    }

    public Page<FacultyResponse> getFaculty(
            int page,
            int size) {

        Pageable pageable = PageRequest.of(page, size);

        Page<Faculty> faculty = facultyRepository.findAll(pageable);

        return faculty.map(this::mapToResponse);
    }
}