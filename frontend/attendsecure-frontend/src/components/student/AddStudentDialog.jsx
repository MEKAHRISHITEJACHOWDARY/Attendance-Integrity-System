import { useState } from "react";

import {
    Dialog,
    DialogTitle,
    DialogContent,
    DialogActions,
    Button,
    TextField,
    Grid
} from "@mui/material";

import studentService from "../../services/studentService";

export default function AddStudentDialog({
    open,
    onClose,
    onStudentAdded
}) {

    const [student, setStudent] = useState({
        fullName: "",
        email: "",
        password: "",
        rollNumber: "",
        department: "",
        year: "",
        section: "",
        phoneNumber: ""
    });

    const handleChange = (e) => {

        setStudent({
            ...student,
            [e.target.name]: e.target.value
        });

    };

    const handleSave = async () => {

        try {

            await studentService.createStudent(student);

            onStudentAdded();

            onClose();

            setStudent({
                fullName: "",
                email: "",
                password: "",
                rollNumber: "",
                department: "",
                year: "",
                section: "",
                phoneNumber: ""
            });

        }
        catch (error) {

            console.error(error);
            alert("Unable to add student");

        }

    };

    return (

        <Dialog
            open={open}
            onClose={onClose}
            maxWidth="sm"
            fullWidth
        >

            <DialogTitle>
                Add Student
            </DialogTitle>

            <DialogContent>

                <Grid container spacing={2} sx={{ mt: 1 }}>

                    <Grid size={12}>
                        <TextField
                            fullWidth
                            label="Full Name"
                            name="fullName"
                            value={student.fullName}
                            onChange={handleChange}
                        />
                    </Grid>

                    <Grid size={6}>
                        <TextField
                            fullWidth
                            label="Email"
                            name="email"
                            value={student.email}
                            onChange={handleChange}
                        />
                    </Grid>

                    <Grid size={6}>
                        <TextField
                            fullWidth
                            label="Password"
                            name="password"
                            type="password"
                            value={student.password}
                            onChange={handleChange}
                        />
                    </Grid>

                    <Grid size={6}>
                        <TextField
                            fullWidth
                            label="Roll Number"
                            name="rollNumber"
                            value={student.rollNumber}
                            onChange={handleChange}
                        />
                    </Grid>

                    <Grid size={6}>
                        <TextField
                            fullWidth
                            label="Department"
                            name="department"
                            value={student.department}
                            onChange={handleChange}
                        />
                    </Grid>

                    <Grid size={4}>
                        <TextField
                            fullWidth
                            label="Year"
                            name="year"
                            value={student.year}
                            onChange={handleChange}
                        />
                    </Grid>

                    <Grid size={4}>
                        <TextField
                            fullWidth
                            label="Section"
                            name="section"
                            value={student.section}
                            onChange={handleChange}
                        />
                    </Grid>

                    <Grid size={4}>
                        <TextField
                            fullWidth
                            label="Phone"
                            name="phoneNumber"
                            value={student.phoneNumber}
                            onChange={handleChange}
                        />
                    </Grid>

                </Grid>

            </DialogContent>

            <DialogActions>

                <Button
                    onClick={onClose}
                >
                    Cancel
                </Button>

                <Button
                    variant="contained"
                    onClick={handleSave}
                >
                    Save
                </Button>

            </DialogActions>

        </Dialog>

    );

}