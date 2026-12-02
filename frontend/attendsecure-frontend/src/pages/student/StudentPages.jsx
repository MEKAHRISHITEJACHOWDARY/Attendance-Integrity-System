import { useCallback, useState } from "react";
import { Alert, Box, Button, Paper, TextField, Typography } from "@mui/material";
import { DataTable, Page, Stats, percent, useApi } from "../../components/Page";
import QrScanner from "../../components/QrScanner";
import qrService from "../../services/qrService";
import { errorText } from "../../utils/errorText";

export function StudentHome() {
    const me = useApi("/api/v1/me");
    const dash = useApi(me.data ? `/api/v1/student/${me.data.id}/dashboard` : null);
    const d = dash.data;
    return (
        <Page role="STUDENT" title={me.data ? `Welcome, ${me.data.name}` : "Student Dashboard"}
            error={me.error || dash.error}>
            <Stats items={[
                ["Attendance", d && percent(d.attendancePercentage)],
                ["Classes", d?.totalClasses],
                ["Present", d?.presentClasses],
                ["Absent", d?.absentClasses],
                ["Trust score", d?.trustScore?.toFixed(1)],
            ]} />
        </Page>
    );
}

export function StudentAttendance() {
    const me = useApi("/api/v1/me");
    const records = useApi(me.data ? `/api/v1/attendance/student/${me.data.id}` : null);
    const { reload } = records;
    const [code, setCode] = useState("");
    const [scanning, setScanning] = useState(false);
    const [result, setResult] = useState(null);

    const submit = useCallback(async (qrCode) => {
        setScanning(false);
        try {
            const res = await qrService.validateQR({ qrCode: qrCode.trim().toUpperCase() });
            setResult({ severity: "success", text: `Marked present for ${res.data.subjectName}.` });
            setCode("");
            reload();
        } catch (e) {
            setResult({ severity: "error", text: errorText(e) });
        }
    }, [reload]);

    return (
        <Page role="STUDENT" title="My Attendance" error={me.error || records.error}>
            <Paper sx={{ p: 3, mb: 3 }}>
                <Typography variant="h6" gutterBottom>Mark attendance</Typography>
                {result && <Alert severity={result.severity} sx={{ mb: 2 }}>{result.text}</Alert>}
                <Box sx={{ display: "flex", flexWrap: "wrap", gap: 2 }}>
                    <Button variant="contained" onClick={() => { setResult(null); setScanning(!scanning); }}>
                        {scanning ? "Close camera" : "Scan QR code"}
                    </Button>
                    <TextField size="small" label="Or type the code" value={code}
                        onChange={(e) => setCode(e.target.value)} />
                    <Button variant="outlined" disabled={!code.trim()} onClick={() => submit(code)}>Submit</Button>
                </Box>
                {scanning && <QrScanner onCode={submit} />}
            </Paper>
            <DataTable rows={records.data} columns={[
                ["Date", "attendanceDate"], ["Subject", "subjectName"],
                ["Faculty", "facultyName"], ["Status", "status"],
            ]} />
        </Page>
    );
}

export function StudentProfile() {
    const me = useApi("/api/v1/me");
    const student = useApi(me.data ? `/api/v1/students/${me.data.id}` : null);
    const s = student.data;
    return (
        <Page role="STUDENT" title="My Profile" error={me.error || student.error}>
            <DataTable rows={s ? [
                ["Name", s.fullName], ["Roll number", s.rollNumber], ["Email", s.email], ["Phone", s.phoneNumber],
                ["Department", s.department], ["Year", s.year], ["Section", s.section],
            ] : null} columns={[["Field", (r) => r[0]], ["Value", (r) => r[1]]]} />
        </Page>
    );
}
