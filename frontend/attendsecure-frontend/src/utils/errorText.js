export function errorText(error) {
    if (!error.response) return "Cannot reach the server. Is the backend running?";
    const { status, data } = error.response;
    if (data?.message && data.message !== "No message available") return data.message;
    if (status === 403) return "You are not allowed to do that.";
    return data?.error || `Request failed (${status})`;
}
