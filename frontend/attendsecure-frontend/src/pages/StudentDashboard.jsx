import DashboardLayout from "../layouts/DashboardLayout";

import {
    Typography,
    Paper
} from "@mui/material";

export default function StudentDashboard() {

    return (

        <DashboardLayout role="STUDENT">

            <Typography
                variant="h4"
                fontWeight="bold"
                gutterBottom
            >
                Student Dashboard
            </Typography>

            <Paper
                sx={{
                    p:4
                }}
            >

                Welcome Student

            </Paper>

        </DashboardLayout>

    );

}