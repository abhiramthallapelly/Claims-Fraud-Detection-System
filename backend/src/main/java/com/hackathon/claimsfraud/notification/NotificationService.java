package com.hackathon.claimsfraud.notification;

import com.hackathon.claimsfraud.entity.Claim;
import com.hackathon.claimsfraud.entity.FraudAnalysis;

public interface NotificationService {
    void sendHighRiskAlert(Claim claim, FraudAnalysis analysis);
}
