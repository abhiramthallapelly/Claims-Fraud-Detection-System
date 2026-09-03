package com.hackathon.claimsfraud.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

/**
 * Demo/Mock Police Report Verification Integration.
 * Demonstrates real-time cross-verification against external law enforcement records.
 * For hackathon demo purposes:
 * - Report numbers starting with 'VALID' (case-insensitive) are verified.
 * - All other report numbers are marked unverified.
 */
@Service
public class PoliceReportVerificationService {

    private static final Logger log = LoggerFactory.getLogger(PoliceReportVerificationService.class);

    public boolean isPoliceReportValid(String policeReportNumber, String policeStationName) {
        if (policeReportNumber == null || policeReportNumber.trim().isEmpty()) {
            return false;
        }

        String sanitized = policeReportNumber.trim().toUpperCase();
        boolean isValid = sanitized.startsWith("VALID");
        log.info("Demo Police Report Verification for number '{}' at station '{}': {}", 
                policeReportNumber, policeStationName, isValid ? "VERIFIED" : "UNVERIFIED");
        return isValid;
    }
}
