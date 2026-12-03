import { useState } from "react";
import { Box, Toolbar } from "@mui/material";

import Sidebar from "../components/Sidebar";
import Navbar from "../components/Navbar";

export default function DashboardLayout({ role, children }) {
    const [menuOpen, setMenuOpen] = useState(false); // only used on small screens

    return (
        <Box sx={{ display: "flex", minHeight: "100vh" }}>
            <Navbar role={role} onMenu={() => setMenuOpen(true)} />
            <Sidebar role={role} open={menuOpen} onClose={() => setMenuOpen(false)} />
            <Box component="main" sx={{ flexGrow: 1, minWidth: 0, p: { xs: 2, md: 4 } }}>
                <Toolbar />
                {children}
            </Box>
        </Box>
    );
}
