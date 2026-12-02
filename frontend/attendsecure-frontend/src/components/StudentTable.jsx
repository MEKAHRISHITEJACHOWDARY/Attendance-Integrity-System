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

export default function StudentTable({
    students,
    refreshStudents,
    onEdit
}) {

    return (

        <TableContainer component={Paper}>

            <Table>

                <TableHead>

                    <TableRow>

                        <TableCell>ID</TableCell>

                        <TableCell>Name</TableCell>

                        <TableCell>Email</TableCell>

                        <TableCell>Department</TableCell>

                        <TableCell>Actions</TableCell>

                    </TableRow>

                </TableHead>

                <TableBody>

                    {students.map((student) => (

                        <TableRow
                            key={student.studentId}
                        >

                            <TableCell>
                                {student.studentId}
                            </TableCell>

                            <TableCell>
                                {student.fullName}
                            </TableCell>

                            <TableCell>
                                {student.email}
                            </TableCell>

                            <TableCell>
                                {student.department}
                            </TableCell>

                            <TableCell>

                               <Button
    size="small"
    variant="outlined"
    onClick={() => onEdit(student)}
>
    Edit
</Button>
    
                                <Button
                                    size="small"
                                    color="error"
                                    sx={{ ml: 1 }}
                                >
                                    Delete
                                </Button>

                            </TableCell>

                        </TableRow>

                    ))}

                </TableBody>

            </Table>

        </TableContainer>

    );
}