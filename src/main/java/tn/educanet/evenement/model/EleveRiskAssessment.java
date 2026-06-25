package tn.educanet.evenement.model;

import java.util.List;

/**
 * Résultat du score de risque et patterns détectés pour un élève.
 */
public record EleveRiskAssessment(
		RiskLevel riskLevel,
		int riskScore,
		List<String> detectedPatterns,
		String followUpMessage) {
}
