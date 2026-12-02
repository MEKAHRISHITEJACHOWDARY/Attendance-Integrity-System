import { useEffect, useState } from "react";

import {
    Box,
    Button,
    Typography
} from "@mui/material";
import DashboardLayout from "../../layouts/DashboardLayout";


import AddIcon from "@mui/icons-material/Add";


import AssignFacultySubjectDialog
    from "../../components/facultySubject/AssignFacultySubjectDialog";


import FacultySubjectTable
    from "../../components/facultySubject/FacultySubjectTable";


import facultySubjectService
    from "../../services/facultySubjectService";



export default function FacultySubjectManagement() {


    const [assignments, setAssignments] = useState([]);

    const [open, setOpen] = useState(false);



    const loadAssignments = async () => {


        try {


            const response =
                await facultySubjectService.getAllAssignments();


            setAssignments(response.data);


        }
        catch (error) {

            console.error(error);

        }


    };



    useEffect(() => {

        loadAssignments();

    }, []);



    const deleteAssignment = async (id) => {


        await facultySubjectService.deleteAssignment(id);

        loadAssignments();


    };




    return (

        <DashboardLayout role="ADMIN">
        <Box>


            <Box
                sx={{
                    display: "flex",
                    justifyContent: "space-between",
                    mb: 3
                }}
            >


                <Typography variant="h4">

                    Faculty Subject Assignment

                </Typography>



                <Button

                    variant="contained"

                    startIcon={<AddIcon />}

                    onClick={() => setOpen(true)}

                >

                    Assign Subject

                </Button>


            </Box>




            <FacultySubjectTable

                assignments={assignments}

                onDelete={deleteAssignment}

            />




            <AssignFacultySubjectDialog

                open={open}

                close={() => {

                    setOpen(false);

                    loadAssignments();

                }}

            />

        </Box>
        </DashboardLayout>

    );


}