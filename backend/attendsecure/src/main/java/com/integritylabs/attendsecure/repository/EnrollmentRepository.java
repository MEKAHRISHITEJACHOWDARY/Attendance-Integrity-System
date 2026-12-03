package com.integritylabs.attendsecure.repository;

import com.integritylabs.attendsecure.entity.Enrollment;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EnrollmentRepository extends JpaRepository<Enrollment, Long> {

    boolean existsByStudentStudentIdAndSubjectSubjectId(Long studentId, Long subjectId);

    Optional<Enrollment> findByStudentStudentIdAndSubjectSubjectId(Long studentId, Long subjectId);

    List<Enrollment> findBySubjectSubjectIdOrderByStudentRollNumber(Long subjectId);
}
