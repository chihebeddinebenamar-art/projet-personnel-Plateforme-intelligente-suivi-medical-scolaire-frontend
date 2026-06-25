package tn.educanet.evenement.controller;

import java.util.ArrayList;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import tn.educanet.evenement.model.ClasseDto;
import tn.educanet.evenement.model.ConsultationDto;
import tn.educanet.evenement.model.ConsultationRequestDto;
import tn.educanet.evenement.model.EleveDto;
import tn.educanet.evenement.service.PlateformeApiService;
import tn.educanet.evenement.service.PlateformeViewService;
@Controller
@RequestMapping("/infirmier")
public class InfirmierConsultationsController {

	private final PlateformeViewService plateformeViewService;
	private final PlateformeApiService plateformeApiService;

	public InfirmierConsultationsController(PlateformeViewService plateformeViewService,
			PlateformeApiService plateformeApiService) {
		this.plateformeViewService = plateformeViewService;
		this.plateformeApiService = plateformeApiService;
	}

	@GetMapping("/consultations")
	public String consultations(@RequestParam(required = false) Long niveauId,
			@RequestParam(required = false) Long classeId, @RequestParam(required = false) String q,
			@RequestParam(required = false) Long edit, @RequestParam(required = false) Long addNiveauId,
			@RequestParam(required = false) Long addClasseId, @RequestParam(required = false) Long addEleveId,
			@RequestParam(required = false) Long editNiveauId, @RequestParam(required = false) Long editClasseId,
			Model model) {
		plateformeViewService.prepareConsultations(model);
		model.addAttribute("todayDate", LocalDate.now());
		model.addAttribute("consultations",
				plateformeApiService.listConsultations(null, niveauId, classeId, q));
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

		ConsultationRequestDto form = new ConsultationRequestDto();
		Long modalEditNiveauId = editNiveauId;
		Long modalEditClasseId = editClasseId;
		if (edit != null) {
			Optional<ConsultationDto> cOpt = plateformeApiService.listConsultations(null, null, null, null).stream()
					.filter(c -> edit.equals(c.getId()))
					.findFirst();
			if (cOpt.isPresent()) {
				ConsultationDto c = cOpt.get();
				form.setEleveId(c.getEleveId());
				form.setDateConsultation(c.getDateConsultation());
				form.setTemperature(c.getTemperature());
				form.setVomissement(c.isVomissement());
				form.setDiarrhee(c.isDiarrhee());
				form.setRapport(c.getRapport());
				form.setProchaineConsultation(c.getProchaineConsultation());
				form.setTraitement(c.getTraitement());
				Optional<EleveDto> eleveEdit = tousEleves.stream()
						.filter(e -> c.getEleveId() != null && c.getEleveId().equals(e.getId()))
						.findFirst();
				if (modalEditNiveauId == null && eleveEdit.isPresent()) {
					modalEditNiveauId = eleveEdit.get().getNiveauId();
				}
				if (modalEditClasseId == null && eleveEdit.isPresent()) {
					modalEditClasseId = eleveEdit.get().getClasseId();
				}
				model.addAttribute("consultationEditId", c.getId());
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
		model.addAttribute("consultationForm", form);
		return "educanet/infirmier-consultations";
	}

	@PostMapping("/consultations/create")
	public String create(ConsultationRequestDto form,
			@RequestParam(name = "eleveId", required = false) Long eleveId,
			@RequestParam(name = "eleveIds", required = false) List<Long> eleveIds,
			@RequestParam(name = "addNiveauId", required = false) Long addNiveauId,
			@RequestParam(name = "addClasseId", required = false) Long addClasseId,
			@RequestParam(name = "selectAllEleves", required = false, defaultValue = "false") boolean selectAllEleves,
			RedirectAttributes ra) {
		String validationMessage = validateConsultationForm(form);
		if (validationMessage != null) {
			ra.addFlashAttribute("errorMessage", validationMessage);
			return "redirect:/infirmier/consultations?addNiveauId=" + nullableQueryParam(addNiveauId)
					+ "&addClasseId=" + nullableQueryParam(addClasseId)
					+ "&addEleveId=" + nullableQueryParam(eleveId)
					+ "#modal-nouvelle-consultation";
		}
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
			return "redirect:/infirmier/consultations";
		}
		int created = 0;
		for (Long idEleve : idsToCreate) {
			ConsultationRequestDto one = new ConsultationRequestDto();
			one.setEleveId(idEleve);
			one.setDateConsultation(form.getDateConsultation());
			one.setTemperature(form.getTemperature());
			one.setVomissement(form.getVomissement());
			one.setDiarrhee(form.getDiarrhee());
			one.setRapport(form.getRapport());
			one.setProchaineConsultation(form.getProchaineConsultation());
			one.setTraitement(form.getTraitement());
			plateformeApiService.createConsultation(one);
			created++;
		}
		ra.addFlashAttribute("successMessage",
				created > 1 ? (created + " consultations enregistrées.") : "Consultation enregistrée.");
		return "redirect:/infirmier/consultations";
	}

	@PostMapping("/consultations/update")
	public String update(@RequestParam Long id, ConsultationRequestDto form, RedirectAttributes ra) {
		String validationMessage = validateConsultationForm(form);
		if (validationMessage != null) {
			ra.addFlashAttribute("errorMessage", validationMessage);
			return "redirect:/infirmier/consultations?edit=" + id + "#modal-modifier-consultation";
		}
		plateformeApiService.updateConsultation(id, form);
		ra.addFlashAttribute("successMessage", "Consultation modifiée.");
		return "redirect:/infirmier/consultations";
	}

	@PostMapping("/consultations/delete")
	public String delete(@RequestParam Long id, RedirectAttributes ra) {
		plateformeApiService.deleteConsultation(id);
		ra.addFlashAttribute("successMessage", "Consultation supprimée.");
		return "redirect:/infirmier/consultations";
	}

	private String validateConsultationForm(ConsultationRequestDto form) {
		if (isFutureConsultationDate(form)) {
			return "La date de consultation ne peut pas être dans le futur.";
		}
		if (isTemperatureOutOfRange(form)) {
			return "Température entre 35 et 42";
		}
		if (isNextConsultationDateBeforeConsultationDate(form)) {
			return "Date prochaine consultation après date consultation";
		}
		return null;
	}

	private boolean isFutureConsultationDate(ConsultationRequestDto form) {
		return form != null && form.getDateConsultation() != null
				&& form.getDateConsultation().isAfter(LocalDate.now());
	}

	private boolean isTemperatureOutOfRange(ConsultationRequestDto form) {
		if (form == null || form.getTemperature() == null) {
			return false;
		}
		double temperature = form.getTemperature();
		return temperature < 35.0d || temperature > 42.0d;
	}

	private boolean isNextConsultationDateBeforeConsultationDate(ConsultationRequestDto form) {
		return form != null && form.getDateConsultation() != null && form.getProchaineConsultation() != null
				&& form.getProchaineConsultation().isBefore(form.getDateConsultation());
	}

	private static String nullableQueryParam(Long value) {
		return value == null ? "" : value.toString();
	}
}
