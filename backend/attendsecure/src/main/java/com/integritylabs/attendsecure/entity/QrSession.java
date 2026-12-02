package com.integritylabs.attendsecure.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
@Table(name = "qr_sessions")
public class QrSession {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long qrSessionId;


    @ManyToOne
    @JoinColumn(name = "faculty_id", nullable = false)
    private Faculty faculty;


    @ManyToOne
    @JoinColumn(name = "subject_id", nullable = false)
    private Subject subject;


    @Column(nullable = false, unique = true)
    private String qrCode;


    @Column(nullable = false)
    private LocalDateTime generatedAt;


    @Column(nullable = false)
    private LocalDateTime expiresAt;


    @Column(nullable = false)
    private boolean active = true;
}