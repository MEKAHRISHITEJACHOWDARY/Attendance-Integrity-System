package com.integritylabs.attendsecure.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.integritylabs.attendsecure.entity.QrSession;

@Repository
public interface QrSessionRepository extends JpaRepository<QrSession, Long> {

    Optional<QrSession> findByQrCode(String qrCode);

    Optional<QrSession> findByQrCodeAndActiveTrue(String qrCode);
    long countByActiveTrue();
}