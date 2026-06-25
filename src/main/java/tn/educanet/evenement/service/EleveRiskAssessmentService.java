package tn.educanet.evenement.service;

import java.util.List;
import java.util.Map;

import tn.educanet.evenement.model.AccidentDto;
import tn.educanet.evenement.model.ConsultationDto;
import tn.educanet.evenement.model.EleveDto;
import tn.educanet.evenement.model.EleveRiskAssessment;
import tn.educanet.evenement.model.MaladieEleveListDto;
import tn.educanet.evenement.model.RiskLevel;

/**
 * Score de risque et patterns simples à partir des données infirmerie (sans appel IA).
 */
public interface EleveRiskAssessmentService {

	EleveRiskAssessment assess(Long eleveId);

	/**
	 * Compte les élèves par niveau de risque (un passage sur les listes agrégées).
	 */
	Map<RiskLevel, Integer> distributionForAllEleves(
			List<EleveDto> eleves,
			List<ConsultationDto> consultations,
			List<MaladieEleveListDto> maladies,
			List<AccidentDto> accidents);
}
