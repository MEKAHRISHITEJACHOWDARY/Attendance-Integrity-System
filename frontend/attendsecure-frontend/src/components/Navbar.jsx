import { useEffect, useState } from "react";
import { AppBar, Avatar, Box, IconButton, Toolbar, Typography } from "@mui/material";
import { Menu } from "@mui/icons-material";
import api from "../services/axiosConfig";
import { drawerWidth } from "../utils/layout";

const roleNames = { ADMIN: "Administrator", FACULTY: "Faculty", STUDENT: "Student" };

export default function Navbar({ role, onMenu }) {
    const [me, setMe] = useState(null);

    useEffect(() => {
        // The bar still works with just the role if this fails.
        api.get("/api/v1/me").then((res) => setMe(res.data)).catch(() => {});
    }, []);

    const name = me?.name || me?.email || roleNames[role];

    return (
        <AppBar position="fixed" elevation={0} color="inherit"
            sx={{
                width: { md: `calc(100% - ${drawerWidth}px)` },
                borderBottom: "1px solid",
                borderColor: "divider",
            }}>
            <Toolbar sx={{ gap: 1.5 }}>
                <IconButton aria-label="Open menu" onClick={onMenu} sx={{ display: { md: "none" } }}>
                    <Menu />
                </IconButton>
                <Box sx={{ flexGrow: 1 }} />
                <Box sx={{ textAlign: "right", minWidth: 0 }}>
                    <Typography variant="body2" noWrap sx={{ fontWeight: 600 }}>{name}</Typography>
                    <Typography variant="caption" color="text.secondary">{roleNames[role]}</Typography>
                </Box>
                <Avatar sx={{ bgcolor: "primary.main" }}>{name.charAt(0).toUpperCase()}</Avatar>
            </Toolbar>
        </AppBar>
    );
}
