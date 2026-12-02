import React from "react";
import { Box, Toolbar } from "@mui/material";

import Sidebar from "../components/Sidebar";
import Navbar from "../components/Navbar";

export default function DashboardLayout({
    role,
    children
}) {

    return (

        <Box sx={{ display: "flex" }}>

            <Navbar role={role} />

            <Sidebar role={role} />

            <Box
                component="main"
                sx={{
                    flexGrow: 1,
                    p: 3,
                    bgcolor: "#f5f5f5",
                    minHeight: "100vh"
                }}
            >

                <Toolbar />

                {children}

            </Box>

        </Box>

    );

}