import { Navigate } from "react-router-dom";

export default function ProtectedRoute({
  children,
  allowedRole,
}) {
  const token = localStorage.getItem("token");
  const role = localStorage.getItem("role");

  // User is not logged in
  if (!token) {
    return <Navigate to="/" replace />;
  }

  // User has wrong role
  if (role !== allowedRole) {
    return <Navigate to="/" replace />;
  }

  // Authorized
  return children;
}