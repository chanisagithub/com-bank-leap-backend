package com.paymedia.commercialleap.service;

import com.paymedia.commercialleap.entity.AuditLog;
import com.paymedia.commercialleap.repository.AuditLogRepository;
import com.paymedia.commercialleap.util.LoggerUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import lombok.extern.slf4j.Slf4j;

@Service
public class AuditLogService {

    @Autowired
    private AuditLogRepository auditLogRepository;

    public void commonLog(String user, String actionType, String description, boolean success, String userAgent) {
        LoggerUtil.logInfo("Logging action: " + actionType + ", User: " + user + ", Success: " + success);
        AuditLog auditLog = new AuditLog();
        auditLog.setUser(null); // Assuming user is not linked to the User entity for now
        auditLog.setActionType(AuditLog.ActionType.valueOf(actionType));
        auditLog.setDescription(description);
        auditLog.setSuccess(success);
        auditLog.setUserAgent(userAgent);
        auditLogRepository.save(auditLog);
    }
}
