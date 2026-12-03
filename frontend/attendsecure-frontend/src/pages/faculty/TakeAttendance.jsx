import { useCallback, useEffect, useState } from "react";
import { useLocation } from "react-router-dom";
import { Alert, Box, Button, LinearProgress, MenuItem, Paper, TextField, Typography } from "@mui/material";
import { QrCode2, Stop } from "@mui/icons-material";
import { DataTable, Page, useApi } from "../../components/Page";
import { Panel, StatusChip, TrustChip, TwoColumns } from "../../components/Dashboard";
import MarkAbsent from "../../components/MarkAbsent";
import CorrectAttendance from "../../components/CorrectAttendance";
import qrService from "../../services/qrService";
import { errorText } from "../../utils/errorText";

const QR_SECONDS = 30; // matches the backend expiry

// Local calendar date as yyyy-mm-dd.
const today = () => new Date().toLocaleDateString("en-CA");

export default function TakeAttendance() {
    const me = useApi("/api/v1/me");
    const subjects = useApi("/api/v1/me/subjects");
    const [subjectId, setSubjectId] = useState(useLocation().state?.subjectId ?? "");
    const [running, setRunning] = useState(false);
    const [qr, setQr] = useState(null);
    const [left, setLeft] = useState(0);
    const [qrError, setQrError] = useState("");
    const records = useApi(subjectId ? `/api/v1/attendance/subject/${subjectId}` : null);
    const roster = useApi(subjectId ? `/api/v1/subjects/${subjectId}/students` : null);
    const students = useApi("/api/v1/students");
    const { reload } = records;
    const { reload: reloadStudents } = students;
    // Marking changes trust scores, so fetch them again whenever the records change.
    useEffect(() => { reloadStudents(); }, [records.data, reloadStudents]);
    const trust = Object.fromEntries((students.data ?? []).map((s) => [s.studentId, s.trustScore]));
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

    const todays = (records.data ?? [])
        .filter((r) => r.attendanceDate === today())
        .sort((a, b) => b.markedAt.localeCompare(a.markedAt));
    const present = todays.filter((r) => r.status === "PRESENT").length;
    const enrolled = roster.data?.length;

    return (
        <Page role="FACULTY" title="Take Attendance"
            error={me.error || subjects.error || qrError || records.error || roster.error}>
            <Box sx={{ display: "flex", flexWrap: "wrap", gap: 2, mb: 3, alignItems: "center" }}>
                <TextField select label="Subject" value={subjectId} disabled={running} sx={{ minWidth: 300 }}
                    onChange={(e) => { setSubjectId(e.target.value); setQr(null); setQrError(""); }}>
                    {(subjects.data ?? []).map((s) => (
                        <MenuItem key={s.subjectId} value={s.subjectId}>{s.subjectCode} - {s.subjectName}</MenuItem>
                    ))}
                </TextField>
                {running
                    ? <Button variant="outlined" color="error" size="large" startIcon={<Stop />} onClick={stop}>Stop session</Button>
                    : <Button variant="contained" size="large" startIcon={<QrCode2 />}
                        disabled={!subjectId || !facultyId} onClick={start}>Show QR code</Button>}
            </Box>
            {subjects.data?.length === 0 && <Alert severity="info">No subjects assigned. Ask the admin.</Alert>}
            {enrolled === 0 && <Alert severity="warning" sx={{ mb: 2 }}>No students are enrolled in this subject. Ask the admin.</Alert>}

            {subjectId && (
                <Box sx={{ mb: 3 }}>
                    <TwoColumns>
                        <Paper sx={{ p: 3, textAlign: "center" }}>
                            {qr ? (
                                <>
                                    <Box component="img" src={`data:image/png;base64,${qr.qrImage}`} alt="Attendance QR code"
                                        sx={{ width: "100%", maxWidth: 380, imageRendering: "pixelated" }} />
                                    <Typography variant="h4" sx={{ fontFamily: "monospace", mb: 2 }}>{qr.qrCode}</Typography>
                                    <LinearProgress variant="determinate" value={(left * 100) / QR_SECONDS}
                                        aria-label="Time left for this code"
                                        sx={{ height: 8, borderRadius: 4, maxWidth: 380, mx: "auto" }} />
                                    <Typography color="text.secondary" sx={{ mt: 1 }}>New code in {left} seconds</Typography>
                                </>
                            ) : (
                                <Box sx={{ py: 8, color: "text.secondary" }}>
                                    <QrCode2 sx={{ fontSize: 96, opacity: 0.35 }} />
                                    <Typography>Click Show QR code to start a session.</Typography>
                                </Box>
                            )}
                        </Paper>

                        <Panel title="Marked today">
                            <Box sx={{ p: 2.5 }} aria-live="polite">
                                <Typography variant="h4">{present}{enrolled != null && ` / ${enrolled}`}</Typography>
                                <Typography color="text.secondary" sx={{ mb: 2 }}>students present</Typography>
                                {todays.length === 0 && <Typography color="text.secondary">Nobody yet.</Typography>}
                                <Box sx={{ maxHeight: 320, overflow: "auto" }}>
                                    {todays.map((r) => (
                                        <Box key={r.attendanceId} sx={{
                                            display: "flex", justifyContent: "space-between", alignItems: "center",
                                            gap: 1, py: 1, borderTop: "1px solid", borderColor: "divider",
                                        }}>
                                            <Typography variant="body2">{r.studentName}</Typography>
                                            <Box sx={{ display: "flex", flexWrap: "wrap", justifyContent: "flex-end", gap: 0.5 }}>
                                                <TrustChip score={trust[r.studentId]} />
                                                <StatusChip status={r.status} />
                                            </Box>
                                        </Box>
                                    ))}
                                </Box>
                            </Box>
                        </Panel>
                    </TwoColumns>
                </Box>
            )}

            {subjectId && records.data && (
                <MarkAbsent key={subjectId} facultyId={facultyId} subjectId={subjectId}
                    records={records.data} onSaved={reload} />
            )}
            {subjectId && <Typography variant="h6" gutterBottom>All records</Typography>}
            {subjectId && (
                <DataTable rows={records.data} columns={[
                    ["Date", "attendanceDate"], ["Student", "studentName"],
                    ["Status", (r) => <StatusChip status={r.status} />],
                    ["Marked by", "facultyName"], ["Remarks", "remarks"],
                    ["Action", (r) => r.facultyId === facultyId
                        && <CorrectAttendance record={r} onSaved={reload} />],
                ]} />
            )}
        </Page>
    );
}
