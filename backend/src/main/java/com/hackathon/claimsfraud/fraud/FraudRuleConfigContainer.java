package com.hackathon.claimsfraud.fraud;

import lombok.*;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class FraudRuleConfigContainer {
    private List<FraudRuleConfig> rules;
}
