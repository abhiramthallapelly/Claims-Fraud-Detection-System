# GitHub Copilot Prompts & AI Engineering Log

This document records sample GitHub Copilot prompts used during the architectural design, backend construction, rule engine development, and frontend implementation of the Claims Fraud Detection System.

## Architecture & Layering Prompts
- `"Design a clean 4-tier layered architecture for a Spring Boot 3 insurance claims application supporting controller, service, repository, entity, dto, mapper, validation, fraud, notification, and exception packages."`
- `"Generate JPA entities for Microsoft SQL Server with database fields for policies, claims, fraud_analyses, fraud_rule_results, investigators, fraud_alerts, and claim_documents using Lombok and Spring Data JPA annotations."`

## Rule Engine & Score Calculation Prompts
- `"Implement a reusable strategy-pattern Rule Evaluator interface in Java for Spring Boot that loads rules from fraud-rules.json and evaluates FD001 through FD008. Calculate fraud score as sum of rule weight * 100 capped at 100."`
- `"Create a demo police report verification service in Spring Boot where report numbers starting with 'VALID' return true, otherwise false, triggering rule FD006."`

## React Frontend & UX Prompts
- `"Create a multi-section React claim submission form in Vite with conditional rendering for AUTO policies, third-party fields, police reports, injuries, and claimant details. Integrate Axios API service."`
- `"Build a visual Fraud Score Gauge component in React displaying a circular progress ring, risk badge (LOW green, MEDIUM yellow, HIGH red), and triggered rules list."`

## Testing & Coverage Prompts
- `"Write JUnit 5 and Mockito unit tests for FraudDetectionEngine and ClaimService achieving >80% code coverage. Configure JaCoCo Maven plugin in pom.xml."`
