package tn.educanet.evenement.controller;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import tn.educanet.evenement.model.AccidentDto;
import tn.educanet.evenement.model.AccidentRequestDto;
import tn.educanet.evenement.model.ClasseDto;
import tn.educanet.evenement.model.EleveDto;
import tn.educanet.evenement.service.PlateformeApiService;
import tn.educanet.evenement.service.PlateformeViewService;
@Controller
@RequestMapping("/infirmier")
public class InfirmierAccidentsController {

	private final PlateformeViewService plateformeViewService;
	private final PlateformeApiService plateformeApiService;

	public InfirmierAccidentsController(PlateformeViewService plateformeViewService,
			PlateformeApiService plateformeApiService) {
		this.plateformeViewService = plateformeViewService;
		this.plateformeApiService = plateformeApiService;
	}

	@GetMapping("/accidents")
	public String accidents(@RequestParam(required = false) Long niveauId,
			@RequestParam(required = false) Long classeId, @RequestParam(required = false) String q,
			@RequestParam(required = false) Long edit, @RequestParam(required = false) Long addNiveauId,
			@RequestParam(required = false) Long addClasseId, @RequestParam(required = false) Long addEleveId,
			@RequestParam(required = false) Long editNiveauId, @RequestParam(required = false) Long editClasseId,
			Model model) {
		plateformeViewService.prepareAccidents(model);
		model.addAttribute("accidents", plateformeApiService.listAccidents(null, niveauId, classeId, q));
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
		Long modalAddEleveId = InfirmierModalAddEleveSupport.resolveModalAddEleveId(addEleveId, elevesModal);
		InfirmierModalAddEleveSupport.putHealthRemarksInModel(modalAddEleveId, plateformeApiService, model);

		AccidentRequestDto form = new AccidentRequestDto();
		Long modalEditNiveauId = editNiveauId;
		Long modalEditClasseId = editClasseId;
		if (edit != null) {
			Optional<AccidentDto> aOpt = plateformeApiService.listAccidents(null, null, null, null).stream()
					.filter(a -> edit.equals(a.getId()))
					.findFirst();
			if (aOpt.isPresent()) {
				AccidentDto a = aOpt.get();
				form.setEleveId(a.getEleveId());
				form.setDateAccident(a.getDateAccident());
				form.setDescription(a.getDescription());
				form.setDiagnostic(a.getDiagnostic());
				form.setTraitement(a.getTraitement());
				form.setEtat(a.getEtat());
				Optional<EleveDto> eleveEdit = tousEleves.stream()
						.filter(e -> a.getEleveId() != null && a.getEleveId().equals(e.getId()))
						.findFirst();
				if (modalEditNiveauId == null && eleveEdit.isPresent()) {
					modalEditNiveauId = eleveEdit.get().getNiveauId();
				}
				if (modalEditClasseId == null && eleveEdit.isPresent()) {
					modalEditClasseId = eleveEdit.get().getClasseId();
				}
				model.addAttribute("accidentEditId", a.getId());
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
		model.addAttribute("accidentForm", form);
		return "educanet/infirmier-accidents";
	}

	@PostMapping("/accidents/create")
	public String create(AccidentRequestDto form,
			@RequestParam(name = "eleveId", required = false) Long eleveId,
			@RequestParam(name = "eleveIds", required = false) List<Long> eleveIds,
			@RequestParam(name = "addNiveauId", required = false) Long addNiveauId,
			@RequestParam(name = "addClasseId", required = false) Long addClasseId,
			@RequestParam(name = "selectAllEleves", required = false, defaultValue = "false") boolean selectAllEleves,
			RedirectAttributes ra) {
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
			return "redirect:/infirmier/accidents";
		}
		int created = 0;
		for (Long idEleve : idsToCreate) {
			AccidentRequestDto one = new AccidentRequestDto();
			one.setEleveId(idEleve);
			one.setDateAccident(form.getDateAccident());
			one.setDescription(form.getDescription());
			one.setDiagnostic(form.getDiagnostic());
			one.setTraitement(form.getTraitement());
			one.setEtat(form.getEtat());
			plateformeApiService.createAccident(one);
			created++;
		}
		ra.addFlashAttribute("successMessage",
				created > 1 ? (created + " fiches enregistrées.") : "Fiche enregistrée.");
		return "redirect:/infirmier/accidents";
	}

	@PostMapping("/accidents/update")
	public String update(@RequestParam Long id, AccidentRequestDto form, RedirectAttributes ra) {
		plateformeApiService.updateAccident(id, form);
		ra.addFlashAttribute("successMessage", "Fiche modifiée.");
		return "redirect:/infirmier/accidents";
	}

	@PostMapping("/accidents/delete")
	public String delete(@RequestParam Long id, RedirectAttributes ra) {
		plateformeApiService.deleteAccident(id);
		ra.addFlashAttribute("successMessage", "Fiche supprimée.");
		return "redirect:/infirmier/accidents";
	}
}
