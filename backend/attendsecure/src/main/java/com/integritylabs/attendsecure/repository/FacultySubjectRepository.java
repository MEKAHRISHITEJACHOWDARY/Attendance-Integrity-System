package com.integritylabs.attendsecure.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.integritylabs.attendsecure.entity.FacultySubject;

@Repository
public interface FacultySubjectRepository
        extends JpaRepository<FacultySubject, Long> {

    List<FacultySubject> findByFacultyFacultyId(Long facultyId);

    List<FacultySubject> findBySubjectSubjectId(Long subjectId);

    List<FacultySubject> findByFacultyFacultyIdAndActiveTrue(Long facultyId);

    List<FacultySubject> findBySubjectSubjectIdAndActiveTrue(Long subjectId);

    Optional<FacultySubject> findByFacultyFacultyIdAndSubjectSubjectId(
            Long facultyId,
            Long subjectId
    );

    boolean existsByFacultyFacultyIdAndSubjectSubjectIdAndActiveTrue(
            Long facultyId,
            Long subjectId
    );
}

