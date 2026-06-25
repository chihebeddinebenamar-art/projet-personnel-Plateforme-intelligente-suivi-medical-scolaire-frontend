package tn.educanet.evenement.controller;

import java.util.Arrays;
import java.util.Base64;
import java.util.List;

import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import org.springframework.web.util.UriComponentsBuilder;

import tn.educanet.evenement.model.CarnetNumeriqueImageDto;
import tn.educanet.evenement.model.MaladieEleveRequestDto;
import tn.educanet.evenement.service.PlateformeApiService;
import tn.educanet.evenement.service.PlateformeViewService;

/**
 * Carnet médical d'un élève depuis l'administration : page dédiée (layout admin), sans liste
 * d'élèves ni navigation vers l'espace infirmier.
 */
@Controller
public class AdminCarnetEleveController {

	private final PlateformeViewService plateformeViewService;
	private final PlateformeApiService plateformeApiService;

	public AdminCarnetEleveController(PlateformeViewService plateformeViewService,
			PlateformeApiService plateformeApiService) {
		this.plateformeViewService = plateformeViewService;
		this.plateformeApiService = plateformeApiService;
	}

	@GetMapping("/gestion-eleves/carnet")
	public String carnetEleveAdmin(@RequestParam(required = false) Long eleveId,
			@RequestParam(required = false) Long niveauId,
			@RequestParam(required = false) Long classeId,
			@RequestParam(required = false) String q,
			@RequestParam(required = false) Long editMaladieId,
			Model model,
			RedirectAttributes ra) {
		if (eleveId == null) {
			ra.addFlashAttribute("errorMessage", "Veuillez choisir un élève pour ouvrir son carnet.");
			return "redirect:/gestion-eleves";
		}
		plateformeViewService.prepareCarnetEleveAdmin(model);
		model.addAttribute("fiche", plateformeApiService.ficheMedicale(eleveId));
		model.addAttribute("carnetImageUrl", "/gestion-eleves/carnet/eleve/" + eleveId + "/carnet-numerique/image");

		MaladieEleveRequestDto maladieForm = new MaladieEleveRequestDto();
		if (editMaladieId != null) {
			plateformeApiService.listMaladiesByEleve(eleveId).stream()
					.filter(m -> editMaladieId.equals(m.getId()))
					.findFirst()
					.ifPresent(m -> {
						maladieForm.setType(m.getType());
						maladieForm.setLibelle(m.getLibelle());
						maladieForm.setDetails(m.getDetails());
					});
			model.addAttribute("maladieEditId", editMaladieId);
		}
		model.addAttribute("maladieForm", maladieForm);
		return "admin-carnet-eleve";
	}

	@GetMapping(value = "/gestion-eleves/carnet/eleve/{eleveId}/carnet-numerique/image", produces = MediaType.ALL_VALUE)
	public ResponseEntity<byte[]> adminCarnetImage(@PathVariable Long eleveId,
			@RequestParam(required = false) Long photoId) {
		CarnetNumeriqueImageDto img = plateformeApiService.getCarnetNumeriqueImage(eleveId, photoId);
		if (img == null || img.getData() == null || img.getData().length == 0) {
			return ResponseEntity.notFound().build();
		}
		String ct = img.getContentType();
		return ResponseEntity.ok()
				.contentType(MediaType.parseMediaType(ct != null && !ct.isBlank() ? ct : "application/octet-stream"))
				.body(img.getData());
	}

	@PostMapping("/gestion-eleves/carnet/maladie")
	public String addMaladie(@RequestParam Long eleveId,
			@RequestParam(required = false) Long niveauId,
			@RequestParam(required = false) Long classeId,
			@RequestParam(required = false) String q,
			MaladieEleveRequestDto form,
			RedirectAttributes ra) {
		plateformeApiService.createEleveMaladie(eleveId, form);
		ra.addFlashAttribute("successMessage", "Allergie / maladie ajoutée.");
		return redirectAdminCarnet(eleveId, niveauId, classeId, q, "maladies", null);
	}

	@PostMapping("/gestion-eleves/carnet/maladie/update")
	public String updateMaladie(@RequestParam Long eleveId,
			@RequestParam Long id,
			@RequestParam(required = false) Long niveauId,
			@RequestParam(required = false) Long classeId,
			@RequestParam(required = false) String q,
			MaladieEleveRequestDto form,
			RedirectAttributes ra) {
		plateformeApiService.updateEleveMaladie(eleveId, id, form);
		ra.addFlashAttribute("successMessage", "Entrée modifiée.");
		return redirectAdminCarnet(eleveId, niveauId, classeId, q, "maladies", null);
	}

	@PostMapping("/gestion-eleves/carnet/maladie/delete")
	public String deleteMaladie(@RequestParam Long eleveId,
			@RequestParam Long id,
			@RequestParam(required = false) Long niveauId,
			@RequestParam(required = false) Long classeId,
			@RequestParam(required = false) String q,
			RedirectAttributes ra) {
		plateformeApiService.deleteEleveMaladie(eleveId, id);
		ra.addFlashAttribute("successMessage", "Entrée supprimée.");
		return redirectAdminCarnet(eleveId, niveauId, classeId, q, "maladies", null);
	}

	@PostMapping("/gestion-eleves/carnet/carnet-upload")
	public String uploadCarnet(@RequestParam Long eleveId,
			@RequestParam(required = false) Long niveauId,
			@RequestParam(required = false) Long classeId,
			@RequestParam(required = false) String q,
			@RequestParam(value = "file", required = false) MultipartFile[] files,
			@RequestParam(required = false) String description,
			RedirectAttributes ra) throws Exception {
		List<MultipartFile> uploaded = Arrays.stream(files != null ? files : new MultipartFile[0])
				.filter(f -> f != null && !f.isEmpty())
				.toList();
		if (!uploaded.isEmpty()) {
			for (int i = 0; i < uploaded.size(); i++) {
				MultipartFile file = uploaded.get(i);
				String ct = (file.getContentType() != null && !file.getContentType().isBlank())
						? file.getContentType()
						: "application/octet-stream";
				String b64 = Base64.getEncoder().encodeToString(file.getBytes());
				String payload = "data:" + ct + ";base64," + b64;
				boolean last = (i == uploaded.size() - 1);
				plateformeApiService.uploadCarnetNumerique(eleveId, payload, last ? description : null);
			}
			ra.addFlashAttribute("successMessage",
					uploaded.size() > 1 ? uploaded.size() + " photos du carnet importées." : "Carnet numérique importé.");
		} else if (plateformeApiService.isCarnetNumeriquePresent(eleveId)) {
			plateformeApiService.uploadCarnetNumerique(eleveId, null, description != null ? description : "");
			ra.addFlashAttribute("successMessage", "Description du carnet mise à jour.");
		}
		return redirectAdminCarnet(eleveId, niveauId, classeId, q, "carnet", null);
	}

	@PostMapping("/gestion-eleves/carnet/carnet-delete")
	public String deleteCarnet(@RequestParam Long eleveId,
			@RequestParam(required = false) Long niveauId,
			@RequestParam(required = false) Long classeId,
			@RequestParam(required = false) String q,
			RedirectAttributes ra) {
		plateformeApiService.deleteCarnetNumerique(eleveId);
		ra.addFlashAttribute("successMessage", "Photos du carnet supprimées.");
		return redirectAdminCarnet(eleveId, niveauId, classeId, q, "carnet", null);
	}

	@PostMapping("/gestion-eleves/carnet/carnet-photo-delete")
	public String deleteCarnetPhoto(@RequestParam Long eleveId,
			@RequestParam Long photoId,
			@RequestParam(required = false) Long niveauId,
			@RequestParam(required = false) Long classeId,
			@RequestParam(required = false) String q,
			RedirectAttributes ra) {
		try {
			plateformeApiService.deleteCarnetNumeriquePhoto(eleveId, photoId);
			ra.addFlashAttribute("successMessage", "Photo supprimée.");
		} catch (Exception ex) {
			ra.addFlashAttribute("errorMessage", "Suppression de la photo impossible.");
		}
		return redirectAdminCarnet(eleveId, niveauId, classeId, q, "carnet", null);
	}

	private static String redirectAdminCarnet(long eleveId, Long niveauId, Long classeId, String q, String tab,
			Long editMaladieId) {
		UriComponentsBuilder b = UriComponentsBuilder.fromPath("/gestion-eleves/carnet").queryParam("eleveId", eleveId);
		if (niveauId != null) {
			b.queryParam("niveauId", niveauId);
		}
		if (classeId != null) {
			b.queryParam("classeId", classeId);
		}
		if (q != null && !q.isBlank()) {
			b.queryParam("q", q);
		}
		if (tab != null && !tab.isBlank()) {
			b.queryParam("tab", tab);
		}
		if (editMaladieId != null) {
			b.queryParam("editMaladieId", editMaladieId);
		}
		return "redirect:" + b.encode().toUriString();
	}
}
