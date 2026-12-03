import { useState } from "react";
import { Box, Drawer, List, ListItemButton, ListItemIcon, ListItemText, Toolbar, Typography } from "@mui/material";
import {
    AssignmentInd, BarChart, Key, Dashboard, FactCheck, Groups, HowToReg, Logout,
    MenuBook, Person, School, VerifiedUser,
} from "@mui/icons-material";
import { useLocation, useNavigate } from "react-router-dom";
import { drawerWidth } from "../utils/layout";
import ChangePassword from "./ChangePassword";

const menus = {
    ADMIN: [
        ["Dashboard", "/admin", Dashboard],
        ["Students", "/admin/students", School],
        ["Faculty", "/admin/faculty", Groups],
        ["Subjects", "/admin/subjects", MenuBook],
        ["Faculty Assignment", "/admin/faculty-subjects", AssignmentInd],
        ["Subject Enrolment", "/admin/enrolments", HowToReg],
        ["Attendance", "/admin/attendance", FactCheck],
        ["Analytics", "/admin/analytics", BarChart],
    ],
    FACULTY: [
        ["Dashboard", "/faculty", Dashboard],
        ["Attendance", "/faculty/attendance", FactCheck],
        ["Subjects", "/faculty/subjects", MenuBook],
        ["Students", "/faculty/students", School],
    ],
    STUDENT: [
        ["Dashboard", "/student", Dashboard],
        ["Attendance", "/student/attendance", FactCheck],
        ["Profile", "/student/profile", Person],
    ],
};

const itemStyle = {
    borderRadius: 2,
    mb: 0.5,
    color: "sidebar.text",
    "& .MuiListItemIcon-root": { color: "inherit", minWidth: 40 },
    "&:hover": { bgcolor: "rgba(255,255,255,0.08)" },
    "&.Mui-selected, &.Mui-selected:hover": { bgcolor: "primary.main", color: "#fff" },
};

export default function Sidebar({ role, open, onClose }) {
    const navigate = useNavigate();
    const { pathname } = useLocation();
    const [changing, setChanging] = useState(false);

    const go = (path) => { onClose(); navigate(path); };
    const logout = () => { localStorage.clear(); navigate("/"); };

    const content = (
        <Box sx={{ display: "flex", flexDirection: "column", height: "100%" }}>
            <Toolbar sx={{ gap: 1.5 }}>
                <VerifiedUser />
                <Typography variant="h6">AttendSecure</Typography>
            </Toolbar>
            <List sx={{ flexGrow: 1, px: 1.5, overflow: "auto" }}>
                {menus[role].map(([text, path, Icon]) => (
                    <ListItemButton key={path} selected={pathname === path} onClick={() => go(path)} sx={itemStyle}>
                        <ListItemIcon><Icon /></ListItemIcon>
                        <ListItemText primary={text} />
                    </ListItemButton>
                ))}
            </List>
            <List sx={{ px: 1.5 }}>
                <ListItemButton onClick={() => { onClose(); setChanging(true); }} sx={itemStyle}>
                    <ListItemIcon><Key /></ListItemIcon>
                    <ListItemText primary="Change password" />
                </ListItemButton>
                <ListItemButton onClick={logout} sx={itemStyle}>
                    <ListItemIcon><Logout /></ListItemIcon>
                    <ListItemText primary="Logout" />
                </ListItemButton>
            </List>
        </Box>
    );

    const paper = { width: drawerWidth, bgcolor: "sidebar.main", color: "#fff", border: 0 };

    return (
        <Box component="nav" sx={{ width: { md: drawerWidth }, flexShrink: { md: 0 } }}>
            <Drawer variant="temporary" open={open} onClose={onClose}
                sx={{ display: { xs: "block", md: "none" }, "& .MuiDrawer-paper": paper }}>
                {content}
            </Drawer>
            <Drawer variant="permanent"
                sx={{ display: { xs: "none", md: "block" }, "& .MuiDrawer-paper": paper }}>
                {content}
            </Drawer>
            <ChangePassword open={changing} onClose={() => setChanging(false)} />
        </Box>
    );
}
