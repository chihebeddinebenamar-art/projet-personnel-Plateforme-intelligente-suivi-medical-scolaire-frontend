package tn.educanet.evenement.model;

import java.util.List;

public record AiRecommendationDto(
		boolean ok,
		String message,
		String patientSummary,
		String statisticalSummary,
		String businessRules,
		String llmPrompt,
		String recommendations,
		String vaccinationPlan,
		String preventionAdvice,
		RiskLevel riskLevel,
		Integer riskScore,
		List<String> detectedPatterns) {

	public static AiRecommendationDto withRisk(AiRecommendationDto base, EleveRiskAssessment assessment) {
		if (base == null || assessment == null) {
			return base;
		}
		return new AiRecommendationDto(
				base.ok(),
				base.message(),
				base.patientSummary(),
				base.statisticalSummary(),
				base.businessRules(),
				base.llmPrompt(),
				base.recommendations(),
				base.vaccinationPlan(),
				base.preventionAdvice(),
				assessment.riskLevel(),
				assessment.riskScore(),
				assessment.detectedPatterns());
	}
}
