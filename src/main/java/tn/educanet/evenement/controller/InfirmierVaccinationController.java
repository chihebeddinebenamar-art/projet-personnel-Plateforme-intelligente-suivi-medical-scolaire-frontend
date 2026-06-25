package tn.educanet.evenement.controller;

import java.util.Optional;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.HashSet;
import java.util.ArrayList;
import java.util.Locale;
import java.time.LocalDate;
import java.util.Objects;
import java.util.stream.Collectors;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import jakarta.servlet.http.HttpServletResponse;
import tn.educanet.evenement.model.RappelVaccinationDto;
import tn.educanet.evenement.model.RappelVaccinationClasseDto;
import tn.educanet.evenement.model.RappelVaccinationRequestDto;
import tn.educanet.evenement.model.NiveauDto;
import tn.educanet.evenement.model.TypeVaccinRequestDto;
import tn.educanet.evenement.model.VaccinationDto;
import tn.educanet.evenement.model.VaccinationRequestDto;
import tn.educanet.evenement.model.ClasseDto;
import tn.educanet.evenement.model.EleveDto;
import tn.educanet.evenement.model.TypeVaccinDto;
import tn.educanet.evenement.service.PlateformeApiService;
import tn.educanet.evenement.service.PlateformeViewService;

@Controller
@RequestMapping("/infirmier")
public class InfirmierVaccinationController {

	private final PlateformeViewService plateformeViewService;
	private final PlateformeApiService plateformeApiService;

	public InfirmierVaccinationController(PlateformeViewService plateformeViewService,
			PlateformeApiService plateformeApiService) {
		this.plateformeViewService = plateformeViewService;
		this.plateformeApiService = plateformeApiService;
	}

	@GetMapping("/stock-vaccins")
	public String stockVaccins(@RequestParam(required = false) Long edit, Model model) {
		plateformeViewService.prepareStockVaccins(model);
		List<TypeVaccinDto> typesVaccins = plateformeApiService.listTypesVaccins();
		model.addAttribute("typesVaccins", typesVaccins);
		String existingNamesCsv = typesVaccins.stream()
				.map(TypeVaccinDto::getNom)
				.filter(java.util.Objects::nonNull)
				.map(s -> s.trim().toLowerCase(Locale.ROOT))
				.filter(s -> !s.isEmpty())
				.distinct()
				.collect(Collectors.joining(","));
		model.addAttribute("typeVaccinExistingNamesCsv", existingNamesCsv);
		TypeVaccinRequestDto form = new TypeVaccinRequestDto();
		if (edit != null) {
			typesVaccins.stream().filter(t -> edit.equals(t.getId())).findFirst()
					.ifPresent(t -> {
						form.setNom(t.getNom());
						form.setQuantiteInitiale(t.getQuantiteTotale());
					});
			model.addAttribute("typeVaccinEditId", edit);
		}
		model.addAttribute("typeVaccinForm", form);
		return "educanet/infirmier-stock-vaccins";
	}

	@PostMapping("/stock-vaccins/create")
	public String createTypeVaccin(TypeVaccinRequestDto form, RedirectAttributes ra) {
		String submittedName = form.getNom() == null ? "" : form.getNom().trim().toLowerCase(Locale.ROOT);
		boolean duplicate = !submittedName.isEmpty() && plateformeApiService.listTypesVaccins().stream()
				.map(TypeVaccinDto::getNom)
				.filter(java.util.Objects::nonNull)
				.map(s -> s.trim().toLowerCase(Locale.ROOT))
				.anyMatch(submittedName::equals);
		if (duplicate) {
			ra.addFlashAttribute("errorMessage", "Ce nom de vaccin existe déjà.");
			return "redirect:/infirmier/stock-vaccins#modal-nouveau-type-vaccin";
		}
		plateformeApiService.createTypeVaccin(form);
		ra.addFlashAttribute("successMessage", "Type de vaccin créé.");
		return "redirect:/infirmier/stock-vaccins";
	}

	@PostMapping("/stock-vaccins/update")
	public String updateTypeVaccin(@RequestParam Long id, TypeVaccinRequestDto form, RedirectAttributes ra) {
		// Empêche toute modification du nom depuis la modal d'édition : seule la quantité est editable.
		plateformeApiService.listTypesVaccins().stream()
				.filter(t -> id.equals(t.getId()))
				.findFirst()
				.ifPresent(existing -> form.setNom(existing.getNom()));
		plateformeApiService.updateTypeVaccin(id, form);
		ra.addFlashAttribute("successMessage", "Type de vaccin modifié.");
		return "redirect:/infirmier/stock-vaccins";
	}

	@PostMapping("/stock-vaccins/delete")
	public String deleteTypeVaccin(@RequestParam Long id, RedirectAttributes ra) {
		plateformeApiService.deleteTypeVaccin(id);
		ra.addFlashAttribute("successMessage", "Type de vaccin supprimé.");
		return "redirect:/infirmier/stock-vaccins";
	}

	@GetMapping("/rappels-vaccination")
	public String rappelsVaccination(@RequestParam(required = false) Long edit,
			@RequestParam(required = false) Long addNiveauId,
			@RequestParam(required = false) Long editNiveauId, Model model) {
		plateformeViewService.prepareRappelsVaccination(model);
		List<RappelVaccinationDto> rappels = new ArrayList<>(plateformeApiService.listRappelsVaccination());
		List<NiveauDto> niveaux = plateformeApiService.listNiveaux(null, null);
		List<ClasseDto> toutesClasses = plateformeApiService.listClasses(null, null);
		enrichRappelClassesNiveauNom(rappels, toutesClasses, niveaux);
		model.addAttribute("rappels", rappels);
		model.addAttribute("typesVaccins", plateformeApiService.listTypesVaccins());
		model.addAttribute("niveaux", niveaux);

		final Long rappelAddNiveauId = addNiveauId;
		List<ClasseDto> classesRappelModal = rappelAddNiveauId == null ? List.of()
				: toutesClasses.stream().filter(c -> rappelAddNiveauId.equals(c.getNiveauId())).toList();
		model.addAttribute("rappelAddNiveauId", rappelAddNiveauId);
		model.addAttribute("classesRappelModal", classesRappelModal);

		RappelVaccinationRequestDto form = new RappelVaccinationRequestDto();
		Long modalEditNiveauId = editNiveauId;
		if (edit != null) {
			Optional<RappelVaccinationDto> row = rappels.stream()
					.filter(r -> edit.equals(r.getId()))
					.findFirst();
			if (row.isPresent()) {
				RappelVaccinationDto r = row.get();
				form.setDatePrevue(r.getDatePrevue());
				form.setTypeVaccinId(r.getTypeVaccinId());
				form.setRemarque(r.getRemarque());
				if (r.getClasses() != null) {
					form.setClasseIds(r.getClasses().stream().map(c -> c.getId()).toList());
				}
				if (modalEditNiveauId == null && r.getClasses() != null && !r.getClasses().isEmpty()) {
					List<Long> niveauIds = r.getClasses().stream()
							.map(c -> c.getNiveauId())
							.filter(java.util.Objects::nonNull)
							.distinct()
							.toList();
					modalEditNiveauId = niveauIds.size() == 1 ? niveauIds.get(0)
							: r.getClasses().get(0).getNiveauId();
				}
				model.addAttribute("rappelEditId", edit);
			}
		}
		final Long selectedEditNiveauId = modalEditNiveauId;
		List<ClasseDto> classesRappelEditModal = selectedEditNiveauId == null ? List.of()
				: toutesClasses.stream().filter(c -> selectedEditNiveauId.equals(c.getNiveauId())).toList();
		model.addAttribute("rappelEditNiveauId", modalEditNiveauId);
		model.addAttribute("classesRappelEditModal", classesRappelEditModal);
		model.addAttribute("rappelForm", form);
		return "educanet/infirmier-rappels-vaccination";
	}

	@PostMapping("/rappels-vaccination/create")
	public String createRappel(@RequestParam(name = "classeIds", required = false) List<Long> classeIds,
			@RequestParam(name = "addNiveauId", required = false) Long addNiveauId,
			@RequestParam(name = "selectAllClasses", required = false, defaultValue = "false") boolean selectAllClasses,
			RappelVaccinationRequestDto form, RedirectAttributes ra) {
		List<Long> ids = classeIds == null ? new ArrayList<>() : new ArrayList<>(classeIds);
		if (selectAllClasses && addNiveauId != null) {
			ids = plateformeApiService.listClasses(addNiveauId, null).stream().map(ClasseDto::getId).toList();
		}
		form.setClasseIds(ids);
		String validationMessage = validateRappelForm(form);
		if (validationMessage != null) {
			ra.addFlashAttribute("errorMessage", validationMessage);
			return "redirect:/infirmier/rappels-vaccination";
		}
		if (isDuplicateRappel(form, null)) {
			ra.addFlashAttribute("errorMessage", "Rappel déjà créé");
			return "redirect:/infirmier/rappels-vaccination";
		}
		try {
			plateformeApiService.createRappelVaccination(form);
			ra.addFlashAttribute("successMessage", "Rappel créé.");
		} catch (Exception ex) {
			ra.addFlashAttribute("errorMessage", mapRappelCreateUpdateError(ex));
		}
		return "redirect:/infirmier/rappels-vaccination";
	}

	@PostMapping("/rappels-vaccination/update")
	public String updateRappel(@RequestParam Long id,
			@RequestParam(name = "classeIds", required = false) List<Long> classeIds,
			@RequestParam(name = "editNiveauId", required = false) Long editNiveauId,
			@RequestParam(name = "selectAllClasses", required = false, defaultValue = "false") boolean selectAllClasses,
			RappelVaccinationRequestDto form, RedirectAttributes ra) {
		List<Long> ids = classeIds == null ? new ArrayList<>() : new ArrayList<>(classeIds);
		if (selectAllClasses && editNiveauId != null) {
			ids = plateformeApiService.listClasses(editNiveauId, null).stream().map(ClasseDto::getId).toList();
		}
		form.setClasseIds(ids);
		String validationMessage = validateRappelForm(form);
		if (validationMessage != null) {
			ra.addFlashAttribute("errorMessage", validationMessage);
			return "redirect:/infirmier/rappels-vaccination";
		}
		if (isDuplicateRappel(form, id)) {
			ra.addFlashAttribute("errorMessage", "Rappel déjà créé");
			return "redirect:/infirmier/rappels-vaccination";
		}
		try {
			plateformeApiService.updateRappelVaccination(id, form);
			ra.addFlashAttribute("successMessage", "Rappel modifié.");
		} catch (Exception ex) {
			ra.addFlashAttribute("errorMessage", mapRappelCreateUpdateError(ex));
		}
		return "redirect:/infirmier/rappels-vaccination";
	}

	@PostMapping("/rappels-vaccination/delete")
	public String deleteRappel(@RequestParam Long id, RedirectAttributes ra) {
		Optional<RappelVaccinationDto> rappel = plateformeApiService.listRappelsVaccination().stream()
				.filter(r -> id.equals(r.getId()))
				.findFirst();
		// Suppression autorisée tant que la date prévue n'est pas dépassée (aujourd'hui ou futur).
		// Bloquée uniquement si la date du rappel est strictement avant aujourd'hui.
		if (rappel.isPresent() && rappel.get().getDatePrevue() != null
				&& LocalDate.now().isAfter(rappel.get().getDatePrevue())) {
			ra.addFlashAttribute("errorMessage", "Rappel deja envoyer , suppression impossible");
			return "redirect:/infirmier/rappels-vaccination";
		}
		try {
			plateformeApiService.deleteRappelVaccination(id);
			ra.addFlashAttribute("successMessage", "Rappel supprimé.");
		} catch (Exception ex) {
			ra.addFlashAttribute("errorMessage", mapRappelDeleteError(ex));
		}
		return "redirect:/infirmier/rappels-vaccination";
	}

	@GetMapping("/vaccinations")
	public String vaccinations(@RequestParam(required = false) Long niveauId,
			@RequestParam(required = false) Long classeId, @RequestParam(required = false) Long typeVaccinId,
			@RequestParam(required = false) String q, @RequestParam(required = false) String numeroLot,
			@RequestParam(required = false) Long edit, @RequestParam(required = false) Long addNiveauId,
			@RequestParam(required = false) Long addClasseId, @RequestParam(required = false) Long addTypeVaccinId,
			@RequestParam(required = false) Long addEleveId,
			@RequestParam(required = false) String addNumeroLot,
			@RequestParam(required = false) LocalDate addDatePrevue,
			@RequestParam(required = false) Long editNiveauId, @RequestParam(required = false) Long editClasseId, Model model,
			HttpServletResponse response) {
		response.setHeader("Cache-Control", "no-cache, no-store, must-revalidate");
		response.setHeader("Pragma", "no-cache");
		plateformeViewService.prepareVaccinations(model);
		model.addAttribute("vaccinations",
				plateformeApiService.listVaccinations(null, niveauId, classeId, typeVaccinId, q, numeroLot));
		List<TypeVaccinDto> typesVaccins = plateformeApiService.listTypesVaccins();
		model.addAttribute("typesVaccins", typesVaccins);
		model.addAttribute("niveaux", plateformeApiService.listNiveaux(null, null));
		model.addAttribute("classes", plateformeApiService.listClasses(niveauId, null));
		List<ClasseDto> toutesClasses = plateformeApiService.listClasses(null, null);
		List<EleveDto> tousEleves = plateformeApiService.listEleves(null, null, null);
		model.addAttribute("tousEleves", tousEleves);
		List<VaccinationDto> toutesVaccinations = plateformeApiService.listVaccinations(null, null, null, null, null, null);
		String existingKeysCsv = toutesVaccinations.stream()
				.filter(v -> v.getEleveId() != null && v.getTypeVaccinId() != null)
				.map(v -> v.getEleveId() + ":" + v.getTypeVaccinId())
				.distinct()
				.collect(Collectors.joining(","));
		model.addAttribute("vaccinationExistingKeysCsv", existingKeysCsv);
		String existingLotsCsv = toutesVaccinations.stream()
				.map(VaccinationDto::getNumeroLot)
				.filter(java.util.Objects::nonNull)
				.map(String::trim)
				.filter(s -> !s.isEmpty())
				.distinct()
				.collect(Collectors.joining(","));
		model.addAttribute("vaccinationExistingLotsCsv", existingLotsCsv);
		Long modalTypeVaccinId = addTypeVaccinId;
		if (modalTypeVaccinId == null && !typesVaccins.isEmpty()) {
			modalTypeVaccinId = typesVaccins.get(0).getId();
		}
		final Long selectedModalTypeVaccinId = modalTypeVaccinId;
		Set<String> existingKeys = new HashSet<>(toutesVaccinations.stream()
				.filter(v -> v.getEleveId() != null && v.getTypeVaccinId() != null)
				.map(v -> v.getEleveId() + ":" + v.getTypeVaccinId())
				.toList());
		List<ClasseDto> classesModal = addNiveauId == null ? List.of()
				: toutesClasses.stream().filter(c -> addNiveauId.equals(c.getNiveauId())).toList();
		List<EleveDto> elevesModal = (addNiveauId == null || addClasseId == null) ? List.of()
				: tousEleves.stream()
						.filter(e -> addNiveauId.equals(e.getNiveauId()) && addClasseId.equals(e.getClasseId()))
						.toList();
		Set<Long> modalVaccinatedEleveIds = selectedModalTypeVaccinId == null ? Set.of()
				: toutesVaccinations.stream()
						.filter(v -> selectedModalTypeVaccinId.equals(v.getTypeVaccinId()) && v.getEleveId() != null)
						.map(VaccinationDto::getEleveId)
						.collect(Collectors.toSet());
		model.addAttribute("modalNiveauId", addNiveauId);
		model.addAttribute("modalClasseId", addClasseId);
		model.addAttribute("modalTypeVaccinId", modalTypeVaccinId);
		model.addAttribute("modalAddDatePrevue", addDatePrevue);
		model.addAttribute("modalAddNumeroLot", addNumeroLot);
		model.addAttribute("classesModal", classesModal);
		model.addAttribute("elevesModal", elevesModal);
		model.addAttribute("modalVaccinatedEleveIds", modalVaccinatedEleveIds);
		Long modalAddEleveId = InfirmierModalAddEleveSupport.resolveModalAddEleveId(addEleveId, elevesModal);
		InfirmierModalAddEleveSupport.putHealthRemarksInModel(modalAddEleveId, plateformeApiService, model);
		VaccinationRequestDto form = new VaccinationRequestDto();
		Long modalEditNiveauId = editNiveauId;
		Long modalEditClasseId = editClasseId;
		if (edit != null) {
			Optional<VaccinationDto> v = findVaccination(edit);
			if (v.isPresent()) {
				VaccinationDto x = v.get();
				form.setEleveId(x.getEleveId());
				form.setTypeVaccinId(x.getTypeVaccinId());
				form.setDateVaccination(x.getDateVaccination());
				form.setDatePrevue(x.getDatePrevue());
				form.setNumeroLot(x.getNumeroLot());
				form.setStatus(x.getStatus());
				Optional<EleveDto> eleveEdit = tousEleves.stream()
						.filter(e -> x.getEleveId() != null && x.getEleveId().equals(e.getId()))
						.findFirst();
				if (modalEditNiveauId == null && eleveEdit.isPresent()) {
					modalEditNiveauId = eleveEdit.get().getNiveauId();
				}
				if (modalEditClasseId == null && eleveEdit.isPresent()) {
					modalEditClasseId = eleveEdit.get().getClasseId();
				}
				model.addAttribute("vaccinationEditId", x.getId());
			}
		}
		final Long selectedEditNiveauId = modalEditNiveauId;
		final Long selectedEditClasseId = modalEditClasseId;
		List<ClasseDto> classesEditModal = selectedEditNiveauId == null ? List.of()
				: toutesClasses.stream().filter(c -> selectedEditNiveauId.equals(c.getNiveauId())).toList();
		List<EleveDto> elevesEditModal = (selectedEditNiveauId == null || selectedEditClasseId == null) ? List.of()
				: tousEleves.stream()
						.filter(e -> selectedEditNiveauId.equals(e.getNiveauId())
								&& selectedEditClasseId.equals(e.getClasseId()))
						.toList();
		model.addAttribute("modalEditNiveauId", modalEditNiveauId);
		model.addAttribute("modalEditClasseId", modalEditClasseId);
		model.addAttribute("classesEditModal", classesEditModal);
		model.addAttribute("elevesEditModal", elevesEditModal);
		model.addAttribute("vaccinationForm", form);
		return "educanet/infirmier-vaccinations";
	}

	/**
	 * Complète {@code niveauNom} / {@code niveauId} sur les classes d’un rappel si le SOAP ne les renvoie pas.
	 */
	private static void enrichRappelClassesNiveauNom(List<RappelVaccinationDto> rappels, List<ClasseDto> toutesClasses,
			List<NiveauDto> niveaux) {
		if (rappels == null || rappels.isEmpty()) {
			return;
		}
		Map<Long, ClasseDto> classeParId = toutesClasses == null ? Map.of()
				: toutesClasses.stream()
						.filter(c -> c != null && c.getId() != null)
						.collect(Collectors.toMap(ClasseDto::getId, c -> c, (a, b) -> a));
		Map<Long, String> nomNiveauParId = niveaux == null ? Map.of()
				: niveaux.stream()
						.filter(n -> n != null && n.getId() != null && n.getNom() != null && !n.getNom().isBlank())
						.collect(Collectors.toMap(NiveauDto::getId, NiveauDto::getNom, (a, b) -> a));
		for (RappelVaccinationDto r : rappels) {
			if (r == null || r.getClasses() == null) {
				continue;
			}
			for (RappelVaccinationClasseDto cl : r.getClasses()) {
				if (cl == null) {
					continue;
				}
				ClasseDto cd = cl.getId() != null ? classeParId.get(cl.getId()) : null;
				if (cd != null) {
					if (cl.getNiveauId() == null && cd.getNiveauId() != null) {
						cl.setNiveauId(cd.getNiveauId());
					}
					if ((cl.getNiveauNom() == null || cl.getNiveauNom().isBlank())
							&& cd.getNiveauNom() != null && !cd.getNiveauNom().isBlank()) {
						cl.setNiveauNom(cd.getNiveauNom());
					}
				}
				if ((cl.getNiveauNom() == null || cl.getNiveauNom().isBlank()) && cl.getNiveauId() != null) {
					String nn = nomNiveauParId.get(cl.getNiveauId());
					if (nn != null) {
						cl.setNiveauNom(nn);
					}
				}
			}
		}
	}

	private Optional<VaccinationDto> findVaccination(Long id) {
		return plateformeApiService.listVaccinations(null, null, null, null, null, null).stream()
				.filter(v -> id.equals(v.getId())).findFirst();
	}

	private String validateRappelForm(RappelVaccinationRequestDto form) {
		if (form == null || form.getDatePrevue() == null || form.getTypeVaccinId() == null
				|| form.getClasseIds() == null || form.getClasseIds().isEmpty()) {
			return "Champ obligatoire";
		}
		if (form.getDatePrevue().isBefore(LocalDate.now())) {
			return "Date invalide : la date ne peut pas être antérieure à la date actuelle";
		}
		return null;
	}

	private boolean isDuplicateRappel(RappelVaccinationRequestDto form, Long currentId) {
		if (form == null || form.getDatePrevue() == null || form.getTypeVaccinId() == null
				|| form.getClasseIds() == null || form.getClasseIds().isEmpty()) {
			return false;
		}
		Set<Long> classeIds = new HashSet<>(form.getClasseIds());
		return plateformeApiService.listRappelsVaccination().stream()
				.filter(r -> currentId == null || !Objects.equals(currentId, r.getId()))
				.anyMatch(r -> Objects.equals(r.getTypeVaccinId(), form.getTypeVaccinId())
						&& Objects.equals(r.getDatePrevue(), form.getDatePrevue())
						&& classeIds.equals(toClasseIdSet(r)));
	}

	private static Set<Long> toClasseIdSet(RappelVaccinationDto rappel) {
		if (rappel == null || rappel.getClasses() == null) {
			return Set.of();
		}
		return rappel.getClasses().stream()
				.map(RappelVaccinationClasseDto::getId)
				.filter(Objects::nonNull)
				.collect(Collectors.toSet());
	}

	private static String mapRappelCreateUpdateError(Exception ex) {
		String normalized = rootCauseMessage(ex).toLowerCase(Locale.ROOT);
		if (normalized.contains("obligatoire") || normalized.contains("required")
				|| normalized.contains("must not be null") || normalized.contains("must not be blank")) {
			return "Champ obligatoire";
		}
		if (normalized.contains("already") || normalized.contains("existe")
				|| normalized.contains("duplicate") || normalized.contains("unique")) {
			return "Rappel déjà créé";
		}
		if (normalized.contains("date") && (normalized.contains("before") || normalized.contains("antérieur")
				|| normalized.contains("invalid") || normalized.contains("passe"))) {
			return "Date invalide : la date ne peut pas être antérieure à la date actuelle";
		}
		return "Rappel déjà créé";
	}

	private static String mapRappelDeleteError(Exception ex) {
		String normalized = rootCauseMessage(ex).toLowerCase(Locale.ROOT);
		if (normalized.contains("envoy") || normalized.contains("sent")
				|| normalized.contains("impossible") || normalized.contains("forbidden")) {
			return "Rappel déjà envoyé, suppression impossible";
		}
		return "Rappel déjà envoyé, suppression impossible";
	}

	private static String rootCauseMessage(Exception ex) {
		Throwable current = ex;
		while (current != null && current.getCause() != null) {
			current = current.getCause();
		}
		return current == null || current.getMessage() == null ? "" : current.getMessage();
	}

	@PostMapping("/vaccinations/create")
	public String createVaccination(VaccinationRequestDto form, RedirectAttributes ra) {
		String requiredErr = validateVaccinationRequired(form);
		if (requiredErr != null) {
			ra.addFlashAttribute("errorMessage", requiredErr);
			return "redirect:/infirmier/vaccinations";
		}
		if (isDuplicateVaccination(form, null)) {
			ra.addFlashAttribute("errorMessage", "vaccin déjà existe");
			return "redirect:/infirmier/vaccinations";
		}
		String err = validateVaccinationDates(form);
		if (err != null) {
			ra.addFlashAttribute("errorMessage", err);
			return "redirect:/infirmier/vaccinations";
		}
		try {
			plateformeApiService.createVaccination(form);
			ra.addFlashAttribute("successMessage", "Vaccination enregistrée.");
		} catch (Exception ex) {
			ra.addFlashAttribute("errorMessage", mapVaccinationCreateUpdateError(ex));
		}
		return "redirect:/infirmier/vaccinations";
	}

	@PostMapping("/vaccinations/update")
	public String updateVaccination(@RequestParam Long id, VaccinationRequestDto form, RedirectAttributes ra) {
		String requiredErr = validateVaccinationRequired(form);
		if (requiredErr != null) {
			ra.addFlashAttribute("errorMessage", requiredErr);
			return "redirect:/infirmier/vaccinations";
		}
		if (isDuplicateVaccination(form, id)) {
			ra.addFlashAttribute("errorMessage", "vaccin déjà existe");
			return "redirect:/infirmier/vaccinations";
		}
		String err = validateVaccinationDates(form);
		if (err != null) {
			ra.addFlashAttribute("errorMessage", err);
			return "redirect:/infirmier/vaccinations";
		}
		try {
			plateformeApiService.updateVaccination(id, form);
			ra.addFlashAttribute("successMessage", "Vaccination modifiée.");
		} catch (Exception ex) {
			ra.addFlashAttribute("errorMessage", mapVaccinationCreateUpdateError(ex));
		}
		return "redirect:/infirmier/vaccinations";
	}

	/**
	 * Règles dates / statut côté serveur (sans JavaScript sur le formulaire).
	 */
	private static String validateVaccinationDates(VaccinationRequestDto form) {
		if (isDateVaccinationRequiredForStatus(form.getStatus()) && form.getDateVaccination() == null) {
			return "La date de vaccination est obligatoire lorsque le statut est « Vacciné ».";
		}
		if (form.getDatePrevue() != null && form.getDateVaccination() != null
				&& form.getDateVaccination().isBefore(form.getDatePrevue())) {
			return "La date de vaccination doit être supérieure ou égale à la date prévue.";
		}
		return null;
	}

	/** Statuts pour lesquels la date de vaccination peut être absente. */
	private static boolean isDateVaccinationRequiredForStatus(String status) {
		if (status == null || status.isBlank()) {
			return true;
		}
		String s = status.trim().toUpperCase();
		return !"EN_ATTENTE".equals(s) && !"MANQUANT".equals(s);
	}

	@PostMapping("/vaccinations/delete")
	public String deleteVaccination(@RequestParam Long id, RedirectAttributes ra) {
		try {
			plateformeApiService.deleteVaccination(id);
			ra.addFlashAttribute("successMessage", "Vaccination supprimée.");
		} catch (Exception ex) {
			ra.addFlashAttribute("errorMessage", mapVaccinationDeleteError(ex));
		}
		return "redirect:/infirmier/vaccinations";
	}

	private static String validateVaccinationRequired(VaccinationRequestDto form) {
		if (form == null || form.getEleveId() == null || form.getTypeVaccinId() == null) {
			return "champs obligatoire est vide";
		}
		return null;
	}

	private boolean isDuplicateVaccination(VaccinationRequestDto form, Long currentId) {
		if (form == null || form.getEleveId() == null || form.getTypeVaccinId() == null) {
			return false;
		}
		return plateformeApiService.listVaccinations(null, null, null, null, null, null).stream()
				.filter(v -> currentId == null || !Objects.equals(currentId, v.getId()))
				.anyMatch(v -> Objects.equals(v.getEleveId(), form.getEleveId())
						&& Objects.equals(v.getTypeVaccinId(), form.getTypeVaccinId()));
	}

	private static String mapVaccinationCreateUpdateError(Exception ex) {
		String normalized = rootCauseMessage(ex).toLowerCase(Locale.ROOT);
		if (normalized.contains("obligatoire") || normalized.contains("required")
				|| normalized.contains("must not be null") || normalized.contains("must not be blank")) {
			return "champs obligatoire est vide";
		}
		if (normalized.contains("existe") || normalized.contains("already")
				|| normalized.contains("duplicate") || normalized.contains("unique")) {
			return "vaccin déjà existe";
		}
		return "vaccin déjà existe";
	}

	private static String mapVaccinationDeleteError(Exception ex) {
		String normalized = rootCauseMessage(ex).toLowerCase(Locale.ROOT);
		if (normalized.contains("dossier") || normalized.contains("eleve")
				|| normalized.contains("foreign key") || normalized.contains("constraint")
				|| normalized.contains("linked") || normalized.contains("lié")) {
			return "Impossible de supprimer : ce vaccin est déjà lié à des dossiers élèves.";
		}
		return "Impossible de supprimer : ce vaccin est déjà lié à des dossiers élèves.";
	}
}
