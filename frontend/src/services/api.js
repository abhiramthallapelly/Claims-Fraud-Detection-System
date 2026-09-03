import axios from 'axios';
import { 
  SEEDED_POLICIES, 
  FRAUD_RULES_CONFIG, 
  getStoredClaims, 
  saveStoredClaims, 
  evaluateMockFraudRules 
} from './mockData';

const API_BASE_URL = import.meta.env.VITE_API_BASE_URL || '/api';

const apiClient = axios.create({
  baseURL: API_BASE_URL,
  timeout: 4000,
  headers: {
    'Content-Type': 'application/json',
  },
});

export const claimsApi = {
  submitClaim: async (claimData) => {
    try {
      const response = await apiClient.post('/claims', claimData);
      return response.data;
    } catch (err) {
      console.warn('Backend unavailable, using client-side fraud detection engine fallback:', err.message);
      
      // Client-side fallback simulation
      const analysis = evaluateMockFraudRules(claimData);
      const existingClaims = getStoredClaims();
      
      const newClaim = {
        id: Date.now(),
        claimReferenceNumber: `CLM-${new Date().toISOString().slice(0, 10).replace(/-/g, '')}-${Math.random().toString(36).substring(2, 8).toUpperCase()}`,
        policyNumber: claimData.policyNumber,
        policyType: claimData.policyType,
        claimType: claimData.claimType,
        incidentDate: claimData.incidentDate,
        incidentTime: claimData.incidentTime,
        incidentLocation: claimData.incidentLocation,
        incidentDescription: claimData.incidentDescription,
        thirdPartyInvolved: claimData.thirdPartyInvolved,
        thirdPartyName: claimData.thirdPartyName,
        thirdPartyContact: claimData.thirdPartyContact,
        policeReportFiled: claimData.policeReportFiled,
        policeReportNumber: claimData.policeReportNumber,
        policeStationName: claimData.policeStationName,
        injuriesOrDeaths: claimData.injuriesOrDeaths,
        injuredPersonName: claimData.injuredPersonName,
        injuryDeathType: claimData.injuryDeathType,
        injuredPersonAge: claimData.injuredPersonAge,
        claimantIsPolicyHolder: claimData.claimantIsPolicyHolder,
        claimantName: claimData.claimantName,
        relationship: claimData.relationship,
        contactPhone: claimData.contactPhone,
        contactEmail: claimData.contactEmail,
        claimAmount: claimData.claimAmount,
        driverLicense: claimData.driverLicense,
        vehicleRegistration: claimData.vehicleRegistration,
        declarationAccepted: claimData.declarationAccepted,
        consentAccepted: claimData.consentAccepted,
        status: analysis.riskLevel === 'HIGH' ? 'FLAGGED' : (analysis.riskLevel === 'MEDIUM' ? 'REVIEW' : 'SUBMITTED'),
        createdAt: new Date().toISOString(),
        fraudAnalysis: analysis
      };

      const updated = [newClaim, ...existingClaims];
      saveStoredClaims(updated);

      return {
        success: true,
        message: 'Claim processed successfully',
        data: newClaim
      };
    }
  },

  getAllClaims: async () => {
    try {
      const response = await apiClient.get('/claims');
      return response.data;
    } catch (err) {
      console.warn('Backend unavailable, loading claims from local mock store:', err.message);
      return {
        success: true,
        data: getStoredClaims()
      };
    }
  },

  getClaimById: async (id) => {
    try {
      const response = await apiClient.get(`/claims/${id}`);
      return response.data;
    } catch (err) {
      console.warn('Backend unavailable, finding claim from local mock store:', err.message);
      const claims = getStoredClaims();
      const claim = claims.find(c => String(c.id) === String(id) || c.claimReferenceNumber === String(id));
      return {
        success: !!claim,
        data: claim || null
      };
    }
  },

  getClaimByReference: async (referenceNumber) => {
    try {
      const response = await apiClient.get(`/claims/reference/${referenceNumber}`);
      return response.data;
    } catch (err) {
      console.warn('Backend unavailable, finding claim by reference:', err.message);
      const claims = getStoredClaims();
      const claim = claims.find(c => c.claimReferenceNumber === referenceNumber);
      return {
        success: !!claim,
        data: claim || null
      };
    }
  },

  getFraudAnalysis: async (claimId) => {
    try {
      const response = await apiClient.get(`/claims/${claimId}/fraud-analysis`);
      return response.data;
    } catch (err) {
      const claims = getStoredClaims();
      const claim = claims.find(c => String(c.id) === String(claimId));
      return {
        success: !!claim?.fraudAnalysis,
        data: claim?.fraudAnalysis || null
      };
    }
  },

  getDashboardSummary: async () => {
    try {
      const response = await apiClient.get('/dashboard/summary');
      return response.data;
    } catch (err) {
      console.warn('Backend unavailable, calculating dashboard summary from mock store:', err.message);
      const claims = getStoredClaims();
      const totalClaims = claims.length;
      const highRisk = claims.filter(c => c.fraudAnalysis?.riskLevel === 'HIGH' || c.status === 'FLAGGED').length;
      const mediumRisk = claims.filter(c => c.fraudAnalysis?.riskLevel === 'MEDIUM' || c.status === 'REVIEW').length;
      const lowRisk = claims.filter(c => c.fraudAnalysis?.riskLevel === 'LOW' || c.status === 'SUBMITTED').length;
      const totalScore = claims.reduce((sum, c) => sum + (c.fraudAnalysis?.fraudScore || 0), 0);
      const avgScore = totalClaims > 0 ? (totalScore / totalClaims).toFixed(1) : 0;
      const flaggedPercentage = totalClaims > 0 ? ((highRisk / totalClaims) * 100).toFixed(1) : 0;

      return {
        success: true,
        data: {
          totalClaims,
          highRiskClaims: highRisk,
          mediumRiskClaims: mediumRisk,
          lowRiskClaims: lowRisk,
          flaggedPercentage: parseFloat(flaggedPercentage),
          averageFraudScore: parseFloat(avgScore),
          recentClaims: claims.slice(0, 5)
        }
      };
    }
  },

  getHighRiskClaims: async () => {
    try {
      const response = await apiClient.get('/investigations/high-risk');
      return response.data;
    } catch (err) {
      console.warn('Backend unavailable, loading high risk claims fallback:', err.message);
      const claims = getStoredClaims();
      const highRisk = claims.filter(c => c.fraudAnalysis?.riskLevel === 'HIGH' || (c.fraudAnalysis?.fraudScore >= 75) || c.status === 'FLAGGED');
      return {
        success: true,
        data: highRisk
      };
    }
  },

  getPolicies: async () => {
    try {
      const response = await apiClient.get('/policies');
      if (response.data && response.data.data && response.data.data.length > 0) {
        return response.data;
      }
      return {
        success: true,
        data: SEEDED_POLICIES
      };
    } catch (err) {
      console.warn('Backend unavailable, loading seeded policies fallback:', err.message);
      return {
        success: true,
        data: SEEDED_POLICIES
      };
    }
  },

  getPolicyByNumber: async (policyNumber) => {
    try {
      const response = await apiClient.get(`/policies/${policyNumber}`);
      return response.data;
    } catch (err) {
      const policy = SEEDED_POLICIES.find(p => p.policyNumber === policyNumber);
      return {
        success: !!policy,
        data: policy || null
      };
    }
  },

  getFraudRules: async () => {
    try {
      const response = await apiClient.get('/fraud-rules');
      return response.data;
    } catch (err) {
      console.warn('Backend unavailable, loading fraud rules fallback:', err.message);
      return {
        success: true,
        data: FRAUD_RULES_CONFIG
      };
    }
  },

  getHealth: async () => {
    try {
      const response = await apiClient.get('/health');
      return response.data;
    } catch (err) {
      return {
        status: 'UP (Mock/Offline Mode)',
        database: 'InMemory / LocalStorage',
        ruleEngine: 'Active (Client-side Fallback)'
      };
    }
  }
};

export default claimsApi;
