import DashboardLayout from "../layouts/DashboardLayout";

import {
    Typography,
    Paper
} from "@mui/material";

export default function AdminDashboard() {

    return (

        <DashboardLayout role="ADMIN">

            <Typography
                variant="h4"
                fontWeight="bold"
                gutterBottom
            >
                Admin Dashboard
            </Typography>

            <Paper
                sx={{
                    p:4
                }}
            >

                Welcome Admin

            </Paper>

        </DashboardLayout>

    );

}