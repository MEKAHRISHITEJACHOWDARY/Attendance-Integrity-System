import DashboardLayout from "../../layouts/DashboardLayout";
import { errorText } from "../../utils/errorText";
import { useEffect, useState } from "react";

import {
    Button,
    Box,
    Typography
} from "@mui/material";

import AddIcon from "@mui/icons-material/Add";

import SubjectTable from "../../components/subject/SubjectTable";

import AddSubjectDialog from "../../components/subject/AddSubjectDialog";
import EditSubjectDialog from "../../components/subject/EditSubjectDialog";
import DeleteSubjectDialog from "../../components/subject/DeleteSubjectDialog";

import subjectService from "../../services/subjectService";


export default function SubjectManagement() {


    const [subjects, setSubjects] = useState([]);

    const [openAdd, setOpenAdd] = useState(false);

    const [editOpen, setEditOpen] = useState(false);

    const [deleteOpen, setDeleteOpen] = useState(false);

    const [selectedSubject, setSelectedSubject] = useState(null);



    const loadSubjects = async () => {

        try {

            const response =
                await subjectService.getAllSubjects();

            setSubjects(response.data);

        }
        catch(error){

            console.error(
                "Failed loading subjects",
                error
            );

        }

    };



    useEffect(()=>{

        loadSubjects();

    },[]);



    const handleEdit = (subject)=>{

        setSelectedSubject(subject);

        setEditOpen(true);

    };



    const handleDelete = (subject)=>{

        setSelectedSubject(subject);

        setDeleteOpen(true);

    };



    const confirmDelete = async(id)=>{


        try{


            await subjectService.deleteSubject(id);


            setDeleteOpen(false);


            loadSubjects();


        }
        catch(error){

            console.error(error);

            alert(errorText(error));

        }

    };



    return (

        <DashboardLayout role="ADMIN">
        <Box>


            <Box
                sx={{
                    display:"flex",
                    justifyContent:"space-between",
                    alignItems:"center",
                    mb:3
                }}
            >


                <Typography variant="h4">

                    Subject Management

                </Typography>



                <Button

                    variant="contained"

                    startIcon={<AddIcon />}

                    onClick={()=>setOpenAdd(true)}

                >

                    Add Subject

                </Button>


            </Box>



            <SubjectTable

                subjects={subjects}

                onEdit={handleEdit}

                onDelete={handleDelete}

            />



            <AddSubjectDialog

                open={openAdd}

                onClose={()=>setOpenAdd(false)}

                onSubjectAdded={loadSubjects}

            />



            <EditSubjectDialog

                open={editOpen}

                onClose={()=>setEditOpen(false)}

                subject={selectedSubject}

                onSuccess={loadSubjects}

            />



            <DeleteSubjectDialog

                open={deleteOpen}

                onClose={()=>setDeleteOpen(false)}

                subject={selectedSubject}

                onDelete={confirmDelete}

            />


        </Box>


        </DashboardLayout>

    );

}