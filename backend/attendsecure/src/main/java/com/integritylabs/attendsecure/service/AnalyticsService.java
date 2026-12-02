package com.integritylabs.attendsecure.service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.integritylabs.attendsecure.dto.analytics.FacultyAnalyticsResponse;
import com.integritylabs.attendsecure.dto.analytics.LowAttendanceResponse;
import com.integritylabs.attendsecure.dto.analytics.OverallAnalyticsResponse;
import com.integritylabs.attendsecure.dto.analytics.StudentAnalyticsResponse;
import com.integritylabs.attendsecure.dto.analytics.SubjectAnalyticsResponse;
import com.integritylabs.attendsecure.dto.analytics.TopStudentResponse;
import com.integritylabs.attendsecure.entity.Attendance;
import com.integritylabs.attendsecure.entity.Faculty;
import com.integritylabs.attendsecure.entity.Student;
import com.integritylabs.attendsecure.entity.Subject;
import com.integritylabs.attendsecure.enums.AttendanceStatus;
import com.integritylabs.attendsecure.exception.FacultyNotFoundException;
import com.integritylabs.attendsecure.exception.StudentNotFoundException;
import com.integritylabs.attendsecure.exception.SubjectNotFoundException;
import com.integritylabs.attendsecure.repository.AttendanceRepository;
import com.integritylabs.attendsecure.repository.FacultyRepository;
import com.integritylabs.attendsecure.repository.StudentRepository;
import com.integritylabs.attendsecure.repository.SubjectRepository;

@Service
public class AnalyticsService {

    private final StudentRepository studentRepository;
    private final FacultyRepository facultyRepository;
    private final SubjectRepository subjectRepository;
    private final AttendanceRepository attendanceRepository;

    public AnalyticsService(
            StudentRepository studentRepository,
            FacultyRepository facultyRepository,
            SubjectRepository subjectRepository,
            AttendanceRepository attendanceRepository) {

        this.studentRepository = studentRepository;
        this.facultyRepository = facultyRepository;
        this.subjectRepository = subjectRepository;
        this.attendanceRepository = attendanceRepository;
    }

    public OverallAnalyticsResponse getOverallAnalytics() {

        OverallAnalyticsResponse response =
                new OverallAnalyticsResponse();

        long totalStudents = studentRepository.count();
        long totalFaculty = facultyRepository.count();
        long totalSubjects = subjectRepository.count();
        long totalAttendanceRecords = attendanceRepository.count();

        long todayAttendance =
                attendanceRepository.countByAttendanceDate(LocalDate.now());

        Double averageTrustScore =
                studentRepository.getAverageTrustScore();

        if (averageTrustScore == null) {
            averageTrustScore = 0.0;
        }

        double overallAttendancePercentage = 0.0;

        if (totalAttendanceRecords > 0) {
            long presentRecords = attendanceRepository.findAll().stream()
                    .filter(a -> a.getStatus() == AttendanceStatus.PRESENT)
                    .count();
            overallAttendancePercentage =
                    (presentRecords * 100.0) / totalAttendanceRecords;
        }

        response.setTotalStudents(totalStudents);
        response.setTotalFaculty(totalFaculty);
        response.setTotalSubjects(totalSubjects);
        response.setTotalAttendanceRecords(totalAttendanceRecords);
        response.setTodayAttendance(todayAttendance);
        response.setAverageTrustScore(averageTrustScore);
        response.setOverallAttendancePercentage(overallAttendancePercentage);

        return response;
    }

    public SubjectAnalyticsResponse getSubjectAnalytics(Long subjectId) {

    Subject subject = subjectRepository.findById(subjectId)
            .orElseThrow(() ->
                    new SubjectNotFoundException("Subject not found with id: " + subjectId));

    long totalAttendance =
            attendanceRepository.findBySubjectSubjectId(subjectId).size();

    long presentCount =
            attendanceRepository.countPresentBySubject(subjectId);

    long absentCount =
            attendanceRepository.countAbsentBySubject(subjectId);

    double attendancePercentage = 0.0;

    if (totalAttendance > 0) {
        attendancePercentage =
                (presentCount * 100.0) / totalAttendance;
    }

    SubjectAnalyticsResponse response =
            new SubjectAnalyticsResponse();

    response.setSubjectId(subject.getSubjectId());
    response.setSubjectName(subject.getSubjectName());
    response.setTotalAttendance(totalAttendance);
    response.setPresentCount(presentCount);
    response.setAbsentCount(absentCount);
    response.setAttendancePercentage(attendancePercentage);

    return response;
}

public StudentAnalyticsResponse getStudentAnalytics(Long studentId) {

    Student student = studentRepository.findById(studentId)
            .orElseThrow(() ->
                    new StudentNotFoundException("Student not found with id: " + studentId));

    long totalClasses =
            attendanceRepository.countByStudentStudentId(studentId);

    long presentClasses =
            attendanceRepository.countByStudentStudentIdAndStatus(
                    studentId,
                    AttendanceStatus.PRESENT);

    long absentClasses =
            attendanceRepository.countByStudentStudentIdAndStatus(
                    studentId,
                    AttendanceStatus.ABSENT);

    double attendancePercentage = 0.0;

    if (totalClasses > 0) {
        attendancePercentage =
                (presentClasses * 100.0) / totalClasses;
    }

    String attendanceStatus;

    if (attendancePercentage >= 90) {
        attendanceStatus = "EXCELLENT";
    } else if (attendancePercentage >= 75) {
        attendanceStatus = "GOOD";
    } else {
        attendanceStatus = "LOW";
    }

    String riskLevel;

    if (student.getTrustScore() >= 90) {
        riskLevel = "TRUSTED";
    } else if (student.getTrustScore() >= 70) {
        riskLevel = "REVIEW";
    } else {
        riskLevel = "FLAGGED";
    }

    StudentAnalyticsResponse response =
            new StudentAnalyticsResponse();

    response.setStudentId(student.getStudentId());
    response.setStudentName(student.getFullName());
    response.setDepartment(student.getDepartment());
    response.setYear(student.getYear());
    response.setSection(student.getSection());

    response.setTotalClasses(totalClasses);
    response.setPresentClasses(presentClasses);
    response.setAbsentClasses(absentClasses);

    response.setAttendancePercentage(attendancePercentage);
    response.setTrustScore(student.getTrustScore());

    response.setAttendanceStatus(attendanceStatus);
    response.setRiskLevel(riskLevel);

    return response;
}

public FacultyAnalyticsResponse getFacultyAnalytics(Long facultyId) {

    Faculty faculty = facultyRepository.findById(facultyId)
            .orElseThrow(() ->
                    new FacultyNotFoundException(
                            "Faculty not found with id: " + facultyId));

    long classesConducted =
            attendanceRepository.countByFacultyFacultyId(facultyId);

    long todayClasses =
            attendanceRepository.countByFacultyFacultyIdAndAttendanceDate(
                    facultyId,
                    LocalDate.now());

    long subjectsHandled =
            attendanceRepository.countDistinctSubjectsByFaculty(facultyId);

    long totalStudentsMarked = attendanceRepository.findByFacultyWithDetails(facultyId)
            .stream()
            .map((Attendance a) -> a.getStudent().getStudentId())
            .distinct()
            .count();

    FacultyAnalyticsResponse response =
            new FacultyAnalyticsResponse();

    response.setFacultyId(faculty.getFacultyId());
    response.setFacultyName(faculty.getFullName());
    response.setDepartment(faculty.getDepartment());

    response.setClassesConducted(classesConducted);
    response.setTodayClasses(todayClasses);
    response.setSubjectsHandled(subjectsHandled);
    response.setTotalStudentsMarked(totalStudentsMarked);

    return response;
}

public List<LowAttendanceResponse> getLowAttendanceStudents() {

    List<LowAttendanceResponse> responseList = new ArrayList<>();

    List<Student> students = studentRepository.findAll();

    for (Student student : students) {

        long totalClasses =
                attendanceRepository.countByStudentStudentId(
                        student.getStudentId());

        if (totalClasses == 0) {
            continue;
        }

        long presentClasses =
                attendanceRepository.countByStudentStudentIdAndStatus(
                        student.getStudentId(),
                        AttendanceStatus.PRESENT);

        double attendancePercentage = 0.0;

        if (totalClasses > 0) {
            attendancePercentage =
                    (presentClasses * 100.0) / totalClasses;
        }

        if (attendancePercentage < 75.0) {

            LowAttendanceResponse response =
                    new LowAttendanceResponse();

            response.setStudentId(student.getStudentId());
            response.setStudentName(student.getFullName());
            response.setRollNumber(student.getRollNumber());
            response.setDepartment(student.getDepartment());
            response.setAttendancePercentage(attendancePercentage);

            responseList.add(response);
        }
    }

    return responseList;
}

public List<TopStudentResponse> getTopStudents() {

    List<TopStudentResponse> topStudents = new ArrayList<>();

    List<Student> students = studentRepository.findAll();

    for (Student student : students) {

        long totalClasses =
                attendanceRepository.countByStudentStudentId(
                        student.getStudentId());

        if (totalClasses == 0) {
            continue;
        }

        long presentClasses =
                attendanceRepository.countByStudentStudentIdAndStatus(
                        student.getStudentId(),
                        AttendanceStatus.PRESENT);


        double attendancePercentage = 0.0;

        if (totalClasses > 0) {
            attendancePercentage =
                    (presentClasses * 100.0) / totalClasses;
        }


        TopStudentResponse response =
                new TopStudentResponse();

        response.setStudentId(student.getStudentId());
        response.setStudentName(student.getFullName());
        response.setRollNumber(student.getRollNumber());
        response.setDepartment(student.getDepartment());
        response.setAttendancePercentage(attendancePercentage);

        topStudents.add(response);
    }


    topStudents.sort(
            (a, b) -> Double.compare(
                    b.getAttendancePercentage(),
                    a.getAttendancePercentage()
            )
    );


    return topStudents;
}
}