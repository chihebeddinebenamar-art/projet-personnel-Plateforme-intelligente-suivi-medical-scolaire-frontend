package tn.educanet.evenement.serviceimpl;

import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;

import tn.educanet.evenement.model.AccidentDto;
import tn.educanet.evenement.model.ConsultationDto;
import tn.educanet.evenement.model.EleveDto;
import tn.educanet.evenement.model.EleveRiskAssessment;
import tn.educanet.evenement.model.MaladieEleveListDto;
import tn.educanet.evenement.model.RiskLevel;
import tn.educanet.evenement.service.EleveRiskAssessmentService;
import tn.educanet.evenement.service.PlateformeApiService;

@Service
public class EleveRiskAssessmentServiceImpl implements EleveRiskAssessmentService {

	private final PlateformeApiService plateformeApiService;

	public EleveRiskAssessmentServiceImpl(PlateformeApiService plateformeApiService) {
		this.plateformeApiService = plateformeApiService;
	}

	@Override
	public EleveRiskAssessment assess(Long eleveId) {
		if (eleveId == null) {
			return new EleveRiskAssessment(RiskLevel.LOW, 0, List.of(), "Surveillance simple");
		}
		List<ConsultationDto> consults = plateformeApiService.listConsultations(eleveId, null, null, null);
		List<MaladieEleveListDto> maladies = plateformeApiService.listMaladiesByEleve(eleveId).stream().map(d -> {
			MaladieEleveListDto row = new MaladieEleveListDto();
			row.setEleveId(eleveId);
			row.setType(d.getType());
			return row;
		}).toList();
		List<AccidentDto> accidents = plateformeApiService.listAccidents(eleveId);
		return EleveRiskScoring.evaluate(eleveId, consults, maladies, accidents);
	}

	@Override
	public Map<RiskLevel, Integer> distributionForAllEleves(List<EleveDto> eleves, List<ConsultationDto> consultations,
			List<MaladieEleveListDto> maladies, List<AccidentDto> accidents) {
		return EleveRiskScoring.distribution(eleves, consultations, maladies, accidents);
	}
}
