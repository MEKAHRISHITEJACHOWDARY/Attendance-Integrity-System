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

export default function FacultyTable({
    faculties,
    onEdit,
    onDelete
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

                        <TableCell>Designation</TableCell>

                        <TableCell>Actions</TableCell>

                    </TableRow>

                </TableHead>

                <TableBody>

                    {faculties.map((faculty) => (

                        <TableRow key={faculty.facultyId}>

                            <TableCell>{faculty.facultyId}</TableCell>

                            <TableCell>{faculty.fullName}</TableCell>

                            <TableCell>{faculty.email}</TableCell>

                            <TableCell>{faculty.department}</TableCell>

                            <TableCell>{faculty.designation}</TableCell>

                            <TableCell>

                                <Button
                                    variant="outlined"
                                    size="small"
                                    onClick={() => onEdit(faculty)}
                                >
                                    Edit
                                </Button>

                                <Button
                                    color="error"
                                    size="small"
                                    sx={{ ml: 1 }}
                                    onClick={() => onDelete(faculty)}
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