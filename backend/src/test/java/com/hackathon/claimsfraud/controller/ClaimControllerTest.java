package com.hackathon.claimsfraud.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.hackathon.claimsfraud.dto.ClaimResponse;
import com.hackathon.claimsfraud.dto.ClaimSubmissionRequest;
import com.hackathon.claimsfraud.entity.ClaimStatus;
import com.hackathon.claimsfraud.entity.ClaimType;
import com.hackathon.claimsfraud.entity.PolicyType;
import com.hackathon.claimsfraud.entity.RelationshipType;
import com.hackathon.claimsfraud.service.ClaimService;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Arrays;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(ClaimController.class)
@AutoConfigureMockMvc(addFilters = false)
class ClaimControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockBean
    private ClaimService claimService;

    @Test
    @DisplayName("POST /api/claims should create claim and return 201 Created")
    void testSubmitClaimEndpoint() throws Exception {
        ClaimSubmissionRequest request = ClaimSubmissionRequest.builder()
                .policyNumber("POL-AUTO-1001")
                .policyType(PolicyType.AUTO)
                .claimType(ClaimType.ACCIDENT)
                .incidentDate(LocalDate.now().minusDays(2))
                .incidentTime("10:00")
                .incidentLocation("Highway 101")
                .incidentDescription("Minor rear bumper damage at traffic signal collision")
                .thirdPartyInvolved(false)
                .policeReportFiled(false)
                .injuriesOrDeaths(false)
                .claimantIsPolicyHolder(true)
                .claimantName("Johnathan Doe")
                .relationship(RelationshipType.SELF)
                .contactPhone("9876543210")
                .contactEmail("john@example.com")
                .claimAmount(new BigDecimal("2500.00"))
                .driverLicense("DL12345678")
                .vehicleRegistration("KA-01-AB-1234")
                .declarationAccepted(true)
                .consentAccepted(true)
                .build();

        ClaimResponse mockResponse = ClaimResponse.builder()
                .id(1L)
                .claimReferenceNumber("CLM-20260902-A83F21")
                .status(ClaimStatus.SUBMITTED)
                .build();

        when(claimService.submitClaim(any())).thenReturn(mockResponse);

        mockMvc.perform(post("/api/claims")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.data.claimReferenceNumber").value("CLM-20260902-A83F21"));
    }

    @Test
    @DisplayName("GET /api/claims should return 200 OK with list of claims")
    void testGetAllClaimsEndpoint() throws Exception {
        ClaimResponse response = ClaimResponse.builder()
                .id(1L)
                .claimReferenceNumber("CLM-20260902-A83F21")
                .status(ClaimStatus.SUBMITTED)
                .build();

        when(claimService.getAllClaims()).thenReturn(Arrays.asList(response));

        mockMvc.perform(get("/api/claims"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.data[0].claimReferenceNumber").value("CLM-20260902-A83F21"));
    }
}
