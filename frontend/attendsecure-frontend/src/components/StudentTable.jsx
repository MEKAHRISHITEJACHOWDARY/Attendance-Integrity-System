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
import studentService from "../services/studentService";
import { errorText } from "../utils/errorText";

export default function StudentTable({
    students,
    refreshStudents,
    onEdit
}) {

    const remove = async (student) => {
        if (!window.confirm(`Delete ${student.fullName}?`)) return;
        try {
            await studentService.deleteStudent(student.studentId);
            refreshStudents();
        } catch (error) {
            alert(errorText(error));
        }
    };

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
                                    onClick={() => remove(student)}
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