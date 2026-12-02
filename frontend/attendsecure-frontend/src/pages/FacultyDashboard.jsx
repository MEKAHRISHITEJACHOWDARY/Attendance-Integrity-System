import DashboardLayout from "../layouts/DashboardLayout";

import {
    Typography,
    Paper
} from "@mui/material";

export default function FacultyDashboard() {

    return (

        <DashboardLayout role="FACULTY">

            <Typography
                variant="h4"
                fontWeight="bold"
                gutterBottom
            >
                Faculty Dashboard
            </Typography>

            <Paper
                sx={{
                    p:4
                }}
            >

                Welcome Faculty

            </Paper>

        </DashboardLayout>

    );

}