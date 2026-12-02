package com.integritylabs.attendsecure.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.integritylabs.attendsecure.dto.AttendanceVerificationResponse;
import com.integritylabs.attendsecure.entity.AttendanceVerification;
import com.integritylabs.attendsecure.repository.AttendanceVerificationRepository;

@Service
public class AttendanceVerificationService {

    private final AttendanceVerificationRepository attendanceVerificationRepository;

    public AttendanceVerificationService(
            AttendanceVerificationRepository attendanceVerificationRepository) {

        this.attendanceVerificationRepository = attendanceVerificationRepository;
    }

    public List<AttendanceVerificationResponse> getStudentVerifications(Long studentId) {

        List<AttendanceVerification> verifications =
                attendanceVerificationRepository.findByStudentStudentId(studentId);

        List<AttendanceVerificationResponse> responseList = new ArrayList<>();

        for (AttendanceVerification verification : verifications) {

            AttendanceVerificationResponse response =
                    convertToResponse(verification);

            responseList.add(response);
        }

        return responseList;
    }

    private AttendanceVerificationResponse convertToResponse(
            AttendanceVerification verification) {

        AttendanceVerificationResponse response =
                new AttendanceVerificationResponse();

        response.setVerificationId(
                verification.getVerificationId());

        response.setAttendanceId(
                verification.getAttendance().getAttendanceId());

        response.setStudentId(
                verification.getStudent().getStudentId());

        response.setVerificationMethod(
                verification.getVerificationMethod());

        response.setRiskScore(
                verification.getRiskScore());

        response.setVerificationStatus(
                verification.getVerificationStatus());

        response.setVerificationTime(
                verification.getVerificationTime());

        return response;
    }
}