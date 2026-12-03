import { Alert, Box, Button, Typography } from "@mui/material";
import {
    CheckCircle, EventAvailable, FactCheck, Groups, MenuBook, PeopleAlt, QrCode2, School, Today, VerifiedUser,
} from "@mui/icons-material";
import { useNavigate } from "react-router-dom";
import { DataTable, percent, useApi } from "../components/Page";
import {
    AttendanceBar, CodeChip, DashboardPage, Panel, RecentActivity, StatCards, StatusChip, TwoColumns,
} from "../components/Dashboard";
import { bySubject, statusWord } from "../utils/attendance";

export function FacultyHome() {
    const navigate = useNavigate();
    const me = useApi("/api/v1/me");
    const subjects = useApi("/api/v1/me/subjects");
    const stats = useApi(me.data ? `/api/v1/analytics/faculty/${me.data.id}` : null);
    const records = useApi(me.data ? `/api/v1/attendance/faculty/${me.data.id}` : null);
    const totals = bySubject(records.data);

    return (
        <DashboardPage role="FACULTY" name={me.data?.name} subtitle="Faculty overview"
            error={me.error || subjects.error || stats.error || records.error}
            action={{ label: "Start QR session", to: "/faculty/attendance", icon: <QrCode2 /> }}>
            <StatCards items={[
                { label: "Assigned subjects", value: subjects.data?.length, icon: <MenuBook /> },
                { label: "Attendance records", value: stats.data?.classesConducted, icon: <CheckCircle />, color: "success" },
                { label: "Marked today", value: stats.data?.todayClasses, icon: <Today />, color: "warning" },
                { label: "Students marked", value: stats.data?.totalStudentsMarked, icon: <PeopleAlt />, color: "info" },
            ]} />
                <Panel title="Your subjects">
                    <DataTable rows={subjects.data} empty="No subjects assigned. Ask the admin." columns={[
                        ["Code", (s) => <CodeChip code={s.subjectCode} />],
                        ["Subject", "subjectName"],
                        ["Attendance", (s) => <AttendanceBar {...totals[s.subjectId]} />],
                        ["Action", (s) => (
                            <Button size="small" variant="outlined"
                                onClick={() => navigate("/faculty/attendance", { state: { subjectId: s.subjectId } })}>
                                Take attendance
                            </Button>
                        )],
                    ]} />
                </Panel>
        </DashboardPage>
    );
}

export function AdminHome() {
    const stats = useApi("/api/v1/admin/dashboard");
    const overall = useApi("/api/v1/analytics/overall");
    const subjects = useApi("/api/v1/subjects");
    const records = useApi("/api/v1/attendance");
    const totals = bySubject(records.data);
    const d = stats.data;

    return (
        <DashboardPage role="ADMIN" subtitle="Administrator overview"
            error={stats.error || overall.error || subjects.error || records.error}
            action={{ label: "Enrol students", to: "/admin/enrolments", icon: <School /> }}>
            <StatCards items={[
                { label: "Students", value: d?.totalStudents, icon: <School /> },
                { label: "Faculty", value: d?.totalFaculty, icon: <Groups />, color: "info" },
                { label: "Subjects", value: d?.totalSubjects, icon: <MenuBook />, color: "warning" },
                {
                    label: "Overall attendance", color: "success", icon: <FactCheck />,
                    value: overall.data && (d?.totalAttendanceRecords ? percent(overall.data.overallAttendancePercentage) : "-"),
                    note: d && `${d.totalAttendanceRecords} records, ${d.todayAttendance} today`,
                },
            ]} />
            <TwoColumns>
                <Panel title="Attendance by subject">
                    <DataTable rows={subjects.data} empty="No subjects yet." columns={[
                        ["Code", (s) => <CodeChip code={s.subjectCode} />],
                        ["Subject", "subjectName"],
                        ["Department", "department"],
                        ["Attendance", (s) => <AttendanceBar {...totals[s.subjectId]} />],
                    ]} />
                </Panel>
                <RecentActivity records={records.data}
                    text={(r) => `${r.studentName} marked ${statusWord(r.status)}, ${r.subjectName}`} />
            </TwoColumns>
        </DashboardPage>
    );
}

// Present and absent as two slices of a donut; the counts are also written below it.
function Donut({ present, absent, percentage }) {
    const total = present + absent;
    const share = total ? (present * 100) / total : 0;
    const circle = { cx: 21, cy: 21, r: 15.9155, fill: "none", strokeWidth: 6 }; // circumference 100
    return (
        <>
            <Box sx={{ position: "relative", width: 180, mx: "auto" }}>
                <Box component="svg" viewBox="0 0 42 42" role="img"
                    aria-label={`${present} present, ${absent} absent`} sx={{ display: "block", transform: "rotate(-90deg)" }}>
                    <Box component="circle" {...circle} sx={(theme) => ({ stroke: theme.palette.error.main })} />
                    <Box component="circle" {...circle} strokeDasharray={`${share} ${100 - share}`}
                        sx={(theme) => ({ stroke: theme.palette.success.main })} />
                </Box>
                <Box sx={{ position: "absolute", inset: 0, display: "grid", placeItems: "center" }}>
                    <Typography variant="h4">{Math.round(percentage)}%</Typography>
                </Box>
            </Box>
            <Box sx={{ display: "flex", justifyContent: "center", gap: 3, mt: 2 }}>
                {[["Present", present, "success.main"], ["Absent", absent, "error.main"]].map(([label, count, color]) => (
                    <Box key={label} sx={{ display: "flex", alignItems: "center", gap: 1 }}>
                        <Box sx={{ width: 12, height: 12, borderRadius: "3px", bgcolor: color }} />
                        <Typography variant="body2">{label}: {count}</Typography>
                    </Box>
                ))}
            </Box>
        </>
    );
}

export function StudentHome() {
    const me = useApi("/api/v1/me");
    const dash = useApi(me.data ? `/api/v1/student/${me.data.id}/dashboard` : null);
    const records = useApi(me.data ? `/api/v1/attendance/student/${me.data.id}` : null);
    const d = dash.data;
    const rows = Object.entries(bySubject(records.data)).map(([subjectId, t]) => ({ subjectId, ...t }));

    return (
        <DashboardPage role="STUDENT" name={me.data?.name} subtitle="Student overview"
            error={me.error || dash.error || records.error}
            action={{ label: "Mark attendance", to: "/student/attendance", icon: <QrCode2 /> }}>
            {d?.totalClasses > 0 && d.attendancePercentage < 75 && (
                <Alert severity="warning" sx={{ mb: 2 }}>Your attendance is below 75%.</Alert>
            )}
            <StatCards items={[
                { label: "Classes", value: d?.totalClasses, icon: <EventAvailable /> },
                { label: "Present", value: d?.presentClasses, icon: <CheckCircle />, color: "success" },
                { label: "Absent", value: d?.absentClasses, icon: <Today />, color: "error" },
                { label: "Trust score", value: d?.trustScore?.toFixed(1), icon: <VerifiedUser />, color: "info" },
            ]} />
            <TwoColumns>
                <Panel title="Attendance by subject">
                    <DataTable rows={records.data && rows} empty="No attendance yet." columns={[
                        ["Subject", "subjectName"],
                        ["Attendance", (r) => <AttendanceBar {...r} />],
                    ]} />
                </Panel>
                <Panel title="Overall attendance">
                    <Box sx={{ p: 3, textAlign: "center" }}>
                        {d?.totalClasses > 0
                            ? <Donut present={d.presentClasses} absent={d.absentClasses} percentage={d.attendancePercentage} />
                            : <Typography color="text.secondary">No classes recorded yet.</Typography>}
                    </Box>
                </Panel>
            </TwoColumns>
            <Box sx={{ mt: 2 }}>
                <Panel title="Latest records">
                    <DataTable empty="No attendance yet."
                        rows={records.data && [...records.data].sort((a, b) => b.markedAt.localeCompare(a.markedAt)).slice(0, 5)}
                        columns={[
                            ["Date", "attendanceDate"], ["Subject", "subjectName"], ["Faculty", "facultyName"],
                            ["Status", (r) => <StatusChip status={r.status} />],
                        ]} />
                </Panel>
            </Box>
        </DashboardPage>
    );
}
