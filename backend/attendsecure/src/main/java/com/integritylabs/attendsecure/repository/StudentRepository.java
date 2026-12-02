package com.integritylabs.attendsecure.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.integritylabs.attendsecure.entity.Student;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {

    @Query("""
SELECT COALESCE(AVG(s.trustScore),0)
FROM Student s
""")
double getAverageTrustScore();

Optional<Student> findByEmail(String email);
}