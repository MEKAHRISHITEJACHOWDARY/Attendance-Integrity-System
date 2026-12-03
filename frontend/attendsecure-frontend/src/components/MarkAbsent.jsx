import { useState } from "react";
import { Alert, Button, Checkbox, Typography } from "@mui/material";
import { DataTable, useApi } from "./Page";
import api from "../services/axiosConfig";
import { errorText } from "../utils/errorText";

// Local calendar date as yyyy-mm-dd (toISOString would give the UTC date).
const today = () => new Date().toLocaleDateString("en-CA");

export default function MarkAbsent({ facultyId, subjectId, records, onSaved }) {
    const students = useApi(`/api/v1/subjects/${subjectId}/students`);
    const [picked, setPicked] = useState([]);
    const [message, setMessage] = useState(null);
    const [saving, setSaving] = useState(false);

    const marked = new Set(records.filter((r) => r.attendanceDate === today()).map((r) => r.studentId));
    const unmarked = students.data?.filter((s) => !marked.has(s.studentId));
    const chosen = picked.filter((id) => !marked.has(id));

    const toggle = (id) => setPicked((p) => (p.includes(id) ? p.filter((x) => x !== id) : [...p, id]));

    const save = async () => {
        if (!window.confirm(`Mark ${chosen.length} student(s) absent for today?`)) return;
        setSaving(true);
        try {
            for (const studentId of chosen) {
                await api.post("/api/v1/attendance", {
                    studentId, subjectId, facultyId, attendanceDate: today(),
                    status: "ABSENT", remarks: "Marked absent by faculty",
                });
            }
            setMessage({ severity: "success", text: "Saved." });
            setPicked([]);
        } catch (e) {
            setMessage({ severity: "error", text: errorText(e) });
        }
        setSaving(false);
        onSaved();
    };

    return (
        <>
            <Typography variant="h6" gutterBottom>Not marked today</Typography>
            {students.error && <Alert severity="error">{students.error}</Alert>}
            {message && <Alert severity={message.severity} sx={{ mb: 2 }}>{message.text}</Alert>}
            <DataTable rows={unmarked} empty={students.data?.length ? "Everyone is marked for today." : "No students enrolled. Ask the admin."} columns={[
                ["Absent", (s) => (
                    <Checkbox checked={picked.includes(s.studentId)} onChange={() => toggle(s.studentId)}
                        slotProps={{ input: { "aria-label": `Absent: ${s.fullName}` } }} />
                )],
                ["Roll number", "rollNumber"], ["Name", "fullName"], ["Department", "department"], ["Year", "year"],
            ]} />
            <Button variant="outlined" sx={{ mb: 3 }} disabled={!chosen.length || saving} onClick={save}>
                Mark selected absent
            </Button>
        </>
    );
}
