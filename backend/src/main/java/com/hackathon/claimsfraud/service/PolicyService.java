package com.hackathon.claimsfraud.service;

import com.hackathon.claimsfraud.dto.PolicyResponse;
import com.hackathon.claimsfraud.entity.Policy;
import com.hackathon.claimsfraud.exception.ResourceNotFoundException;
import com.hackathon.claimsfraud.mapper.ClaimMapper;
import com.hackathon.claimsfraud.repository.PolicyRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class PolicyService {

    private static final Logger log = LoggerFactory.getLogger(PolicyService.class);

    private final PolicyRepository policyRepository;
    private final ClaimMapper claimMapper;

    public PolicyService(PolicyRepository policyRepository, ClaimMapper claimMapper) {
        this.policyRepository = policyRepository;
        this.claimMapper = claimMapper;
    }

    @Transactional(readOnly = true)
    public PolicyResponse getPolicyByNumber(String policyNumber) {
        log.info("Fetching policy details for policy number {}", policyNumber);
        Policy policy = policyRepository.findByPolicyNumber(policyNumber)
                .orElseThrow(() -> new ResourceNotFoundException("Policy not found with number: " + policyNumber));
        return claimMapper.toPolicyResponse(policy);
    }

    @Transactional(readOnly = true)
    public List<PolicyResponse> getAllPolicies() {
        log.info("Fetching all policies");
        return policyRepository.findAll().stream()
                .map(claimMapper::toPolicyResponse)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public Policy getPolicyEntityByNumber(String policyNumber) {
        return policyRepository.findByPolicyNumber(policyNumber)
                .orElseThrow(() -> new ResourceNotFoundException("Policy not found with number: " + policyNumber));
    }
}
