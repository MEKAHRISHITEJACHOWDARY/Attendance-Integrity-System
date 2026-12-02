package com.integritylabs.attendsecure.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.integritylabs.attendsecure.entity.AttendanceVerification;

public interface AttendanceVerificationRepository 
        extends JpaRepository<AttendanceVerification, Long> {

List<AttendanceVerification> findByStudentStudentId(Long studentId);
        }