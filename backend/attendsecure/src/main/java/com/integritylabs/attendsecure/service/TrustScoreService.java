package com.integritylabs.attendsecure.service;

import org.springframework.stereotype.Service;

@Service
public class TrustScoreService {

    private static final double MAX_SCORE = 100.0;
    private static final double MIN_SCORE = 0.0;

    private static final double VALID_QR_BONUS = 0.2;
    private static final double MANUAL_ATTENDANCE_BONUS = 0.1;

    private static final double ABSENT_PENALTY = 2.0;
    private static final double EXPIRED_QR_PENALTY = 5.0;
    private static final double INVALID_QR_PENALTY = 8.0;
    private static final double DUPLICATE_QR_PENALTY = 10.0;
    private static final double FAKE_QR_PENALTY = 15.0;

    private double normalizeScore(double score) {

        if (score > MAX_SCORE) {
            return MAX_SCORE;
        }

        if (score < MIN_SCORE) {
            return MIN_SCORE;
        }

        return score;
    }

    public double rewardValidQrAttendance(double currentScore) {

        currentScore += VALID_QR_BONUS;

        return normalizeScore(currentScore);
    }

    public double rewardManualAttendance(double currentScore) {

        currentScore += MANUAL_ATTENDANCE_BONUS;

        return normalizeScore(currentScore);
    }
    public double correct(double score,
            com.integritylabs.attendsecure.enums.AttendanceStatus from,
            com.integritylabs.attendsecure.enums.AttendanceStatus to,
            boolean wasQr) {
        var absent = com.integritylabs.attendsecure.enums.AttendanceStatus.ABSENT;
        if (from == absent) {
            score += ABSENT_PENALTY;
        } else {
            score -= wasQr ? VALID_QR_BONUS : MANUAL_ATTENDANCE_BONUS;
        }
        score += to == absent ? -ABSENT_PENALTY : MANUAL_ATTENDANCE_BONUS;
        return normalizeScore(score);
    }


    public double penalizeAbsent(double currentScore) {

        currentScore -= ABSENT_PENALTY;

        return normalizeScore(currentScore);
    }
    public double penalizeExpiredQr(double currentScore) {

    currentScore -= EXPIRED_QR_PENALTY;

    return normalizeScore(currentScore);
}
public double penalizeInvalidQr(double currentScore) {

    currentScore -= INVALID_QR_PENALTY;

    return normalizeScore(currentScore);
}
public double penalizeDuplicateQr(double currentScore) {

    currentScore -= DUPLICATE_QR_PENALTY;

    return normalizeScore(currentScore);
}

public double penalizeFakeQr(double currentScore) {

    currentScore -= FAKE_QR_PENALTY;

    return normalizeScore(currentScore);
}

}