package com.paymedia.commercialleap.entity;

import jakarta.persistence.*;
import lombok.Data;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.LocalDateTime;

@Entity
@Data
@Table(name = "audit_logs")
@EntityListeners(AuditingEntityListener.class)
public class AuditLog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = true)
    private User user;

    @Enumerated(EnumType.STRING)
    @Column(name = "action_type", nullable = false, length = 50)
    private ActionType actionType;

    @Column(name = "description", length = 500)
    private String description;

    @Column(name = "ip_address")
    private String ipAddress;

    @Column(name = "user_agent", length = 500)
    private String userAgent;

    @Column(name = "success")
    private Boolean success;

    @Column(name = "error_message", length = 3000)
    private String errorMessage;

    @CreatedDate
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    // Enum for action types
    public enum ActionType {
        REGISTRATION,
        LOGIN,
        LOGOUT,
        PASSWORD_CHANGE,
        EMAIL_VERIFICATION,
        OTP_GENERATION,
        OTP_VERIFICATION,
        ACCOUNT_LOCK,
        ACCOUNT_UNLOCK,
        PROFILE_UPDATE,
        TOKEN_REFRESH,
        FAILED_LOGIN_ATTEMPT,
        UPDATE_ADMIN_STATUS,
        UNKNOWN
    }
}
