import { Alert, Box, Button, Chip, LinearProgress, Paper, Typography } from "@mui/material";
import { useNavigate } from "react-router-dom";
import DashboardLayout from "../layouts/DashboardLayout";

export function DashboardPage({ role, name, subtitle, action, error, children }) {
    const navigate = useNavigate();
    const today = new Date().toLocaleDateString("en-GB", { weekday: "long", day: "numeric", month: "long", year: "numeric" });
    return (
        <DashboardLayout role={role}>
            <Box sx={{ display: "flex", flexWrap: "wrap", justifyContent: "space-between", alignItems: "center", gap: 2, mb: 3 }}>
                <Box>
                    <Typography variant="h4" component="h1">{name ? `Welcome, ${name}` : "Welcome"}</Typography>
                    <Typography color="text.secondary">{today} • {subtitle}</Typography>
                </Box>
                {action && <Button variant="contained" size="large" startIcon={action.icon} onClick={() => navigate(action.to)}>{action.label}</Button>}
            </Box>
            {error && <Alert severity="error" sx={{ mb: 2 }}>{error}</Alert>}
            {children}
        </DashboardLayout>
    );
}

// items: [{ label, value, icon, color, note }]  color is a theme palette name.
export function StatCards({ items }) {
    return (
        <Box sx={{ display: "grid", gap: 2, mb: 3, gridTemplateColumns: "repeat(auto-fit, minmax(200px, 1fr))" }}>
            {items.map(({ label, value, icon, color = "primary", note }) => (
                <Paper key={label} sx={(theme) => ({ p: 2.5, borderTop: `3px solid ${theme.palette[color].main}` })}>
                    <Box sx={{ display: "flex", justifyContent: "space-between", alignItems: "flex-start", gap: 1 }}>
                        <Typography color="text.secondary">{label}</Typography>
                        <Box sx={{ color: `${color}.main`, display: "flex" }}>{icon}</Box>
                    </Box>
                    <Typography sx={{ fontSize: "2.25rem", fontWeight: 700, lineHeight: 1.3 }}>{value ?? "-"}</Typography>
                    {note && <Typography variant="body2" color="text.secondary">{note}</Typography>}
                </Paper>
            ))}
        </Box>
    );
}

export function Panel({ title, children }) {
    return (
        <Paper sx={{ minWidth: 0, overflow: "hidden" }}>
            <Typography variant="h6" sx={{ px: 2.5, py: 2, borderBottom: "1px solid", borderColor: "divider" }}>{title}</Typography>
            {children}
        </Paper>
    );
}

// A wide main panel with a narrow one beside it; they stack on small screens.
export function TwoColumns({ children }) {
    return (
        <Box sx={{ display: "grid", gap: 2, alignItems: "start", gridTemplateColumns: { xs: "1fr", lg: "2fr 1fr" } }}>
            {children}
        </Box>
    );
}

export function CodeChip({ code }) {
    return <Chip label={code} size="small" variant="outlined" color="primary" />;
}

export function StatusChip({ status }) {
    return <Chip label={status === "PRESENT" ? "Present" : "Absent"} size="small"
        color={status === "PRESENT" ? "success" : "error"} variant="outlined" />;
}

export function TrustChip({ score }) {
    if (score == null) return null;
    const [label, color] = score >= 80 ? ["Good", "success"] : score >= 50 ? ["Average", "warning"] : ["Low", "error"];
    return <Chip label={`${Number(score).toFixed(1)} ${label}`} size="small" color={color} variant="outlined"
        title="Trust score" />;
}

export function AttendanceBar({ present, total }) {
    if (!total) return <Typography variant="body2" color="text.secondary">No records yet</Typography>;
    const value = (present * 100) / total;
    return (
        <Box sx={{ minWidth: 110 }}>
            <Typography variant="body2">{Math.round(value)}% ({present}/{total})</Typography>
            <LinearProgress variant="determinate" value={value} color={value < 75 ? "error" : "success"}
                aria-label="Attendance percentage" sx={{ height: 5, borderRadius: 3 }} />
        </Box>
    );
}

// Newest records first. text(record) gives the sentence shown for each one.
export function RecentActivity({ records, text }) {
    const recent = [...(records ?? [])].sort((a, b) => b.markedAt.localeCompare(a.markedAt)).slice(0, 6);
    return (
        <Panel title="Recent activity">
            <Box sx={{ p: 2.5 }}>
                {records && recent.length === 0 && <Typography color="text.secondary">No attendance yet.</Typography>}
                {recent.map((r) => (
                    <Box key={r.attendanceId} sx={{ display: "flex", gap: 1.5, mb: 2, "&:last-child": { mb: 0 } }}>
                        <Box sx={{ width: 10, height: 10, mt: "6px", borderRadius: "50%", flexShrink: 0, bgcolor: r.status === "PRESENT" ? "success.main" : "error.main" }} />
                        <Box>
                            <Typography variant="body2">{text(r)}</Typography>
                            <Typography variant="caption" color="text.secondary">
                                {new Date(r.markedAt).toLocaleString("en-GB", { day: "numeric", month: "short", hour: "2-digit", minute: "2-digit" })}
                            </Typography>
                        </Box>
                    </Box>
                ))}
            </Box>
        </Panel>
    );
}
