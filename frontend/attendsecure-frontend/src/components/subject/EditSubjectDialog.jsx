import {
    Dialog,
    DialogTitle,
    DialogContent,
    DialogActions,
    TextField,
    Button
} from "@mui/material";

import { useEffect, useState } from "react";

import subjectService from "../../services/subjectService";



export default function EditSubjectDialog({

open,

onClose,

subject,

onSuccess

}){


const [form,setForm]=useState({});



useEffect(()=>{

if(subject){

setForm(subject);

}

},[subject]);




const handleChange=(e)=>{


setForm({

...form,

[e.target.name]:e.target.value

});


};




const handleUpdate=async()=>{


try{


await subjectService.updateSubject(

subject.subjectId,

form

);


onSuccess();

onClose();


}

catch(error){

console.error(
"Update subject failed",
error
);

alert("Update failed");

}


};




return(

<Dialog open={open} onClose={onClose}>


<DialogTitle>

Edit Subject

</DialogTitle>



<DialogContent>


<TextField

margin="dense"

fullWidth

label="Subject Code"

name="subjectCode"

value={form.subjectCode || ""}

onChange={handleChange}

/>



<TextField

margin="dense"

fullWidth

label="Subject Name"

name="subjectName"

value={form.subjectName || ""}

onChange={handleChange}

/>



<TextField

margin="dense"

fullWidth

label="Department"

name="department"

value={form.department || ""}

onChange={handleChange}

/>



<TextField

margin="dense"

fullWidth

label="Year"

name="year"

value={form.year || ""}

onChange={handleChange}

/>



<TextField

margin="dense"

fullWidth

label="Semester"

name="semester"

value={form.semester || ""}

onChange={handleChange}

/>



<TextField

margin="dense"

fullWidth

label="Credits"

name="credits"

value={form.credits || ""}

onChange={handleChange}

/>



</DialogContent>



<DialogActions>


<Button onClick={onClose}>

CANCEL

</Button>



<Button

variant="contained"

onClick={handleUpdate}

>

UPDATE

</Button>


</DialogActions>



</Dialog>

);


}