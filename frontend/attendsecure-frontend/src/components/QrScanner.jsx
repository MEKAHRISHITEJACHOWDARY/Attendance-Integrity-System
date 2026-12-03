import { useEffect, useRef, useState } from "react";
import { Alert, Box } from "@mui/material";
import jsQR from "jsqr";

// Reads QR codes from the camera. Needs localhost or HTTPS.
export default function QrScanner({ onCode }) {
    const video = useRef(null);
    const [error, setError] = useState("");

    useEffect(() => {
        const canvas = document.createElement("canvas");
        const context = canvas.getContext("2d", { willReadFrequently: true });
        let stream;
        let timer;
        let closed = false;

        const read = () => {
            const v = video.current;
            if (!v || !v.videoWidth) return;
            canvas.width = v.videoWidth;
            canvas.height = v.videoHeight;
            context.drawImage(v, 0, 0);
            const image = context.getImageData(0, 0, canvas.width, canvas.height);
            const found = jsQR(image.data, image.width, image.height);
            // Ignore unrelated QR codes: submitting them would cost the student trust points.
            if (found?.data.startsWith("ATTEND-")) {
                clearInterval(timer);
                onCode(found.data);
            }
        };

        const open = async () => {
            try {
                const media = await navigator.mediaDevices.getUserMedia({ video: { facingMode: "environment" } });
                if (closed) {
                    media.getTracks().forEach((t) => t.stop());
                    return;
                }
                stream = media;
                video.current.srcObject = media;
                await video.current.play();
                timer = setInterval(read, 250);
            } catch {
                if (!closed) setError("Could not open the camera. Type the code instead.");
            }
        };
        open();

        return () => {
            closed = true;
            clearInterval(timer);
            stream?.getTracks().forEach((t) => t.stop());
        };
    }, [onCode]);

    if (error) return <Alert severity="warning">{error}</Alert>;
    return (
        <Box sx={{ mt: 2 }}>
            <video ref={video} muted playsInline style={{ width: "100%", maxWidth: 360 }} />
        </Box>
    );
}
