import DashboardLayout from "../../layouts/DashboardLayout";
import { errorText } from "../../utils/errorText";
import { useEffect, useState } from "react";

import {
    Button,
    Box,
    Typography
} from "@mui/material";

import AddIcon from "@mui/icons-material/Add";

import FacultyTable from "../../components/faculty/FacultyTable";
import AddFacultyDialog from "../../components/faculty/AddFacultyDialog";
import EditFacultyDialog from "../../components/faculty/EditFacultyDialog";
import facultyService from "../../services/facultyService";
import DeleteFacultyDialog from "../../components/faculty/DeleteFacultyDialog";

export default function FacultyManagement() {

    const [faculties, setFaculties] = useState([]);
    const [openAdd, setOpenAdd] = useState(false);
    const [editOpen, setEditOpen] = useState(false);
    const [deleteOpen, setDeleteOpen] = useState(false);
    const [selectedFaculty, setSelectedFaculty] = useState(null);
    const loadFaculty = async () => {

        try {
            const response = await facultyService.getAllFaculty();
            setFaculties(response.data);
        }
        catch (error) {

            console.error(
                "Failed loading faculty",
                error
            );

        }

    };

    const handleDelete = (faculty) => {

        setSelectedFaculty(faculty);

        setDeleteOpen(true);

    };

    const confirmDelete = async (id) => {

        try {

            await facultyService.deleteFaculty(id);

            setDeleteOpen(false);

            loadFaculty();

        } catch (err) {

            console.error(err);

            alert(errorText(err));

        }

    };
    useEffect(() => {

        loadFaculty();

    }, []);

    const handleEdit = (faculty) => {
        setSelectedFaculty(faculty);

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
                    Faculty Management
                </Typography>


                <Button
                    variant="contained"
                    startIcon={<AddIcon />}
                    onClick={() => setOpenAdd(true)}
                >
                    Add Faculty
                </Button>


            </Box>

            <FacultyTable
                faculties={faculties}
                onEdit={handleEdit}
                onDelete={handleDelete}
            />
            <AddFacultyDialog

                open={openAdd}

                onClose={() => setOpenAdd(false)}

                onFacultyAdded={loadFaculty}

            />

            <EditFacultyDialog
                open={editOpen}
                onClose={() => setEditOpen(false)}
                faculty={selectedFaculty}
                onSuccess={loadFaculty}
            />

            <DeleteFacultyDialog
                open={deleteOpen}
                onClose={() => setDeleteOpen(false)}
                faculty={selectedFaculty}
                onDelete={confirmDelete}
            />


        </Box>


        </DashboardLayout>

    );
}