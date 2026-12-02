import { useCallback, useEffect, useState } from "react";
import { Alert, Box, Button, MenuItem, Paper, TextField, Typography } from "@mui/material";
import { DataTable, Page, Stats, useApi } from "../../components/Page";
import qrService from "../../services/qrService";
import MarkAbsent from "../../components/MarkAbsent";
import CorrectAttendance from "../../components/CorrectAttendance";
import { errorText } from "../../utils/errorText";

const QR_SECONDS = 30; // matches the backend expiry

const subjectColumns = [["Code", "subjectCode"], ["Subject", "subjectName"], ["Assigned on", "assignedDate"]];

export function FacultyHome() {
    const me = useApi("/api/v1/me");
    const subjects = useApi("/api/v1/me/subjects");
    const stats = useApi(me.data ? `/api/v1/analytics/faculty/${me.data.id}` : null);
    return (
        <Page role="FACULTY" title={me.data ? `Welcome, ${me.data.name}` : "Faculty Dashboard"}
            error={me.error || subjects.error || stats.error}>
            <Stats items={[
                ["Assigned subjects", subjects.data?.length],
                ["Attendance marked", stats.data?.classesConducted],
                ["Marked today", stats.data?.todayClasses],
                ["Students marked", stats.data?.totalStudentsMarked],
            ]} />
            <DataTable columns={subjectColumns} rows={subjects.data} empty="No subjects assigned. Ask the admin." />
        </Page>
    );
}

export function FacultySubjects() {
    const subjects = useApi("/api/v1/me/subjects");
    return (
        <Page role="FACULTY" title="My Subjects" error={subjects.error}>
            <DataTable columns={subjectColumns} rows={subjects.data} empty="No subjects assigned. Ask the admin." />
        </Page>
    );
}

export function FacultyAttendance() {
    const me = useApi("/api/v1/me");
    const subjects = useApi("/api/v1/me/subjects");
    const [subjectId, setSubjectId] = useState("");
    const [running, setRunning] = useState(false);
    const [qr, setQr] = useState(null);
    const [left, setLeft] = useState(0);
    const [qrError, setQrError] = useState("");
    const records = useApi(subjectId ? `/api/v1/attendance/subject/${subjectId}` : null);
    const { reload } = records;
    const facultyId = me.data?.id;

    const generate = useCallback(async () => {
        try {
            const res = await qrService.generateQR({ facultyId, subjectId });
            setQr(res.data);
            setLeft(QR_SECONDS);
            setQrError("");
        } catch (e) {
            setQrError(errorText(e));
            setRunning(false);
            setQr(null);
        }
    }, [facultyId, subjectId]);

    // While a session is running: count down, replace expired codes, refresh the list.
    useEffect(() => {
        if (!running) return undefined;
        let seconds = QR_SECONDS;
        const timer = setInterval(() => {
            seconds -= 1;
            if (seconds <= 0) {
                seconds = QR_SECONDS;
                generate();
            } else {
                setLeft(seconds);
            }
            if (seconds % 5 === 0) reload();
        }, 1000);
        return () => clearInterval(timer);
    }, [running, generate, reload]);

    const start = () => { setRunning(true); generate(); };
    const stop = () => { setRunning(false); setQr(null); reload(); };

    return (
        <Page role="FACULTY" title="Take Attendance" error={me.error || subjects.error || qrError || records.error}>
            <Box sx={{ display: "flex", gap: 2, mb: 3, alignItems: "center" }}>
                <TextField select label="Subject" value={subjectId} disabled={running} sx={{ minWidth: 280 }}
                    onChange={(e) => { setSubjectId(e.target.value); setQr(null); }}>
                    {(subjects.data ?? []).map((s) => (
                        <MenuItem key={s.subjectId} value={s.subjectId}>{s.subjectCode} - {s.subjectName}</MenuItem>
                    ))}
                </TextField>
                {running
                    ? <Button variant="outlined" color="error" onClick={stop}>Stop</Button>
                    : <Button variant="contained" disabled={!subjectId || !facultyId} onClick={start}>Show QR code</Button>}
            </Box>
            {subjects.data?.length === 0 && <Alert severity="info">No subjects assigned. Ask the admin.</Alert>}
            {qr && (
                <Paper sx={{ p: 3, mb: 3, textAlign: "center", maxWidth: 360 }}>
                    <img src={`data:image/png;base64,${qr.qrImage}`} alt="Attendance QR code" width="300" height="300" />
                    <Typography variant="h5" sx={{ fontFamily: "monospace" }}>{qr.qrCode}</Typography>
                    <Typography color="text.secondary">New code in {left}s</Typography>
                </Paper>
            )}
            {subjectId && records.data && (
                <MarkAbsent key={subjectId} facultyId={facultyId} subjectId={subjectId}
                    records={records.data} onSaved={reload} />
            )}
            {subjectId && <Typography variant="h6" gutterBottom>Records</Typography>}
            {subjectId && (
                <DataTable rows={records.data} columns={[
                    ["Date", "attendanceDate"], ["Student", "studentName"], ["Status", "status"],
                    ["Marked by", "facultyName"], ["Remarks", "remarks"],
                    ["Action", (r) => r.facultyId === facultyId
                        && <CorrectAttendance record={r} onSaved={reload} />],
                ]} />
            )}
        </Page>
    );
}

export function FacultyStudents() {
    const students = useApi("/api/v1/students");
    return (
        <Page role="FACULTY" title="Students" error={students.error}>
            <DataTable rows={students.data} columns={[
                ["Roll number", "rollNumber"], ["Name", "fullName"], ["Department", "department"],
                ["Year", "year"], ["Section", "section"], ["Trust score", "trustScore"],
            ]} />
        </Page>
    );
}
