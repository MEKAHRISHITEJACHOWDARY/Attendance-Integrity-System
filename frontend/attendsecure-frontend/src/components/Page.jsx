import { useCallback, useEffect, useState } from "react";
import {
    Alert, Paper, Table, TableBody, TableCell, TableContainer, TableHead, TableRow, Typography,
} from "@mui/material";
import DashboardLayout from "../layouts/DashboardLayout";
import api from "../services/axiosConfig";
import { errorText } from "../utils/errorText";

// Loads a GET endpoint. Pass null to wait (for example until an id is known).
export function useApi(url) {
    const [state, setState] = useState({ url: null, data: null, error: "" });

    const reload = useCallback(() => {
        if (!url) return;
        api.get(url)
            .then((res) => setState({ url, data: res.data, error: "" }))
            .catch((e) => setState({ url, data: null, error: errorText(e) }));
    }, [url]);

    useEffect(() => { reload(); }, [reload]);

    // Never show data that belongs to a previous url.
    const current = state.url === url ? state : { data: null, error: "" };
    return { data: current.data, error: current.error, reload };
}

export function Page({ role, title, error, children }) {
    return (
        <DashboardLayout role={role}>
            <Typography variant="h4" fontWeight="bold" gutterBottom>{title}</Typography>
            {error && <Alert severity="error" sx={{ mb: 2 }}>{error}</Alert>}
            {children}
        </DashboardLayout>
    );
}

export function Stats({ items }) {
    return (
        <div style={{ display: "flex", flexWrap: "wrap", gap: 16, marginBottom: 24 }}>
            {items.map(([label, value]) => (
                <Paper key={label} sx={{ p: 2, minWidth: 170 }}>
                    <Typography color="text.secondary">{label}</Typography>
                    <Typography variant="h5">{value ?? "-"}</Typography>
                </Paper>
            ))}
        </div>
    );
}

// columns: [[heading, fieldName or (row) => value]]
export function DataTable({ columns, rows, empty = "No records yet." }) {
    return (
        <TableContainer component={Paper} sx={{ mb: 3 }}>
            <Table size="small">
                <TableHead>
                    <TableRow>{columns.map(([h]) => <TableCell key={h}><b>{h}</b></TableCell>)}</TableRow>
                </TableHead>
                <TableBody>
                    {(rows ?? []).map((row, i) => (
                        <TableRow key={i}>
                            {columns.map(([h, field]) => (
                                <TableCell key={h}>{typeof field === "function" ? field(row) : row[field]}</TableCell>
                            ))}
                        </TableRow>
                    ))}
                    {rows && rows.length === 0 && (
                        <TableRow><TableCell colSpan={columns.length}>{empty}</TableCell></TableRow>
                    )}
                </TableBody>
            </Table>
        </TableContainer>
    );
}

export const percent = (n) => (n == null ? "-" : `${Number(n).toFixed(1)}%`);
