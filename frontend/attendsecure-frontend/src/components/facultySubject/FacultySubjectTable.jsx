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
                            Department
                        </TableCell>

                        <TableCell>
                            Action
                        </TableCell>

                    </TableRow>

                </TableHead>



                <TableBody>


                    {
                        assignments.map((item) => (


                            <TableRow key={item.id}>


                                <TableCell>

                                    {item.faculty.fullName}

                                </TableCell>


                                <TableCell>

                                    {item.subject.subjectName}

                                </TableCell>


                                <TableCell>

                                    {item.subject.department}

                                </TableCell>



                                <TableCell>

                                    <Button

                                        color="error"

                                        onClick={() => onDelete(item.id)}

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