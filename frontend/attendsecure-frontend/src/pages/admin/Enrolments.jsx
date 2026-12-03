import { useState } from "react";
import { Alert, Checkbox, MenuItem, TextField } from "@mui/material";
import { DataTable, Page, useApi } from "../../components/Page";
import api from "../../services/axiosConfig";
import { errorText } from "../../utils/errorText";

export default function Enrolments() {
    const subjects = useApi("/api/v1/subjects");
    const students = useApi("/api/v1/students");
    const [subjectId, setSubjectId] = useState("");
    const enrolled = useApi(subjectId ? `/api/v1/subjects/${subjectId}/students` : null);
    const [error, setError] = useState("");
    const [busy, setBusy] = useState(false);

    const ids = new Set((enrolled.data ?? []).map((s) => s.studentId));

    const toggle = async (studentId) => {
        setBusy(true);
        setError("");
        try {
            const url = `/api/v1/subjects/${subjectId}/students/${studentId}`;
            await (ids.has(studentId) ? api.delete(url) : api.post(url));
        } catch (e) {
            setError(errorText(e));
        }
        enrolled.reload();
        setBusy(false);
    };

    return (
        <Page role="ADMIN" title="Subject Enrolment"
            error={error || subjects.error || students.error || enrolled.error}>
            <TextField select label="Subject" value={subjectId} sx={{ minWidth: 320, mb: 3 }}
                onChange={(e) => setSubjectId(e.target.value)}>
                {(subjects.data ?? []).map((s) => (
                    <MenuItem key={s.subjectId} value={s.subjectId}>{s.subjectCode} - {s.subjectName}</MenuItem>
                ))}
            </TextField>
            {!subjectId && <Alert severity="info">Choose a subject, then tick the students who take it.</Alert>}
            {subjectId && enrolled.data && (
                <DataTable rows={students.data} columns={[
                    ["Enrolled", (s) => (
                        <Checkbox checked={ids.has(s.studentId)} disabled={busy} onChange={() => toggle(s.studentId)}
                            slotProps={{ input: { "aria-label": `Enrolled: ${s.fullName}` } }} />
                    )],
                    ["Roll number", "rollNumber"], ["Name", "fullName"], ["Department", "department"], ["Year", "year"],
                ]} />
            )}
        </Page>
    );
}
