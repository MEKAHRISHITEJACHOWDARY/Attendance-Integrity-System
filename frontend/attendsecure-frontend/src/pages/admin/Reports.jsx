import { useState } from "react";
import { Box, Button, Typography } from "@mui/material";
import { DataTable, Page, Stats, percent, useApi } from "../../components/Page";

export function AdminHome() {
    const { data, error } = useApi("/api/v1/admin/dashboard");
    return (
        <Page role="ADMIN" title="Admin Dashboard" error={error}>
            <Stats items={[
                ["Students", data?.totalStudents],
                ["Faculty", data?.totalFaculty],
                ["Subjects", data?.totalSubjects],
                ["Attendance records", data?.totalAttendanceRecords],
                ["Marked today", data?.todayAttendance],
                ["Average trust score", data?.averageTrustScore?.toFixed(1)],
                ["Verifications", data?.attendanceVerificationRecords],
            ]} />
        </Page>
    );
}

export function AdminAttendance() {
    const [page, setPage] = useState(0);
    const { data, error } = useApi(`/api/v1/attendance/page?page=${page}&size=15`);
    return (
        <Page role="ADMIN" title="Attendance" error={error}>
            <DataTable rows={data?.content} columns={[
                ["Date", "attendanceDate"], ["Student", "studentName"], ["Subject", "subjectName"],
                ["Faculty", "facultyName"], ["Status", "status"], ["Remarks", "remarks"],
            ]} />
            <Box sx={{ display: "flex", gap: 2, alignItems: "center" }}>
                <Button disabled={page === 0} onClick={() => setPage(page - 1)}>Previous</Button>
                <Typography>Page {page + 1} of {Math.max(data?.totalPages ?? 1, 1)}</Typography>
                <Button disabled={!data || page + 1 >= data.totalPages} onClick={() => setPage(page + 1)}>Next</Button>
            </Box>
        </Page>
    );
}

const rankColumns = [
    ["Roll number", "rollNumber"], ["Student", "studentName"], ["Department", "department"],
    ["Attendance", (r) => percent(r.attendancePercentage)],
];

export function AdminAnalytics() {
    const overall = useApi("/api/v1/analytics/overall");
    const low = useApi("/api/v1/analytics/low-attendance");
    const top = useApi("/api/v1/analytics/top-students");
    const d = overall.data;
    return (
        <Page role="ADMIN" title="Analytics" error={overall.error || low.error || top.error}>
            <Stats items={[
                ["Overall attendance", d && percent(d.overallAttendancePercentage)],
                ["Records", d?.totalAttendanceRecords],
                ["Marked today", d?.todayAttendance],
                ["Average trust score", d?.averageTrustScore?.toFixed(1)],
            ]} />
            <Typography variant="h6" gutterBottom>Low attendance</Typography>
            <DataTable rows={low.data} columns={rankColumns} />
            <Typography variant="h6" gutterBottom>Top students</Typography>
            <DataTable rows={top.data} columns={rankColumns} />
        </Page>
    );
}
