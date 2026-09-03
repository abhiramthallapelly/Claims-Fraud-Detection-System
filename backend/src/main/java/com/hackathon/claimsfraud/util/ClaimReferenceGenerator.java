package com.hackathon.claimsfraud.util;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.UUID;

public class ClaimReferenceGenerator {

    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("yyyyMMdd");

    public static String generateReferenceNumber() {
        String dateStr = LocalDate.now().format(DATE_FORMATTER);
        String randomSuffix = UUID.randomUUID().toString().replace("-", "").substring(0, 6).toUpperCase();
        return String.format("CLM-%s-%s", dateStr, randomSuffix);
    }
}
