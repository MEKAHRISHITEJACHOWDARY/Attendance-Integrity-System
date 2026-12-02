import DashboardLayout from "../../layouts/DashboardLayout";
import { useEffect, useState } from "react";

import {
    Button,
    Box,
    Typography
} from "@mui/material";

import AddIcon from "@mui/icons-material/Add";

import StudentTable from "../../components/StudentTable";
import AddStudentDialog from "../../components/student/AddStudentDialog";

import studentService from "../../services/studentService";
import EditStudentDialog from "../../components/student/EditStudentDialog";

export default function StudentManagement() {

    const [students, setStudents] = useState([]);
    const [openAdd, setOpenAdd] = useState(false);
    const [editOpen, setEditOpen] = useState(false);
    const [selectedStudent, setSelectedStudent] = useState(null);
    const loadStudents = async () => {

        try {

            const response = await studentService.getAllStudents();

            setStudents(response.data);

        }
        catch (error) {

            console.error(
                "Failed loading students",
                error
            );

        }

    };


    useEffect(() => {

        loadStudents();

    }, []);

    const handleEdit = (student) => {

        setSelectedStudent(student);

        setEditOpen(true);

    };

    return (

        <DashboardLayout role="ADMIN">
        <Box>

            <Box
                sx={{
                    display: "flex",
                    justifyContent: "space-between",
                    alignItems: "center",
                    mb: 3
                }}
            >

                <Typography
                    variant="h4"
                >
                    Student Management
                </Typography>


                <Button
                    variant="contained"
                    startIcon={<AddIcon />}
                    onClick={() => setOpenAdd(true)}
                >
                    Add Student
                </Button>


            </Box>

            <StudentTable
                students={students}
                onEdit={handleEdit}
                refreshStudents={loadStudents}
            />

            <AddStudentDialog

                open={openAdd}

                onClose={() => setOpenAdd(false)}

                onStudentAdded={loadStudents}

            />

            <EditStudentDialog
                open={editOpen}
                onClose={() => setEditOpen(false)}
                student={selectedStudent}
                onSuccess={loadStudents}
            />
        </Box>
        </DashboardLayout>

    );
}