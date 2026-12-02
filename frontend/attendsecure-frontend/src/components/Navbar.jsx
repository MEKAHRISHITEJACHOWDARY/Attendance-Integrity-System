import React from "react";
import {
  AppBar,
  Toolbar,
  Typography,
  Box,
  Avatar,
  Chip,
} from "@mui/material";

export default function Navbar({ role }) {
  return (
    <AppBar
      position="fixed"
      elevation={1}
      sx={{
        width: "calc(100% - 250px)",
        ml: "250px",
        backgroundColor: "#ffffff",
        color: "#000",
      }}
    >
      <Toolbar>
        <Typography
          variant="h6"
          sx={{
            flexGrow: 1,
            fontWeight: "bold",
          }}
        >
          Attendance Integrity System
        </Typography>

        <Chip
          label={role}
          color="primary"
          sx={{ mr: 2 }}
        />

        <Avatar>
          {role.charAt(0)}
        </Avatar>
      </Toolbar>
    </AppBar>
  );
}