import React,{useEffect,useState} from "react";

import {
Dialog,
DialogTitle,
DialogContent,
Button,
Select,
MenuItem
}
from "@mui/material";


import facultyService from "../../services/facultyService";
import subjectService from "../../services/subjectService";
import facultySubjectService from "../../services/facultySubjectService";

function AssignFacultySubjectDialog({open,close}){


const [faculty,setFaculty]=useState([]);

const [subjects,setSubjects]=useState([]);

const [facultyId,setFacultyId]=useState("");

const [subjectId,setSubjectId]=useState("");

useEffect(()=>{

facultyService.getAllFaculty().then(res => setFaculty(res.data));

subjectService.getAllSubjects().then(res=>setSubjects(res.data));

},[]);

const save = async()=>{

    try{

        await facultySubjectService.assignSubject({

            facultyId,
            subjectId

        });

        alert("Assigned Successfully");

        close();

    }
    catch(error){

        console.error(error);

        alert("Assignment Failed");

    }

};

return(

<Dialog open={open}>

<DialogTitle>
Assign Subject To Faculty
</DialogTitle>


<DialogContent>


<Select
fullWidth
value={facultyId}
onChange={(e)=>setFacultyId(e.target.value)}
>


{
faculty.map(f=>(

<MenuItem
key={f.facultyId}
value={f.facultyId}
>

{f.fullName}

</MenuItem>

))
}


</Select>

<Select
fullWidth
value={subjectId}
onChange={(e)=>setSubjectId(e.target.value)}
>


{
subjects.map(s=>(

<MenuItem
key={s.subjectId}
value={s.subjectId}
>

{s.subjectName}

</MenuItem>

))
}


</Select>




<Button onClick={close}>
CANCEL
</Button>

<Button
onClick={save}
>
ASSIGN
</Button>


</DialogContent>


</Dialog>


);


}


export default AssignFacultySubjectDialog;