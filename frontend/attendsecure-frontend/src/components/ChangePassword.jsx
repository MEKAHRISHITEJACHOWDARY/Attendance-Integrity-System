import { useState } from "react";
import { Alert, Button, Dialog, DialogActions, DialogContent, DialogTitle, TextField } from "@mui/material";
import api from "../services/axiosConfig";
import { errorText } from "../utils/errorText";

const empty = { currentPassword: "", newPassword: "", confirm: "" };
const fields = [
    ["currentPassword", "Current password", "current-password"],
    ["newPassword", "New password", "new-password"],
    ["confirm", "Confirm new password", "new-password"],
];

export default function ChangePassword({ open, onClose }) {
    const [form, setForm] = useState(empty);
    const [error, setError] = useState("");
    const [done, setDone] = useState(false);
    const [busy, setBusy] = useState(false);

    const close = () => { setForm(empty); setError(""); setDone(false); onClose(); };

    const save = async (event) => {
        event.preventDefault();
        setError("");
        if (form.newPassword.length < 8) return setError("New password must be at least 8 characters");
        if (form.newPassword !== form.confirm) return setError("The new passwords do not match");
        setBusy(true);
        try {
            await api.post("/api/v1/me/password", {
                currentPassword: form.currentPassword, newPassword: form.newPassword,
            });
            setForm(empty);
            setDone(true);
        } catch (e) {
            setError(errorText(e));
        }
        setBusy(false);
    };

    return (
        <Dialog open={open} onClose={close} fullWidth maxWidth="xs">
            <form onSubmit={save}>
                <DialogTitle>Change password</DialogTitle>
                <DialogContent>
                    {error && <Alert severity="error" sx={{ mb: 1 }}>{error}</Alert>}
                    {done
                        ? <Alert severity="success">Password changed. Use the new one next time you sign in.</Alert>
                        : fields.map(([name, label, autoComplete]) => (
                            <TextField key={name} type="password" label={label} autoComplete={autoComplete}
                                required fullWidth margin="dense" value={form[name]}
                                onChange={(e) => setForm({ ...form, [name]: e.target.value })} />
                        ))}
                </DialogContent>
                <DialogActions>
                    <Button onClick={close}>{done ? "Close" : "Cancel"}</Button>
                    {!done && <Button type="submit" variant="contained" disabled={busy}>Change password</Button>}
                </DialogActions>
            </form>
        </Dialog>
    );
}
