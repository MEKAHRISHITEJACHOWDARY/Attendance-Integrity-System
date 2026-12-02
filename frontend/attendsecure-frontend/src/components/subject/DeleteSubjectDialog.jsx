import {

Dialog,

DialogTitle,

DialogContent,

DialogActions,

Button,

Typography

} from "@mui/material";



export default function DeleteSubjectDialog({

open,

onClose,

subject,

onDelete

}){


return(


<Dialog

open={open}

onClose={onClose}

>



<DialogTitle>

Delete Subject

</DialogTitle>




<DialogContent>


<Typography>

Are you sure you want to delete 

<b>

{" "}{subject?.subjectName}

</b>

?

</Typography>


</DialogContent>



<DialogActions>



<Button

onClick={onClose}

>

CANCEL

</Button>




<Button

color="error"

variant="contained"

onClick={()=>onDelete(subject.subjectId)}

>

DELETE

</Button>



</DialogActions>



</Dialog>


);


}