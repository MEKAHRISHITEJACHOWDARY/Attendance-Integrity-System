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


export default function SubjectTable({

    subjects,

    onEdit,

    onDelete

}) {


    return (

        <TableContainer component={Paper}>


            <Table>


                <TableHead>


                    <TableRow>


                        <TableCell>ID</TableCell>

                        <TableCell>Code</TableCell>

                        <TableCell>Name</TableCell>

                        <TableCell>Department</TableCell>

                        <TableCell>Year</TableCell>

                        <TableCell>Semester</TableCell>

                        <TableCell>Credits</TableCell>

                        <TableCell>Actions</TableCell>


                    </TableRow>


                </TableHead>



                <TableBody>


                    {
                        subjects.map((subject) => (


                            <TableRow key={subject.subjectId}>


                                <TableCell>
                                    {subject.subjectId}
                                </TableCell>



                                <TableCell>
                                    {subject.subjectCode}
                                </TableCell>



                                <TableCell>
                                    {subject.subjectName}
                                </TableCell>



                                <TableCell>
                                    {subject.department}
                                </TableCell>



                                <TableCell>
                                    {subject.year}
                                </TableCell>



                                <TableCell>
                                    {subject.semester}
                                </TableCell>



                                <TableCell>
                                    {subject.credits}
                                </TableCell>



                                <TableCell>


                                    <Button

                                        variant="outlined"

                                        size="small"

                                        onClick={() => onEdit(subject)}

                                    >

                                        Edit

                                    </Button>



                                    <Button

                                        color="error"

                                        size="small"

                                        sx={{ ml: 1 }}

                                        onClick={() => onDelete(subject)}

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