package tn.educanet.evenement.serviceimpl;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

import tn.educanet.evenement.model.AccidentDto;
import tn.educanet.evenement.model.ConsultationDto;
import tn.educanet.evenement.model.EleveDto;
import tn.educanet.evenement.model.EleveRiskAssessment;
import tn.educanet.evenement.model.MaladieEleveListDto;
import tn.educanet.evenement.model.RiskLevel;

/**
 * Règles heuristiques de risque (pseudo-IA) : consultations, maladies, accidents.
 */
final class EleveRiskScoring {

	private EleveRiskScoring() {
	}

	static EleveRiskAssessment evaluate(Long eleveId, List<ConsultationDto> consults, List<MaladieEleveListDto> maladies,
			List<AccidentDto> accidents) {
		if (eleveId == null) {
			return new EleveRiskAssessment(RiskLevel.LOW, 0, List.of(), followUp(RiskLevel.LOW));
		}
		List<ConsultationDto> cList = consults.stream()
				.filter(c -> eleveId.equals(c.getEleveId()))
				.toList();
		List<MaladieEleveListDto> mList = maladies.stream()
				.filter(m -> eleveId.equals(m.getEleveId()))
				.toList();
		List<AccidentDto> aList = accidents.stream()
				.filter(a -> eleveId.equals(a.getEleveId()))
				.toList();

		int consultCount = cList.size();
		int accidentCount = aList.size();
		long allergyCount = mList.stream()
				.filter(m -> m.getType() != null && "ALLERGIE".equalsIgnoreCase(m.getType().trim()))
				.count();
		boolean hasChronic = mList.stream()
				.anyMatch(m -> m.getType() != null && "MALADIE_CHRONIQUE".equalsIgnoreCase(m.getType().trim()));
		int maladieRecords = mList.size();

		LocalDate today = LocalDate.now();
		LocalDate d14 = today.minusDays(14);
		LocalDate d30 = today.minusDays(30);
		long consults14d = cList.stream()
				.map(ConsultationDto::getDateConsultation)
				.filter(Objects::nonNull)
				.filter(d -> !d.isBefore(d14))
				.count();
		long consults30d = cList.stream()
				.map(ConsultationDto::getDateConsultation)
				.filter(Objects::nonNull)
				.filter(d -> !d.isBefore(d30))
				.count();

		int score = 0;
		score += Math.min(consultCount * 18, 54);
		if (consultCount > 2) {
			score = Math.max(score, 72);
		}
		score += Math.min(maladieRecords * 8, 24);
		if (hasChronic) {
			score += 18;
		}
		score += Math.min((int) allergyCount * 5, 15);
		score += Math.min(accidentCount * 16, 48);
		score = Math.min(100, score);

		RiskLevel level;
		if (consultCount > 2 || score >= 70) {
			level = RiskLevel.HIGH;
		} else if (score >= 38) {
			level = RiskLevel.MEDIUM;
		} else {
			level = RiskLevel.LOW;
		}

		List<String> patterns = new ArrayList<>();
		if (hasChronic && consultCount >= 2) {
			patterns.add("Maladie chronique associée à des passages répétés à l'infirmerie : corrélation à surveiller.");
		}
		if (consults14d >= 2) {
			patterns.add("Visites fréquentes à l'infirmerie sur une courte période (≤ 14 jours).");
		}
		if (consults30d >= 3) {
			patterns.add("Activité infirmerie soutenue sur le dernier mois.");
		}
		if (consultCount >= 4) {
			patterns.add(
					"Historique de consultations dense : anticiper un risque d'impact sur la scolarité (absences non disponibles dans le système).");
		}
		if (accidentCount >= 2) {
			patterns.add("Plusieurs accidents enregistrés : renforcer la prévention et le suivi.");
		}
		if (accidentCount >= 1 && consultCount >= 2) {
			patterns.add("Combinaison accidents + consultations : bilan de vulnérabilité utile.");
		}

		return new EleveRiskAssessment(level, score, List.copyOf(patterns), followUp(level));
	}

	static Map<RiskLevel, Integer> distribution(List<EleveDto> eleves, List<ConsultationDto> consultations,
			List<MaladieEleveListDto> maladies, List<AccidentDto> accidents) {
		Map<RiskLevel, Integer> map = new EnumMap<>(RiskLevel.class);
		map.put(RiskLevel.LOW, 0);
		map.put(RiskLevel.MEDIUM, 0);
		map.put(RiskLevel.HIGH, 0);
		if (eleves == null) {
			return map;
		}
		for (EleveDto e : eleves) {
			if (e.getId() == null) {
				continue;
			}
			EleveRiskAssessment a = evaluate(e.getId(), consultations, maladies, accidents);
			map.merge(a.riskLevel(), 1, Integer::sum);
		}
		return map;
	}

	private static String followUp(RiskLevel level) {
		return switch (level) {
		case HIGH -> "Suivi recommandé";
		case MEDIUM -> "Surveillance renforcée";
		case LOW -> "Surveillance simple";
		};
	}
}
