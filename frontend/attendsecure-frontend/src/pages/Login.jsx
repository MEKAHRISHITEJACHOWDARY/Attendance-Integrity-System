import { useState } from "react";
import axios from "axios";
import { useNavigate } from "react-router-dom";

import {
    Container,
    Paper,
    Typography,
    TextField,
    Button,
    Box,
    Alert
} from "@mui/material";
import { errorText } from "../utils/errorText";

function Login() {
    const [email, setEmail] = useState("");
    const [password, setPassword] = useState("");
    const [error, setError] = useState("");

    const navigate = useNavigate();
   const handleLogin = async () => {
    setError("");

    try {

        const response = await axios.post(
            "http://localhost:8080/api/v1/auth/login",
            {
                email: email,
                password: password
            }
        );

       localStorage.setItem("token", response.data.token);
localStorage.setItem("role", response.data.role);

if (response.data.role === "ADMIN") {
    navigate("/admin");
}
else if (response.data.role === "FACULTY") {
    navigate("/faculty");
}
else if (response.data.role === "STUDENT") {
    navigate("/student");
}

    } catch (error) {

        setError(errorText(error));

    }

};
    return (

        <Container maxWidth="sm">

            <Paper
                elevation={6}
                sx={{
                    marginTop: 10,
                    padding: 5,
                    borderRadius: 3
                }}
            >

                <Box
                    sx={{
                        display: "flex",
                        flexDirection: "column",
                        gap: 3
                    }}
                >

                    <Typography
                        variant="h4"
                        align="center"
                        fontWeight="bold"
                    >
                        Attendance Integrity System
                    </Typography>

                    <Typography
                        variant="h6"
                        align="center"
                        color="text.secondary"
                    >
                        Welcome Back
                    </Typography>

                    {error && <Alert severity="error">{error}</Alert>}

                    <TextField
                        label="Email Address"
                        fullWidth
                        value={email}
                        onChange={(event) => setEmail(event.target.value)}
                    />

                    <TextField
                        label="Password"
                        type="password"
                        fullWidth
                        value={password}
                        onChange={(event) => setPassword(event.target.value)}
                    />

                    <Button
                        variant="contained"
                        size="large"
                        onClick={handleLogin}
                    >
                        Login
                    </Button>

                </Box>

            </Paper>

        </Container>

    );

}

export default Login;