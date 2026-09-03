package com.hackathon.claimsfraud.service;

import com.hackathon.claimsfraud.dto.PolicyResponse;
import com.hackathon.claimsfraud.entity.Policy;
import com.hackathon.claimsfraud.entity.PolicyType;
import com.hackathon.claimsfraud.exception.ResourceNotFoundException;
import com.hackathon.claimsfraud.mapper.ClaimMapper;
import com.hackathon.claimsfraud.repository.PolicyRepository;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class PolicyServiceTest {

    @Mock
    private PolicyRepository policyRepository;

    @Mock
    private ClaimMapper claimMapper;

    @InjectMocks
    private PolicyService policyService;

    @Test
    @DisplayName("getPolicyByNumber should return PolicyResponse when found")
    void testGetPolicyByNumberSuccess() {
        Policy policy = Policy.builder()
                .id(1L)
                .policyNumber("POL-AUTO-1001")
                .policyType(PolicyType.AUTO)
                .policyHolderName("Johnathan Doe")
                .startDate(LocalDate.now().minusDays(10))
                .endDate(LocalDate.now().plusYears(1))
                .sumInsured(new BigDecimal("50000.00"))
                .status("ACTIVE")
                .build();

        PolicyResponse response = PolicyResponse.builder()
                .policyNumber("POL-AUTO-1001")
                .policyHolderName("Johnathan Doe")
                .build();

        when(policyRepository.findByPolicyNumber("POL-AUTO-1001")).thenReturn(Optional.of(policy));
        when(claimMapper.toPolicyResponse(policy)).thenReturn(response);

        PolicyResponse result = policyService.getPolicyByNumber("POL-AUTO-1001");

        assertNotNull(result);
        assertEquals("POL-AUTO-1001", result.getPolicyNumber());
    }

    @Test
    @DisplayName("getPolicyByNumber should throw ResourceNotFoundException when not found")
    void testGetPolicyByNumberNotFound() {
        when(policyRepository.findByPolicyNumber("UNKNOWN")).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> policyService.getPolicyByNumber("UNKNOWN"));
    }

    @Test
    @DisplayName("getAllPolicies should return list of policies")
    void testGetAllPolicies() {
        Policy policy = Policy.builder().policyNumber("P1").build();
        PolicyResponse dto = PolicyResponse.builder().policyNumber("P1").build();

        when(policyRepository.findAll()).thenReturn(Arrays.asList(policy));
        when(claimMapper.toPolicyResponse(policy)).thenReturn(dto);

        List<PolicyResponse> result = policyService.getAllPolicies();

        assertEquals(1, result.size());
        assertEquals("P1", result.get(0).getPolicyNumber());
    }
}
