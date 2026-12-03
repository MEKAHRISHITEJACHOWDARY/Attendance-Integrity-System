import { createTheme } from "@mui/material/styles";

const border = "1px solid #e4e7ee";

// One place for colours, fonts and component styles, so every page matches.
export default createTheme({
    palette: {
        primary: { main: "#2563eb", dark: "#1d4ed8" },
        sidebar: { main: "#1e293b", light: "#334155", text: "#cbd5e1" },
        success: { main: "#2e7d32" },
        error: { main: "#c62828" },
        background: { default: "#f4f6fb", paper: "#ffffff" },
        text: { primary: "#1c2333", secondary: "#5d667a" },
        divider: "#e4e7ee",
    },
    shape: { borderRadius: 10 },
    typography: {
        fontFamily: '"Inter", "Segoe UI", Roboto, Arial, sans-serif',
        h4: { fontSize: "1.75rem", fontWeight: 700 },
        h5: { fontWeight: 700 },
        h6: { fontWeight: 600 },
        button: { textTransform: "none", fontWeight: 600 },
    },
    components: {
        MuiButton: { defaultProps: { disableElevation: true } },
        MuiPaper: {
            styleOverrides: {
                outlined: { borderColor: "#e4e7ee" },
                // Cards and tables get a light border; dialogs and menus keep their shadow.
                elevation1: { border, boxShadow: "0 1px 3px rgba(28, 35, 51, 0.06)" },
            },
        },
        MuiTableCell: {
            styleOverrides: {
                head: { backgroundColor: "#f8f9fd", color: "#5d667a", fontWeight: 600 },
            },
        },
        MuiTableRow: {
            styleOverrides: { root: { "&:last-child td": { borderBottom: 0 } } },
        },
    },
});
