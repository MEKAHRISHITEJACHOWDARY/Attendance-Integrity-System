package com.integritylabs.attendsecure.exception;
import com.integritylabs.attendsecure.enums.QrValidationStatus;

public class QrValidationException extends RuntimeException {

    private final QrValidationStatus status;
    public QrValidationException(
            QrValidationStatus status,
            String message) {

        super(message);
        this.status = status;
    }

    public QrValidationStatus getStatus() {
        return status;
    }
}