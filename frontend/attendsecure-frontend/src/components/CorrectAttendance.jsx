import { useState } from "react";
import { Alert, Button, Dialog, DialogActions, DialogContent, DialogTitle, TextField, Typography } from "@mui/material";
import api from "../services/axiosConfig";
import { errorText } from "../utils/errorText";

export default function CorrectAttendance({ record, onSaved }) {
    const [open, setOpen] = useState(false);
    const [reason, setReason] = useState("");
    const [error, setError] = useState("");
    const next = record.status === "ABSENT" ? "PRESENT" : "ABSENT";

    const close = () => { setOpen(false); setReason(""); setError(""); };

    const save = async () => {
        try {
            await api.patch(`/api/v1/attendance/${record.attendanceId}/status`, { status: next, reason });
            close();
            onSaved();
        } catch (e) {
            setError(errorText(e));
        }
    };

    return (
        <>
            <Button size="small" onClick={() => setOpen(true)}>Correct</Button>
            <Dialog open={open} onClose={close} fullWidth maxWidth="xs">
                <DialogTitle>Correct attendance</DialogTitle>
                <DialogContent>
                    {error && <Alert severity="error" sx={{ mb: 2 }}>{error}</Alert>}
                    <Typography gutterBottom>
                        {record.studentName}, {record.attendanceDate}: change {record.status} to {next}.
                    </Typography>
                    <TextField fullWidth autoFocus margin="dense" label="Reason" value={reason}
                        onChange={(e) => setReason(e.target.value.slice(0, 150))} />
                </DialogContent>
                <DialogActions>
                    <Button onClick={close}>Cancel</Button>
                    <Button variant="contained" disabled={!reason.trim()} onClick={save}>Change to {next}</Button>
                </DialogActions>
            </Dialog>
        </>
    );
}
