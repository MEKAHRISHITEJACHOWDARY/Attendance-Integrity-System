import { useState } from "react";

import {
    Dialog,
    DialogTitle,
    DialogContent,
    DialogActions,
    TextField,
    Button
} from "@mui/material";

import subjectService from "../../services/subjectService";


export default function AddSubjectDialog({

    open,

    onClose,

    onSubjectAdded

}) {


const [subject,setSubject] = useState({

    subjectCode:"",
    subjectName:"",
    department:"",
    year:"",
    semester:"",
    credits:""

});



const handleChange=(e)=>{

    setSubject({

        ...subject,

        [e.target.name]:e.target.value

    });

};




const handleSave=async()=>{


try{


await subjectService.createSubject(subject);


onSubjectAdded();


onClose();



}
catch(error){

console.error(
    "Create subject failed",
    error
);

alert("Failed creating subject");

}


};



return (

<Dialog open={open} onClose={onClose}>


<DialogTitle>

Add Subject

</DialogTitle>



<DialogContent>


<TextField

margin="dense"

fullWidth

label="Subject Code"

name="subjectCode"

value={subject.subjectCode}

onChange={handleChange}

/>



<TextField

margin="dense"

fullWidth

label="Subject Name"

name="subjectName"

value={subject.subjectName}

onChange={handleChange}

/>



<TextField

margin="dense"

fullWidth

label="Department"

name="department"

value={subject.department}

onChange={handleChange}

/>



<TextField

margin="dense"

fullWidth

label="Year"

name="year"

type="number"

value={subject.year}

onChange={handleChange}

/>



<TextField

margin="dense"

fullWidth

label="Semester"

name="semester"

type="number"

value={subject.semester}

onChange={handleChange}

/>



<TextField

margin="dense"

fullWidth

label="Credits"

name="credits"

type="number"

value={subject.credits}

onChange={handleChange}

/>



</DialogContent>




<DialogActions>


<Button onClick={onClose}>

CANCEL

</Button>



<Button

variant="contained"

onClick={handleSave}

>

SAVE

</Button>


</DialogActions>


</Dialog>

);


}