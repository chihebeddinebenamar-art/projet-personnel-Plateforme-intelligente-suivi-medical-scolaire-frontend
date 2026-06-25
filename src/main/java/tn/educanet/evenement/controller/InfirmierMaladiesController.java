package tn.educanet.evenement.controller;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Objects;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import tn.educanet.evenement.model.ClasseDto;
import tn.educanet.evenement.model.EleveDto;
import tn.educanet.evenement.model.MaladieEleveListDto;
import tn.educanet.evenement.model.MaladieEleveRequestDto;
import tn.educanet.evenement.service.PlateformeApiService;
import tn.educanet.evenement.service.PlateformeViewService;

/**
 * Allergies & maladies chroniques — rendu serveur.
 */
@Controller
@RequestMapping("/infirmier")
public class InfirmierMaladiesController {

	private final PlateformeViewService plateformeViewService;
	private final PlateformeApiService plateformeApiService;

	public InfirmierMaladiesController(PlateformeViewService plateformeViewService,
			PlateformeApiService plateformeApiService) {
		this.plateformeViewService = plateformeViewService;
		this.plateformeApiService = plateformeApiService;
	}

	@GetMapping("/maladies")
	public String maladies(@RequestParam(required = false) Long niveauId,
			@RequestParam(required = false) Long classeId, @RequestParam(required = false) String q,
			@RequestParam(required = false) Long edit, @RequestParam(required = false) Long addNiveauId,
			@RequestParam(required = false) Long addClasseId,
			@RequestParam(required = false) Long editNiveauId, @RequestParam(required = false) Long editClasseId,
			Model model) {
		plateformeViewService.prepareMaladies(model);
		model.addAttribute("maladies", plateformeApiService.listMaladies(niveauId, classeId, q));
		model.addAttribute("niveaux", plateformeApiService.listNiveaux(null, null));
		model.addAttribute("classes", plateformeApiService.listClasses(niveauId, null));
		List<ClasseDto> toutesClasses = plateformeApiService.listClasses(null, null);
		List<EleveDto> tousEleves = plateformeApiService.listEleves(null, null, null);
		model.addAttribute("tousEleves", tousEleves);

		Long modalAddClasseId = addClasseId;
		if (addNiveauId != null && addClasseId != null && toutesClasses.stream()
				.noneMatch(c -> addNiveauId.equals(c.getNiveauId()) && addClasseId.equals(c.getId()))) {
			modalAddClasseId = null;
		}
		final Long effectiveAddClasseId = modalAddClasseId;
		List<ClasseDto> classesModal = addNiveauId == null ? List.of()
				: toutesClasses.stream().filter(c -> addNiveauId.equals(c.getNiveauId())).toList();
		List<EleveDto> elevesModal = (addNiveauId == null || effectiveAddClasseId == null) ? List.of()
				: tousEleves.stream()
						.filter(e -> addNiveauId.equals(e.getNiveauId()) && effectiveAddClasseId.equals(e.getClasseId()))
						.toList();
		model.addAttribute("modalNiveauId", addNiveauId);
		model.addAttribute("modalClasseId", modalAddClasseId);
		model.addAttribute("classesModal", classesModal);
		model.addAttribute("elevesModal", elevesModal);

		MaladieEleveRequestDto form = new MaladieEleveRequestDto();
		Long modalEditNiveauId = editNiveauId;
		Long modalEditClasseId = editClasseId;
		Long maladieEditEleveId = null;
		if (edit != null) {
			Optional<MaladieEleveListDto> row = plateformeApiService.listMaladies(null, null, null).stream()
					.filter(m -> edit.equals(m.getId()))
					.findFirst();
			if (row.isPresent()) {
				MaladieEleveListDto m = row.get();
				form.setType(m.getType());
				form.setLibelle(m.getLibelle());
				form.setDetails(m.getDetails());
				maladieEditEleveId = m.getEleveId();
				Optional<EleveDto> eleveEdit = tousEleves.stream()
						.filter(e -> m.getEleveId() != null && m.getEleveId().equals(e.getId()))
						.findFirst();
				if (modalEditNiveauId == null && eleveEdit.isPresent()) {
					modalEditNiveauId = eleveEdit.get().getNiveauId();
				}
				if (modalEditClasseId == null && eleveEdit.isPresent()) {
					modalEditClasseId = eleveEdit.get().getClasseId();
				}
				model.addAttribute("maladieEditId", edit);
			}
		}
		if (modalEditNiveauId != null && modalEditClasseId != null) {
			final Long checkEditNiveau = modalEditNiveauId;
			final Long checkEditClasse = modalEditClasseId;
			if (toutesClasses.stream()
					.noneMatch(c -> checkEditNiveau.equals(c.getNiveauId()) && checkEditClasse.equals(c.getId()))) {
				modalEditClasseId = null;
			}
		}
		final Long selectedEditNiveauId = modalEditNiveauId;
		final Long selectedEditClasseId = modalEditClasseId;
		List<ClasseDto> classesEditModal = selectedEditNiveauId == null ? List.of()
				: toutesClasses.stream().filter(cl -> selectedEditNiveauId.equals(cl.getNiveauId())).toList();
		List<EleveDto> elevesEditModal = (selectedEditNiveauId == null || selectedEditClasseId == null) ? List.of()
				: tousEleves.stream()
						.filter(e -> selectedEditNiveauId.equals(e.getNiveauId())
								&& selectedEditClasseId.equals(e.getClasseId()))
						.toList();
		model.addAttribute("modalEditNiveauId", modalEditNiveauId);
		model.addAttribute("modalEditClasseId", modalEditClasseId);
		model.addAttribute("classesEditModal", classesEditModal);
		model.addAttribute("elevesEditModal", elevesEditModal);
		model.addAttribute("maladieEditEleveId", maladieEditEleveId);
		model.addAttribute("maladieForm", form);
		return "educanet/infirmier-maladies";
	}

	@PostMapping("/maladies/create")
	public String create(@RequestParam(name = "eleveId", required = false) Long eleveId,
			@RequestParam(name = "eleveIds", required = false) List<Long> eleveIds,
			@RequestParam(name = "addNiveauId", required = false) Long addNiveauId,
			@RequestParam(name = "addClasseId", required = false) Long addClasseId,
			@RequestParam(name = "selectAllEleves", required = false, defaultValue = "false") boolean selectAllEleves,
			MaladieEleveRequestDto form, RedirectAttributes ra) {
		List<Long> idsToCreate = eleveIds == null ? new ArrayList<>() : new ArrayList<>(eleveIds);
		if (eleveId != null) {
			idsToCreate = List.of(eleveId);
		}
		if (selectAllEleves && addNiveauId != null && addClasseId != null) {
			idsToCreate = plateformeApiService.listEleves(addNiveauId, addClasseId, null).stream()
					.map(EleveDto::getId)
					.toList();
		}
		if (idsToCreate.isEmpty()) {
			ra.addFlashAttribute("successMessage", "Aucun élève sélectionné.");
			return "redirect:/infirmier/maladies";
		}
		for (Long idEleve : idsToCreate) {
			if (isDuplicateMaladieForEleve(idEleve, form)) {
				ra.addFlashAttribute("errorMessage", "Maladie ou allergie est déjà associé à cet élève");
				return "redirect:/infirmier/maladies";
			}
		}
		int created = 0;
		try {
			for (Long idEleve : idsToCreate) {
				plateformeApiService.createEleveMaladie(idEleve, form);
				created++;
			}
		} catch (Exception ex) {
			ra.addFlashAttribute("errorMessage", "Impossible d'ajouter : " + rootCauseMessage(ex));
			return "redirect:/infirmier/maladies";
		}
		ra.addFlashAttribute("successMessage",
				created > 1 ? (created + " entrées ajoutées.") : "Entrée ajoutée.");
		return "redirect:/infirmier/maladies";
	}

	@PostMapping("/maladies/update")
	public String update(@RequestParam Long eleveId, @RequestParam Long id, MaladieEleveRequestDto form,
			RedirectAttributes ra) {
		try {
			plateformeApiService.updateEleveMaladie(eleveId, id, form);
			ra.addFlashAttribute("successMessage", "Entrée modifiée.");
			return "redirect:/infirmier/maladies";
		} catch (Exception ex) {
			ra.addFlashAttribute("errorMessage", "Impossible de modifier : " + rootCauseMessage(ex));
			return "redirect:/infirmier/maladies?edit=" + id + "#modal-modifier-maladie";
		}
	}

	@PostMapping("/maladies/delete")
	public String delete(@RequestParam Long eleveId, @RequestParam Long id, RedirectAttributes ra) {
		try {
			plateformeApiService.deleteEleveMaladie(eleveId, id);
			ra.addFlashAttribute("successMessage", "Entrée supprimée.");
		} catch (Exception ex) {
			ra.addFlashAttribute("errorMessage", "Impossible de supprimer : " + rootCauseMessage(ex));
		}
		return "redirect:/infirmier/maladies";
	}

	private static String rootCauseMessage(Exception ex) {
		Throwable current = ex;
		while (current.getCause() != null) {
			current = current.getCause();
		}
		String message = current.getMessage();
		return (message == null || message.isBlank()) ? "cause inconnue." : message;
	}

	private boolean isDuplicateMaladieForEleve(Long eleveId, MaladieEleveRequestDto form) {
		if (eleveId == null || form == null) {
			return false;
		}
		String type = normalize(form.getType());
		String libelle = normalize(form.getLibelle());
		String details = normalize(form.getDetails());
		return plateformeApiService.listMaladies(null, null, null).stream()
				.anyMatch(m -> Objects.equals(eleveId, m.getEleveId())
						&& normalize(m.getType()).equalsIgnoreCase(type)
						&& normalize(m.getLibelle()).equalsIgnoreCase(libelle)
						&& normalize(m.getDetails()).equalsIgnoreCase(details));
	}

	private static String normalize(String value) {
		return value == null ? "" : value.trim().replaceAll("\\s+", " ");
	}

	private static String nullableQueryParam(Long value) {
		return value == null ? "" : value.toString();
	}
}
