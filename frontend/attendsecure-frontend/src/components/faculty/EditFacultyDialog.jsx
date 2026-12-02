import { useEffect, useState } from "react";
import {
  Dialog,
  DialogTitle,
  DialogContent,
  DialogActions,
  Button,
  Grid,
  TextField,
} from "@mui/material";

import facultyService from "../../services/facultyService";

export default function EditFacultyDialog({
  open,
  onClose,
  faculty,
  onSuccess,
}) {
  const [form, setForm] = useState({
    fullName: "",
    email: "",
    employeeId: "",
    department: "",
    designation: "",
    phoneNumber: "",
  });

  useEffect(() => {
    if (faculty) {
      setForm({
        fullName: faculty.fullName || "",
        email: faculty.email || "",
        employeeId: faculty.employeeId || "",
        department: faculty.department || "",
        designation: faculty.designation || "",
        phoneNumber: faculty.phoneNumber || "",
      });
    }
  }, [faculty]);

  const handleChange = (e) => {
    setForm({
      ...form,
      [e.target.name]: e.target.value,
    });
  };

  const handleSave = async () => {
    try {
      console.log("Updating Faculty:", form);

      await facultyService.updateFaculty(faculty.facultyId, form);

      console.log("Faculty Updated");

      onSuccess();
      onClose();
    } catch (err) {
      console.error(err);
      alert("Update Failed");
    }
  };

  return (
    <Dialog
      open={open}
      onClose={onClose}
      maxWidth="md"
      fullWidth
    >
      <DialogTitle>Edit Faculty</DialogTitle>

      <DialogContent>
        <Grid container spacing={2} sx={{ mt: 1 }}>
          <Grid size={6}>
            <TextField
              fullWidth
              label="Full Name"
              name="fullName"
              value={form.fullName}
              onChange={handleChange}
            />
          </Grid>

          <Grid size={6}>
            <TextField
              fullWidth
              label="Email"
              name="email"
              value={form.email}
              onChange={handleChange}
            />
          </Grid>

          <Grid size={6}>
            <TextField
              fullWidth
              label="Employee ID"
              name="employeeId"
              value={form.employeeId}
              onChange={handleChange}
            />
          </Grid>

          <Grid size={6}>
            <TextField
              fullWidth
              label="Department"
              name="department"
              value={form.department}
              onChange={handleChange}
            />
          </Grid>

          <Grid size={6}>
            <TextField
              fullWidth
              label="Designation"
              name="designation"
              value={form.designation}
              onChange={handleChange}
            />
          </Grid>

          <Grid size={6}>
            <TextField
              fullWidth
              label="Phone Number"
              name="phoneNumber"
              value={form.phoneNumber}
              onChange={handleChange}
            />
          </Grid>
        </Grid>
      </DialogContent>

      <DialogActions>
        <Button onClick={onClose}>Cancel</Button>

        <Button
          variant="contained"
          onClick={handleSave}
        >
          Update
        </Button>
      </DialogActions>
    </Dialog>
  );
}