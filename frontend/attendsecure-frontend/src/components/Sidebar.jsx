import React from "react";
import {
  Drawer,
  Toolbar,
  List,
  ListItemButton,
  ListItemIcon,
  ListItemText,
  Divider,
  Typography,
  Box,
} from "@mui/material";

import {
  Dashboard,
  School,
  Person,
  MenuBook,
  FactCheck,
  BarChart,
  Logout,
} from "@mui/icons-material";

import { useNavigate, useLocation } from "react-router-dom";

const drawerWidth = 250;

export default function Sidebar({ role }) {
  const navigate = useNavigate();
  const location = useLocation();

  const logout = () => {
    localStorage.clear();
    navigate("/");
  };

  const adminMenu = [
    {
      text: "Dashboard",
      icon: <Dashboard />,
      path: "/admin",
    },
    {
      text: "Students",
      icon: <School />,
      path: "/admin/students",
    },
    {
      text: "Faculty",
      icon: <Person />,
      path: "/admin/faculty",
    },
    {
      text: "Subjects",
      icon: <MenuBook />,
      path: "/admin/subjects",
    },
    {
      text: "Faculty Subject Assignment",
      icon: <MenuBook />,
      path: "/admin/faculty-subjects",
    },
    {
      text: "Subject Enrolment",
      icon: <School />,
      path: "/admin/enrolments",
    },
    {
      text: "Attendance",
      icon: <FactCheck />,
      path: "/admin/attendance",
    },
    {
      text: "Analytics",
      icon: <BarChart />,
      path: "/admin/analytics",
    },
  ];

  const facultyMenu = [
    {
      text: "Dashboard",
      icon: <Dashboard />,
      path: "/faculty",
    },
    {
      text: "Attendance",
      icon: <FactCheck />,
      path: "/faculty/attendance",
    },
    {
      text: "Subjects",
      icon: <MenuBook />,
      path: "/faculty/subjects",
    },
    {
      text: "Students",
      icon: <School />,
      path: "/faculty/students",
    },
  ];

  const studentMenu = [
    {
      text: "Dashboard",
      icon: <Dashboard />,
      path: "/student",
    },
    {
      text: "Attendance",
      icon: <FactCheck />,
      path: "/student/attendance",
    },
    {
      text: "Profile",
      icon: <Person />,
      path: "/student/profile",
    },
  ];

  const menu =
    role === "ADMIN"
      ? adminMenu
      : role === "FACULTY"
      ? facultyMenu
      : studentMenu;

  return (
    <Drawer
      variant="permanent"
      sx={{
        width: drawerWidth,
        flexShrink: 0,
        "& .MuiDrawer-paper": {
          width: drawerWidth,
          boxSizing: "border-box",
        },
      }}
    >
      <Toolbar>
        <Typography variant="h6" fontWeight="bold">
          AttendSecure
        </Typography>
      </Toolbar>

      <Divider />

      <Box sx={{ overflow: "auto", flexGrow: 1 }}>
        <List>
          {menu.map((item) => (
            <ListItemButton
              key={item.text}
              selected={location.pathname === item.path}
              onClick={() => navigate(item.path)}
            >
              <ListItemIcon>{item.icon}</ListItemIcon>

              <ListItemText primary={item.text} />
            </ListItemButton>
          ))}
        </List>
      </Box>

      <Divider />

      <List>
        <ListItemButton onClick={logout}>
          <ListItemIcon>
            <Logout color="error" />
          </ListItemIcon>

          <ListItemText primary="Logout" />
        </ListItemButton>
      </List>
    </Drawer>
  );
}