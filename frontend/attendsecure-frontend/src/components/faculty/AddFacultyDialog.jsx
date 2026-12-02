import { useState } from "react";
import {
  Dialog,
  DialogTitle,
  DialogContent,
  DialogActions,
  Button,
  TextField,
  Grid,
} from "@mui/material";

import facultyService from "../../services/facultyService";

export default function AddFacultyDialog({
  open,
  onClose,
  onFacultyAdded,
}) {
  const [faculty, setFaculty] = useState({
    fullName: "",
    email: "",
    password: "",
    employeeId: "",
    department: "",
    designation: "",
    phoneNumber: "",
  });

  const handleChange = (e) => {
    setFaculty({
      ...faculty,
      [e.target.name]: e.target.value,
    });
  };

  const handleSave = async () => {

    console.log("==================================");
    console.log("SAVE BUTTON CLICKED");
    console.log("Faculty Object:");
    console.log(faculty);

    try {

        console.log("Sending POST request...");

        const response = await facultyService.createFaculty(faculty);

        console.log("POST SUCCESS");
        console.log(response);

        onFacultyAdded();

        onClose();

        setFaculty({
            fullName: "",
            email: "",
            password: "",
            employeeId: "",
            department: "",
            designation: "",
            phoneNumber: "",
        });

    }
    catch (err) {

        console.log("POST FAILED");

        console.log(err);

        console.log("Status:");
        console.log(err.response?.status);

        console.log("Response:");

        console.log(err.response?.data);

        console.log("Message:");

        console.log(err.message);

        alert("Unable to add faculty");

    }

};

  return (
    <Dialog
      open={open}
      onClose={onClose}
      fullWidth
      maxWidth="md"
    >
      <DialogTitle>Add Faculty</DialogTitle>

      <DialogContent>

        <Grid container spacing={2} sx={{ mt: 1 }}>

          <Grid size={12}>
            <TextField
              fullWidth
              label="Full Name"
              name="fullName"
              value={faculty.fullName}
              onChange={handleChange}
            />
          </Grid>

          <Grid size={6}>
            <TextField
              fullWidth
              label="Email"
              name="email"
              value={faculty.email}
              onChange={handleChange}
            />
          </Grid>

          <Grid size={6}>
            <TextField
              fullWidth
              type="password"
              label="Password"
              name="password"
              value={faculty.password}
              onChange={handleChange}
            />
          </Grid>

          <Grid size={6}>
            <TextField
              fullWidth
              label="Employee ID"
              name="employeeId"
              value={faculty.employeeId}
              onChange={handleChange}
            />
          </Grid>

          <Grid size={6}>
            <TextField
              fullWidth
              label="Department"
              name="department"
              value={faculty.department}
              onChange={handleChange}
            />
          </Grid>

          <Grid size={6}>
            <TextField
              fullWidth
              label="Designation"
              name="designation"
              value={faculty.designation}
              onChange={handleChange}
            />
          </Grid>

          <Grid size={6}>
            <TextField
              fullWidth
              label="Phone Number"
              name="phoneNumber"
              value={faculty.phoneNumber}
              onChange={handleChange}
            />
          </Grid>

        </Grid>

      </DialogContent>

      <DialogActions>
        <Button onClick={onClose}>
          Cancel
        </Button>

<Button
    variant="contained"
    onClick={() => {

        console.log("SAVE BUTTON PRESSED");

        handleSave();

    }}
>
    Save
</Button>
      </DialogActions>
    </Dialog>
  );
}