package com.integritylabs.attendsecure.service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.stereotype.Service;

import com.integritylabs.attendsecure.dto.FacultyDashboardResponse;
import com.integritylabs.attendsecure.entity.Attendance;
import com.integritylabs.attendsecure.entity.Faculty;
import com.integritylabs.attendsecure.enums.AttendanceStatus;
import com.integritylabs.attendsecure.exception.ResourceNotFoundException;
import com.integritylabs.attendsecure.repository.AttendanceRepository;
import com.integritylabs.attendsecure.repository.FacultyRepository;


@Service
public class FacultyDashboardService {


    private final FacultyRepository facultyRepository;
    private final AttendanceRepository attendanceRepository;


    public FacultyDashboardService(
            FacultyRepository facultyRepository,
            AttendanceRepository attendanceRepository) {

        this.facultyRepository = facultyRepository;
        this.attendanceRepository = attendanceRepository;
    }


    public FacultyDashboardResponse getFacultyDashboard(Long facultyId) {


        Faculty faculty = facultyRepository.findById(facultyId)
                .orElseThrow(() ->
                new ResourceNotFoundException("Faculty not found"));


        long totalSubjects =
                attendanceRepository.countDistinctSubjectsByFaculty(facultyId);


        long totalAttendanceMarked =
                attendanceRepository.countByFacultyFacultyId(facultyId);


        long todayAttendanceMarked =
                attendanceRepository
                .countByFacultyFacultyIdAndAttendanceDate(
                        facultyId,
                        LocalDate.now()
                );


        List<Attendance> attendanceList =
        attendanceRepository.findByFacultyWithDetails(facultyId);

        long totalClasses = attendanceList.size();

        long presentClasses = attendanceList.stream()
                .filter(a ->
                a.getStatus() == AttendanceStatus.PRESENT)
                .count();


        double averageAttendance = 0;

        if (totalClasses > 0) {

            averageAttendance =
                    ((double) presentClasses / totalClasses) * 100;
        }


        FacultyDashboardResponse response =
                new FacultyDashboardResponse();


        response.setFacultyId(facultyId);

        response.setFacultyName(
                faculty.getFullName()
        );

        response.setTotalSubjects(
                (int) totalSubjects
        );

        response.setTotalAttendanceMarked(
                (int) totalAttendanceMarked
        );

        response.setTodayAttendanceMarked(
                (int) todayAttendanceMarked
        );

        response.setAverageAttendancePercentage(
                Math.round(averageAttendance * 100.0) / 100.0
        );


        return response;
    }
}