import {
    Dialog,
    DialogTitle,
    DialogContent,
    DialogActions,
    Button,
    TextField,
    Stack
} from "@mui/material";

import { useState, useEffect } from "react";
import studentService from "../../services/studentService";

export default function EditStudentDialog({
    open,
    onClose,
    student,
    onSuccess
}) {

    const [form, setForm] = useState({
        fullName: "",
        email: "",
        department: "",
        rollNumber: "",
        year: "",
        section: "",
        phoneNumber: ""
    });

    useEffect(() => {

        if(student){

            setForm({

                fullName: student.fullName || "",
                email: student.email || "",
                department: student.department || "",
                rollNumber: student.rollNumber || "",
                year: student.year || "",
                section: student.section || "",
                phoneNumber: student.phoneNumber || ""

            });

        }

    }, [student]);

    const handleChange = (e)=>{

        setForm({
            ...form,
            [e.target.name]:e.target.value
        });

    };

    const handleSubmit = async()=>{

        try{

            await studentService.updateStudent(student.studentId, form);

            onSuccess();

            onClose();

        }catch(error){

            console.log(error);

            alert("Unable to update student");

        }

    };

    return(

        <Dialog
            open={open}
            onClose={onClose}
            fullWidth
            maxWidth="sm"
        >

            <DialogTitle>Edit Student</DialogTitle>

            <DialogContent>

                <Stack spacing={2} mt={1}>

                    <TextField
                        label="Full Name"
                        name="fullName"
                        value={form.fullName}
                        onChange={handleChange}
                    />

                    <TextField
                        label="Email"
                        name="email"
                        value={form.email}
                        onChange={handleChange}
                    />

                    <TextField
                        label="Department"
                        name="department"
                        value={form.department}
                        onChange={handleChange}
                    />

                    <TextField
                        label="Roll Number"
                        name="rollNumber"
                        value={form.rollNumber}
                        onChange={handleChange}
                    />

                    <TextField
                        label="Year"
                        name="year"
                        value={form.year}
                        onChange={handleChange}
                    />

                    <TextField
                        label="Section"
                        name="section"
                        value={form.section}
                        onChange={handleChange}
                    />

                    <TextField
                        label="Phone Number"
                        name="phoneNumber"
                        value={form.phoneNumber}
                        onChange={handleChange}
                    />

                </Stack>

            </DialogContent>

            <DialogActions>

                <Button onClick={onClose}>
                    Cancel
                </Button>

                <Button
                    variant="contained"
                    onClick={handleSubmit}
                >
                    Update
                </Button>

            </DialogActions>

        </Dialog>

    );

}