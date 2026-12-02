package com.integritylabs.attendsecure.service;

import org.springframework.stereotype.Service;

import com.integritylabs.attendsecure.repository.AttendanceRepository;

@Service
public class AttendanceAnalyticsService {

    private final AttendanceRepository attendanceRepository;


    public AttendanceAnalyticsService(
            AttendanceRepository attendanceRepository) {
        this.attendanceRepository = attendanceRepository;
    }


    // Subject analytics

    public long getPresentCount(Long subjectId) {

        return attendanceRepository
                .countPresentBySubject(subjectId);
    }


    public long getAbsentCount(Long subjectId) {

        return attendanceRepository
                .countAbsentBySubject(subjectId);
    }

}