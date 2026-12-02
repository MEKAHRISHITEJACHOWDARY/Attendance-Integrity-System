import {
  Dialog,
  DialogTitle,
  DialogContent,
  DialogActions,
  Button,
  Typography,
} from "@mui/material";

export default function DeleteFacultyDialog({
  open,
  onClose,
  faculty,  
  onDelete,
}) {

  if (!faculty) return null;

  return (
    <Dialog
      open={open}
      onClose={onClose}
    >
      <DialogTitle>
        Delete Faculty
      </DialogTitle>

      <DialogContent>

        <Typography>

          Are you sure you want to delete

          <strong> {faculty.fullName}</strong> ?

        </Typography>

      </DialogContent>

      <DialogActions>

        <Button onClick={onClose}>
          Cancel
        </Button>

        <Button
          color="error"
          variant="contained"
          onClick={() => onDelete(faculty.facultyId)}
        >
          Delete
        </Button>

      </DialogActions>

    </Dialog>
  );
}