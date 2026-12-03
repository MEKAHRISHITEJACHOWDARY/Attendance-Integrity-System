import { useState } from "react";
import axios from "axios";
import { useNavigate } from "react-router-dom";
import {
    Alert, Box, Button, CircularProgress, IconButton, InputAdornment, Paper, TextField, Typography,
} from "@mui/material";
import { QrCode2, VerifiedUser, Visibility, VisibilityOff } from "@mui/icons-material";
import { errorText } from "../utils/errorText";

const homes = { ADMIN: "/admin", FACULTY: "/faculty", STUDENT: "/student" };

function Login() {
    const [email, setEmail] = useState("");
    const [password, setPassword] = useState("");
    const [show, setShow] = useState(false);
    const [busy, setBusy] = useState(false);
    const [error, setError] = useState("");
    const navigate = useNavigate();

    // A real form, so pressing Enter signs in.
    const handleLogin = async (event) => {
        event.preventDefault();
        setError("");
        setBusy(true);
        try {
            const { data } = await axios.post("http://localhost:8080/api/v1/auth/login", { email, password });
            localStorage.setItem("token", data.token);
            localStorage.setItem("role", data.role);
            navigate(homes[data.role]);
        } catch (e) {
            setError(errorText(e));
            setBusy(false);
        }
    };

    return (
        <Box sx={{ minHeight: "100vh", display: "grid", gridTemplateColumns: { xs: "1fr", md: "1fr 1fr" } }}>
            <Box sx={{
                display: { xs: "none", md: "flex" }, flexDirection: "column", justifyContent: "center",
                gap: 2, p: 8, color: "#fff", background: "linear-gradient(145deg, #0f172a, #334155)",
            }}>
                <QrCode2 sx={{ fontSize: 72 }} />
                <Typography variant="h3" sx={{ fontWeight: 700 }}>Attendance Integrity System</Typography>
                <Typography variant="h6" sx={{ opacity: 0.85, fontWeight: 400 }}>
                    QR-based attendance for administrators, faculty and students.
                </Typography>
            </Box>

            <Box sx={{ display: "flex", alignItems: "center", justifyContent: "center", p: 2 }}>
                <Paper component="form" onSubmit={handleLogin} sx={{ p: 4, width: "100%", maxWidth: 400 }}>
                    <Box sx={{ display: "flex", alignItems: "center", gap: 1, color: "primary.main", mb: 3 }}>
                        <VerifiedUser />
                        <Typography variant="h6">AttendSecure</Typography>
                    </Box>
                    <Typography variant="h4" component="h1">Welcome back</Typography>
                    <Typography color="text.secondary" sx={{ mb: 3 }}>Sign in to continue</Typography>

                    {error && <Alert severity="error" sx={{ mb: 2 }}>{error}</Alert>}

                    <TextField label="Email address" type="email" autoComplete="username" autoFocus required
                        fullWidth margin="normal" value={email} onChange={(e) => setEmail(e.target.value)} />
                    <TextField label="Password" type={show ? "text" : "password"} autoComplete="current-password"
                        required fullWidth margin="normal" value={password}
                        onChange={(e) => setPassword(e.target.value)}
                        slotProps={{
                            input: {
                                endAdornment: (
                                    <InputAdornment position="end">
                                        <IconButton aria-label={show ? "Hide password" : "Show password"}
                                            onClick={() => setShow(!show)} edge="end">
                                            {show ? <VisibilityOff /> : <Visibility />}
                                        </IconButton>
                                    </InputAdornment>
                                ),
                            },
                        }} />

                    <Button type="submit" variant="contained" size="large" fullWidth disabled={busy} sx={{ mt: 2 }}>
                        {busy ? <CircularProgress size={26} /> : "Sign in"}
                    </Button>
                </Paper>
            </Box>
        </Box>
    );
}

export default Login;
