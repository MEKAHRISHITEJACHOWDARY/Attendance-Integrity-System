import {
    Paper,
    Table,
    TableHead,
    TableRow,
    TableCell,
    TableBody,
    TableContainer,
    Button
} from "@mui/material";


export default function FacultySubjectTable({

    assignments,

    onDelete

}) {


    return (

        <TableContainer component={Paper}>

            <Table>


                <TableHead>

                    <TableRow>

                        <TableCell>
                            Faculty
                        </TableCell>

                        <TableCell>
                            Subject
                        </TableCell>

                        <TableCell>
                            Subject code
                        </TableCell>

                        <TableCell>
                            Action
                        </TableCell>

                    </TableRow>

                </TableHead>



                <TableBody>


                    {
                        assignments.filter((a) => a.active).map((item) => (


                            <TableRow key={item.assignmentId}>


                                <TableCell>

                                    {item.facultyName}

                                </TableCell>


                                <TableCell>

                                    {item.subjectName}

                                </TableCell>


                                <TableCell>

                                    {item.subjectCode}

                                </TableCell>



                                <TableCell>

                                    <Button

                                        color="error"

                                        onClick={() => onDelete(item.assignmentId)}

                                    >

                                        Delete

                                    </Button>

                                </TableCell>


                            </TableRow>


                        ))

                    }



                </TableBody>


            </Table>


        </TableContainer>

    );


}