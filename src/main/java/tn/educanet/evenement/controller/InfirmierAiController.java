package tn.educanet.evenement.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import tn.educanet.evenement.model.AiRecommendationDto;
import tn.educanet.evenement.model.EleveDto;
import tn.educanet.evenement.model.EleveRiskAssessment;
import tn.educanet.evenement.model.ParentRiskNotifyResult;
import tn.educanet.evenement.model.RiskLevel;
import tn.educanet.evenement.service.EleveRiskAssessmentService;
import tn.educanet.evenement.service.PlateformeApiService;
import tn.educanet.evenement.service.PlateformeViewService;

@Controller
@RequestMapping("/infirmier")
public class InfirmierAiController {

	private final PlateformeViewService plateformeViewService;
	private final PlateformeApiService plateformeApiService;
	private final EleveRiskAssessmentService eleveRiskAssessmentService;

	public InfirmierAiController(PlateformeViewService plateformeViewService, PlateformeApiService plateformeApiService,
			EleveRiskAssessmentService eleveRiskAssessmentService) {
		this.plateformeViewService = plateformeViewService;
		this.plateformeApiService = plateformeApiService;
		this.eleveRiskAssessmentService = eleveRiskAssessmentService;
	}

	@GetMapping("/ia-recommandations")
	public String aiPage(
			@RequestParam(required = false) Long niveauId,
			@RequestParam(required = false) Long classeId,
			@RequestParam(required = false) Long eleveId,
			Model model) {
		return renderPage(niveauId, classeId, eleveId, null, model);
	}

	@PostMapping("/ia-recommandations/generate")
	public String generate(
			@RequestParam(required = false) Long niveauId,
			@RequestParam(required = false) Long classeId,
			@RequestParam(required = false) Long eleveId,
			Model model) {
		AiRecommendationDto result = null;
		if (eleveId != null) {
			result = plateformeApiService.generateAiRecommendations(eleveId);
		} else {
			model.addAttribute("errorMessage", "Veuillez sélectionner un élève.");
		}
		return renderPage(niveauId, classeId, eleveId, result, model);
	}

	private String renderPage(Long niveauId, Long classeId, Long eleveId, AiRecommendationDto result, Model model) {
		plateformeViewService.addCommon(model, false);
		model.addAttribute("pageTitle", "IA - Recommandations patient");
		model.addAttribute("niveaux", plateformeApiService.listNiveaux(null, null));
		model.addAttribute("classes", plateformeApiService.listClasses(niveauId, null));
		List<EleveDto> eleves = plateformeApiService.listEleves(niveauId, classeId, null);
		model.addAttribute("eleves", eleves);
		model.addAttribute("selectedNiveauId", niveauId);
		model.addAttribute("selectedClasseId", classeId);
		model.addAttribute("selectedEleveId", eleveId);
		model.addAttribute("selectedEleve", eleves.stream().filter(e -> eleveId != null && eleveId.equals(e.getId())).findFirst().orElse(null));
		EleveRiskAssessment risk = null;
		if (eleveId != null) {
			risk = eleveRiskAssessmentService.assess(eleveId);
		}
		model.addAttribute("eleveRiskAssessment", risk);
		if (eleveId != null && risk != null && risk.riskLevel() == RiskLevel.HIGH) {
			String detail = risk.detectedPatterns().isEmpty() ? ""
					: String.join(" | ", risk.detectedPatterns());
			ParentRiskNotifyResult notify = plateformeApiService.notifyParentEleveRiskElevated(eleveId,
					risk.riskScore(), detail);
			model.addAttribute("parentRiskNotifyResult", notify);
		}
		if (result != null && risk != null) {
			result = AiRecommendationDto.withRisk(result, risk);
		}
		model.addAttribute("aiResult", result);
		return "educanet/infirmier-ai-recommandations";
	}
}
