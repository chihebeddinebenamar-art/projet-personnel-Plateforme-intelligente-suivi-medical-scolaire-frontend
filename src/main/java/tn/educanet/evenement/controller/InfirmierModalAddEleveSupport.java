package tn.educanet.evenement.controller;

import java.util.List;

import org.springframework.ui.Model;

import tn.educanet.evenement.model.EleveDto;
import tn.educanet.evenement.model.MaladieEleveDto;
import tn.educanet.evenement.service.PlateformeApiService;
final class InfirmierModalAddEleveSupport {

	private InfirmierModalAddEleveSupport() {
	}

	static Long resolveModalAddEleveId(Long addEleveId, List<EleveDto> elevesModal) {
		if (addEleveId == null || elevesModal == null || elevesModal.isEmpty()) {
			return null;
		}
		boolean inList = elevesModal.stream().anyMatch(e -> addEleveId.equals(e.getId()));
		return inList ? addEleveId : null;
	}

	static void putHealthRemarksInModel(Long modalAddEleveId, PlateformeApiService api, Model model) {
		if (modalAddEleveId == null) {
			model.addAttribute("modalAddEleveId", null);
			model.addAttribute("modalAddEleveAllergies", List.of());
			model.addAttribute("modalAddEleveMaladiesChroniques", List.of());
			return;
		}
		model.addAttribute("modalAddEleveId", modalAddEleveId);
		List<MaladieEleveDto> all;
		try {
			all = api.listMaladiesByEleve(modalAddEleveId);
		} catch (RuntimeException ex) {
			// Ne pas casser l'ouverture du modal si les maladies sont indisponibles.
			all = List.of();
		}
		List<MaladieEleveDto> allergies = all.stream()
				.filter(m -> "ALLERGIE".equals(m.getType()))
				.toList();
		List<MaladieEleveDto> chronic = all.stream()
				.filter(m -> "MALADIE_CHRONIQUE".equals(m.getType()))
				.toList();
		model.addAttribute("modalAddEleveAllergies", allergies);
		model.addAttribute("modalAddEleveMaladiesChroniques", chronic);
	}
}
