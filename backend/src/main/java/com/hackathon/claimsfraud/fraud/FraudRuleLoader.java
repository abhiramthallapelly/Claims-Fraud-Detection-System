package com.hackathon.claimsfraud.fraud;

import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.annotation.PostConstruct;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.core.io.ResourceLoader;
import org.springframework.stereotype.Component;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@Component
public class FraudRuleLoader {

    private static final Logger log = LoggerFactory.getLogger(FraudRuleLoader.class);

    private final ObjectMapper objectMapper;
    private final ResourceLoader resourceLoader;

    @Value("${app.fraud.rules-file-path:fraud-rules.json}")
    private String rulesFilePath;

    private List<FraudRuleConfig> loadedRules = new ArrayList<>();

    public FraudRuleLoader(ObjectMapper objectMapper, ResourceLoader resourceLoader) {
        this.objectMapper = objectMapper;
        this.resourceLoader = resourceLoader;
    }

    @PostConstruct
    public void init() {
        loadRules();
    }

    public synchronized void loadRules() {
        try {
            Resource resource = resourceLoader.getResource("classpath:" + rulesFilePath);
            if (!resource.exists()) {
                resource = resourceLoader.getResource(rulesFilePath);
            }
            try (InputStream inputStream = resource.getInputStream()) {
                FraudRuleConfigContainer container = objectMapper.readValue(inputStream, FraudRuleConfigContainer.class);
                this.loadedRules = container.getRules() != null ? container.getRules() : Collections.emptyList();
                log.info("Successfully loaded {} fraud rules from '{}'", loadedRules.size(), rulesFilePath);
            }
        } catch (Exception e) {
            log.error("Failed to load fraud rules from {}. Initializing empty rules list.", rulesFilePath, e);
            this.loadedRules = new ArrayList<>();
        }
    }

    public List<FraudRuleConfig> getLoadedRules() {
        return Collections.unmodifiableList(loadedRules);
    }
}
