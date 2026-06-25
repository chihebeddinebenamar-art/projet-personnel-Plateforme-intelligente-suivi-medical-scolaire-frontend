package tn.educanet.evenement.controller;

import java.util.List;
import java.util.Locale;
import java.util.Optional;
import java.time.LocalDate;
import java.util.stream.Collectors;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import tn.educanet.evenement.model.ClasseDto;
import tn.educanet.evenement.model.EleveDto;
import tn.educanet.evenement.model.NiveauDto;
import tn.educanet.evenement.service.PlateformeApiService;
import tn.educanet.evenement.service.PlateformeViewService;
@Controller
public class AdminScolariteController {

	private final PlateformeViewService plateformeViewService;
	private final PlateformeApiService plateformeApiService;

	public AdminScolariteController(PlateformeViewService plateformeViewService,
			PlateformeApiService plateformeApiService) {
		this.plateformeViewService = plateformeViewService;
		this.plateformeApiService = plateformeApiService;
	}

	@GetMapping("/gestion-niveaux")
	public String gestionNiveaux(@RequestParam(required = false) String annee, @RequestParam(required = false) String nom,
			@RequestParam(required = false) Long edit, Model model) {
		plateformeViewService.prepareGestionNiveaux(model);
		model.addAttribute("niveaux", plateformeApiService.listNiveaux(annee, nom));
		NiveauDto niveauForm = new NiveauDto();
		if (edit != null) {
			NiveauDto loaded = plateformeApiService.getNiveauById(edit);
			if (loaded != null) {
				niveauForm = loaded;
			}
		}
		model.addAttribute("niveauForm", niveauForm);
		model.addAttribute("niveauDupRowsCsv", niveauDupCsv(plateformeApiService.listNiveaux(null, null)));
		return "gestion-niveaux";
	}

	@GetMapping("/gestion-classes")
	public String gestionClasses(@RequestParam(required = false) Long niveauId, @RequestParam(required = false) String nom,
			@RequestParam(required = false) Long edit, Model model) {
		plateformeViewService.prepareGestionClasses(model);
		model.addAttribute("niveaux", plateformeApiService.listNiveaux(null, null));
		model.addAttribute("classes", plateformeApiService.listClasses(niveauId, nom));
		ClasseDto classeForm = new ClasseDto();
		if (edit != null) {
			ClasseDto loaded = plateformeApiService.getClasseById(edit);
			if (loaded != null) {
				classeForm = loaded;
			}
		}
		model.addAttribute("classeForm", classeForm);
		model.addAttribute("classeDupRowsCsv", classeDupCsv(plateformeApiService.listClasses(null, null)));
		return "gestion-classes";
	}

	@GetMapping("/gestion-eleves")
	public String gestionEleves(@RequestParam(required = false) Long niveauId, @RequestParam(required = false) Long classeId,
			@RequestParam(required = false) String q, @RequestParam(required = false) Long edit,
			@RequestParam(required = false) Long addNiveauId, @RequestParam(required = false) Long addClasseId,
			@RequestParam(required = false) String addMatricule,
			@RequestParam(required = false) LocalDate addDateNaissance, @RequestParam(required = false) String addNom,
			@RequestParam(required = false) String addPrenom, @RequestParam(required = false) String addNumeroParent,
			@RequestParam(required = false) String addEmailParent, @RequestParam(required = false) String addSexe,
			@RequestParam(required = false) Long editNiveauId, @RequestParam(required = false) Long editClasseId,
			@RequestParam(required = false) String editMatricule,
			@RequestParam(required = false) LocalDate editDateNaissance, @RequestParam(required = false) String editNom,
			@RequestParam(required = false) String editPrenom, @RequestParam(required = false) String editNumeroParent,
			@RequestParam(required = false) String editEmailParent, @RequestParam(required = false) String editSexe,
			Model model) {
		plateformeViewService.prepareGestionEleves(model);
		model.addAttribute("niveaux", plateformeApiService.listNiveaux(null, null));
		model.addAttribute("classes", plateformeApiService.listClasses(niveauId, null));
		List<EleveDto> elevesFiltres = plateformeApiService.listEleves(niveauId, classeId, q);
		model.addAttribute("eleves", elevesFiltres);
		List<EleveDto> allEleves = plateformeApiService.listEleves(null, null, null);
		String existingMatriculesCsv = allEleves.stream()
				.map(EleveDto::getMatricule)
				.filter(java.util.Objects::nonNull)
				.map(String::trim)
				.filter(s -> !s.isEmpty())
				.distinct()
				.collect(Collectors.joining(","));
		model.addAttribute("eleveExistingMatriculesCsv", existingMatriculesCsv);
		String existingParentPhonesCsv = allEleves.stream()
				.map(EleveDto::getNumeroParent)
				.filter(java.util.Objects::nonNull)
				.map(s -> s.replaceAll("\\s+", "").trim())
				.filter(s -> !s.isEmpty())
				.distinct()
				.collect(Collectors.joining(","));
		model.addAttribute("eleveExistingParentPhonesCsv", existingParentPhonesCsv);

		List<ClasseDto> toutesClasses = plateformeApiService.listClasses(null, null);

		Long modalAddNiveauId = addNiveauId;
		Long modalAddClasseId = addClasseId;
		if (modalAddNiveauId == null && niveauId != null) {
			modalAddNiveauId = niveauId;
		}
		if (modalAddNiveauId != null && modalAddClasseId == null && classeId != null) {
			final Long checkN = modalAddNiveauId;
			final Long checkC = classeId;
			if (toutesClasses.stream()
					.anyMatch(c -> checkN.equals(c.getNiveauId()) && checkC.equals(c.getId()))) {
				modalAddClasseId = classeId;
			}
		}
		if (modalAddNiveauId != null && modalAddClasseId != null) {
			final Long checkAddN = modalAddNiveauId;
			final Long checkAddC = modalAddClasseId;
			if (toutesClasses.stream()
					.noneMatch(c -> checkAddN.equals(c.getNiveauId()) && checkAddC.equals(c.getId()))) {
				modalAddClasseId = null;
			}
		}
		final Long finalAddNiveauId = modalAddNiveauId;
		List<ClasseDto> classesModalAdd = finalAddNiveauId == null ? List.of()
				: toutesClasses.stream().filter(c -> finalAddNiveauId.equals(c.getNiveauId())).toList();

		EleveDto eleveForm = new EleveDto();
		Long modalEditNiveauId = editNiveauId;
		Long modalEditClasseId = editClasseId;
		if (edit != null) {
			EleveDto loaded = plateformeApiService.getEleveById(edit);
			if (loaded != null) {
				eleveForm = loaded;
				if (modalEditClasseId == null && loaded.getClasseId() != null) {
					modalEditClasseId = loaded.getClasseId();
				}
				if (modalEditNiveauId == null && modalEditClasseId != null) {
					Long cId = modalEditClasseId;
					Optional<ClasseDto> clOpt = toutesClasses.stream().filter(c -> cId.equals(c.getId())).findFirst();
					if (clOpt.isPresent()) {
						modalEditNiveauId = clOpt.get().getNiveauId();
					}
				}
			}
		}
		if (editMatricule != null) {
			eleveForm.setMatricule(editMatricule);
		}
		if (editDateNaissance != null) {
			eleveForm.setDateNaissance(editDateNaissance);
		}
		if (editNom != null) {
			eleveForm.setNom(editNom);
		}
		if (editPrenom != null) {
			eleveForm.setPrenom(editPrenom);
		}
		if (editNumeroParent != null) {
			eleveForm.setNumeroParent(editNumeroParent);
		}
		if (editEmailParent != null) {
			eleveForm.setEmailParent(editEmailParent);
		}
		if (editSexe != null) {
			eleveForm.setSexe(editSexe);
		}
		if (modalEditNiveauId != null && modalEditClasseId != null) {
			final Long checkN = modalEditNiveauId;
			final Long checkC = modalEditClasseId;
			if (toutesClasses.stream()
					.noneMatch(c -> checkN.equals(c.getNiveauId()) && checkC.equals(c.getId()))) {
				modalEditClasseId = null;
			}
		}
		final Long selectedEditNiveauId = modalEditNiveauId;
		List<ClasseDto> classesModalEdit = selectedEditNiveauId == null ? List.of()
				: toutesClasses.stream().filter(c -> selectedEditNiveauId.equals(c.getNiveauId())).toList();

		model.addAttribute("modalAddNiveauId", modalAddNiveauId);
		model.addAttribute("modalAddClasseId", modalAddClasseId);
		model.addAttribute("modalAddMatricule", addMatricule);
		model.addAttribute("modalAddDateNaissance", addDateNaissance);
		model.addAttribute("modalAddNom", addNom);
		model.addAttribute("modalAddPrenom", addPrenom);
		model.addAttribute("modalAddNumeroParent", addNumeroParent);
		model.addAttribute("modalAddEmailParent", addEmailParent);
		model.addAttribute("modalAddSexe", addSexe);
		model.addAttribute("classesModalAdd", classesModalAdd);
		model.addAttribute("modalEditNiveauId", modalEditNiveauId);
		model.addAttribute("modalEditClasseId", modalEditClasseId);
		model.addAttribute("classesModalEdit", classesModalEdit);
		model.addAttribute("eleveForm", eleveForm);
		model.addAttribute("maxEleveDateNaissance", LocalDate.now().minusYears(4));
		return "gestion-eleves";
	}

	@PostMapping("/gestion-niveaux/create")
	public String createNiveau(@ModelAttribute("niveauForm") NiveauDto request, RedirectAttributes redirectAttributes) {
		try {
			plateformeApiService.createNiveau(request);
			redirectAttributes.addFlashAttribute("successMessage", "Niveau ajoute avec succes.");
		} catch (Exception ex) {
			redirectAttributes.addFlashAttribute("errorMessage", mapGestionNiveauxCreateError(ex));
		}
		return "redirect:/gestion-niveaux";
	}

	@PostMapping("/gestion-niveaux/update")
	public String updateNiveau(@RequestParam Long id, @ModelAttribute("niveauForm") NiveauDto request,
			RedirectAttributes redirectAttributes) {
		try {
			plateformeApiService.updateNiveau(id, request);
			redirectAttributes.addFlashAttribute("successMessage", "Niveau modifie avec succes.");
		} catch (Exception ex) {
			redirectAttributes.addFlashAttribute("errorMessage", mapGestionNiveauxCreateError(ex));
		}
		return "redirect:/gestion-niveaux";
	}

	@PostMapping("/gestion-niveaux/delete")
	public String deleteNiveau(@RequestParam Long id, RedirectAttributes redirectAttributes) {
		try {
			plateformeApiService.deleteNiveau(id);
			redirectAttributes.addFlashAttribute("successMessage", "Niveau supprime avec succes.");
		} catch (Exception ex) {
			redirectAttributes.addFlashAttribute("errorMessage", mapGestionNiveauxDeleteError(ex));
		}
		return "redirect:/gestion-niveaux";
	}

	@PostMapping("/gestion-classes/create")
	public String createClasse(@ModelAttribute("classeForm") ClasseDto request, RedirectAttributes redirectAttributes) {
		try {
			plateformeApiService.createClasse(request);
			redirectAttributes.addFlashAttribute("successMessage", "Classe ajoutee avec succes.");
		} catch (Exception ex) {
			redirectAttributes.addFlashAttribute("errorMessage", mapGestionClassesCreateError(ex));
		}
		return "redirect:/gestion-classes";
	}

	@PostMapping("/gestion-classes/update")
	public String updateClasse(@RequestParam Long id, @ModelAttribute("classeForm") ClasseDto request,
			RedirectAttributes redirectAttributes) {
		try {
			plateformeApiService.updateClasse(id, request);
			redirectAttributes.addFlashAttribute("successMessage", "Classe modifiee avec succes.");
		} catch (Exception ex) {
			redirectAttributes.addFlashAttribute("errorMessage", mapGestionClassesCreateError(ex));
		}
		return "redirect:/gestion-classes";
	}

	@PostMapping("/gestion-classes/delete")
	public String deleteClasse(@RequestParam Long id, RedirectAttributes redirectAttributes) {
		try {
			plateformeApiService.deleteClasse(id);
			redirectAttributes.addFlashAttribute("successMessage", "Classe supprimee avec succes.");
		} catch (Exception ex) {
			redirectAttributes.addFlashAttribute("errorMessage", mapGestionClassesDeleteError(ex));
		}
		return "redirect:/gestion-classes";
	}

	@PostMapping("/gestion-eleves/create")
	public String createEleve(@ModelAttribute("eleveForm") EleveDto request, RedirectAttributes redirectAttributes) {
		plateformeApiService.createEleve(request);
		redirectAttributes.addFlashAttribute("successMessage", "Eleve ajoute avec succes.");
		return "redirect:/gestion-eleves";
	}

	@PostMapping("/gestion-eleves/update")
	public String updateEleve(@RequestParam Long id, @ModelAttribute("eleveForm") EleveDto request,
			RedirectAttributes redirectAttributes) {
		plateformeApiService.updateEleve(id, request);
		redirectAttributes.addFlashAttribute("successMessage", "Eleve modifie avec succes.");
		return "redirect:/gestion-eleves";
	}

	@PostMapping("/gestion-eleves/delete")
	public String deleteEleve(@RequestParam Long id, RedirectAttributes redirectAttributes) {
		plateformeApiService.deleteEleve(id);
		redirectAttributes.addFlashAttribute("successMessage", "Eleve supprime avec succes.");
		return "redirect:/gestion-eleves";
	}

	/** Unit separator between id / nom / annee (or niveauId); records joined by RS — safe for typical school names. */
	private static final char DUP_FIELD_SEP = '\u001f';
	private static final char DUP_RECORD_SEP = '\u001e';

	private static String normKey(String s) {
		return s == null ? "" : s.trim().toLowerCase(Locale.ROOT);
	}

	private static String niveauDupCsv(List<NiveauDto> all) {
		if (all == null) {
			return "";
		}
		StringBuilder sb = new StringBuilder();
		for (NiveauDto n : all) {
			if (n == null || n.getId() == null) {
				continue;
			}
			if (sb.length() > 0) {
				sb.append(DUP_RECORD_SEP);
			}
			sb.append(n.getId()).append(DUP_FIELD_SEP)
					.append(normKey(n.getNom())).append(DUP_FIELD_SEP)
					.append(normKey(n.getAnneeScolaire()));
		}
		return sb.toString();
	}

	private static String classeDupCsv(List<ClasseDto> all) {
		if (all == null) {
			return "";
		}
		StringBuilder sb = new StringBuilder();
		for (ClasseDto c : all) {
			if (c == null || c.getId() == null || c.getNiveauId() == null) {
				continue;
			}
			if (sb.length() > 0) {
				sb.append(DUP_RECORD_SEP);
			}
			sb.append(c.getId()).append(DUP_FIELD_SEP)
					.append(normKey(c.getNom())).append(DUP_FIELD_SEP)
					.append(c.getNiveauId());
		}
		return sb.toString();
	}

	private static String mapGestionNiveauxCreateError(Exception ex) {
		String cause = rootCauseMessage(ex);
		String normalized = normKey(cause);
		if (normalized.contains("obligatoire") || normalized.contains("required")
				|| normalized.contains("must not be blank") || normalized.contains("must not be null")) {
			return "Champ obligatoire";
		}
		if (normalized.contains("existe") || normalized.contains("already")
				|| normalized.contains("duplicate") || normalized.contains("unique")) {
			return "Niveau déjà existant";
		}
		return "Niveau déjà existant";
	}

	private static String mapGestionNiveauxDeleteError(Exception ex) {
		String cause = rootCauseMessage(ex);
		String normalized = normKey(cause);
		if (normalized.contains("classe") || normalized.contains("eleve")
				|| normalized.contains("rattache") || normalized.contains("foreign key")
				|| normalized.contains("constraint")) {
			return "Niveau contient déjà des classes et des élèves";
		}
		return "Niveau contient déjà des classes et des élèves";
	}

	private static String mapGestionClassesCreateError(Exception ex) {
		String cause = rootCauseMessage(ex);
		String normalized = normKey(cause);
		if (normalized.contains("obligatoire") || normalized.contains("required")
				|| normalized.contains("must not be blank") || normalized.contains("must not be null")) {
			return "Champ obligatoire";
		}
		if (normalized.contains("existe") || normalized.contains("already")
				|| normalized.contains("duplicate") || normalized.contains("unique")) {
			return "Classe déjà existante";
		}
		return "Classe déjà existante";
	}

	private static String mapGestionClassesDeleteError(Exception ex) {
		String cause = rootCauseMessage(ex);
		String normalized = normKey(cause);
		if (normalized.contains("eleve") || normalized.contains("rattache")
				|| normalized.contains("foreign key") || normalized.contains("constraint")) {
			return "Classe contient déjà des élèves";
		}
		return "Classe contient déjà des élèves";
	}

	private static String rootCauseMessage(Exception ex) {
		Throwable current = ex;
		while (current != null && current.getCause() != null) {
			current = current.getCause();
		}
		if (current == null || current.getMessage() == null) {
			return "";
		}
		return current.getMessage();
	}
}
