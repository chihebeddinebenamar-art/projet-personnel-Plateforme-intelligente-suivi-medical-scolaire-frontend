package tn.educanet.evenement.controller;

import java.nio.charset.StandardCharsets;
import java.time.Instant;
import java.util.Arrays;
import java.util.Base64;
import java.util.List;

import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.client.ResourceAccessException;
import org.springframework.web.client.RestClientResponseException;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import org.springframework.util.StringUtils;

import jakarta.servlet.http.HttpSession;
import tn.educanet.evenement.model.ChangeParentPasswordResult;
import tn.educanet.evenement.model.CarnetNumeriqueImageDto;
import tn.educanet.evenement.model.EleveDto;
import tn.educanet.evenement.model.FicheMedicaleDto;
import tn.educanet.evenement.model.ParentNotificationDto;
import tn.educanet.evenement.parent.ParentNotificationReadTracker;
import tn.educanet.evenement.service.PlateformeApiService;

@Controller
public class ParentController {

	private final PlateformeApiService plateformeApiService;

	public ParentController(PlateformeApiService plateformeApiService) {
		this.plateformeApiService = plateformeApiService;
	}

	@GetMapping("/parent")
	public String espaceParent(Authentication authentication, Model model) {
		model.addAttribute("pageTitle", "Accueil — Mes enfants");
		model.addAttribute("parentNavActive", "home");
		String numeroParent = parentPhone(authentication);
		model.addAttribute("numeroParent", numeroParent);

		List<EleveDto> eleves = List.of();
		if (StringUtils.hasText(numeroParent)) {
			String numeroSaisiNormalise = normalizeNumero(numeroParent);
			eleves = plateformeApiService.listEleves(null, null, null).stream()
					.filter(e -> numeroSaisiNormalise.equals(normalizeNumero(e.getNumeroParent())))
					.toList();
		}
		model.addAttribute("eleves", eleves);
		return "parent-eleves";
	}

	@GetMapping("/parent/notifications")
	public String parentNotifications(Authentication authentication, Model model, HttpSession session) {
		session.setAttribute(ParentNotificationReadTracker.SESSION_LAST_SEEN_AT, Instant.now());
		model.addAttribute("pageTitle", "Notifications");
		model.addAttribute("parentNavActive", "notifications");
		String numeroParent = parentPhone(authentication);
		model.addAttribute("numeroParent", numeroParent);
		List<ParentNotificationDto> notifications = plateformeApiService.listParentNotifications(numeroParent);
		model.addAttribute("notifications", notifications);
		return "parent-notifications";
	}

	@GetMapping("/parent/profile")
	public String parentProfile(Authentication authentication, Model model) {
		model.addAttribute("pageTitle", "Mon profil");
		model.addAttribute("parentNavActive", "profile");
		String numeroParent = parentPhone(authentication);
		model.addAttribute("numeroParent", numeroParent);
		List<EleveDto> eleves = List.of();
		if (StringUtils.hasText(numeroParent)) {
			String numeroSaisiNormalise = normalizeNumero(numeroParent);
			eleves = plateformeApiService.listEleves(null, null, null).stream()
					.filter(e -> numeroSaisiNormalise.equals(normalizeNumero(e.getNumeroParent())))
					.toList();
		}
		model.addAttribute("eleves", eleves);
		return "parent-profile";
	}

	@PostMapping("/parent/profile/eleve/{eleveId}")
	public String postParentProfileEleve(@PathVariable Long eleveId, RedirectAttributes ra) {
		ra.addFlashAttribute("errorMessage", "La modification des informations de l'enfant est réservée à l'administration.");
		return "redirect:/parent/profile";
	}

	@PostMapping("/parent/profile/password")
	public String postParentChangePassword(
			@RequestParam String currentPassword,
			@RequestParam String newPassword,
			@RequestParam String confirmPassword,
			Authentication authentication,
			RedirectAttributes ra) {
		String numeroParent = parentPhone(authentication);
		if (!StringUtils.hasText(numeroParent)) {
			ra.addFlashAttribute("errorMessage", "Session invalide.");
			return "redirect:/login";
		}
		if (!StringUtils.hasText(newPassword) || !newPassword.equals(confirmPassword)) {
			ra.addFlashAttribute("errorMessage", "Le nouveau mot de passe et la confirmation ne correspondent pas.");
			return "redirect:/parent/profile";
		}
		ChangeParentPasswordResult result = plateformeApiService.changeParentPassword(numeroParent, currentPassword,
				newPassword);
		if (result.ok()) {
			ra.addFlashAttribute("successMessage",
					"Mot de passe modifié pour tous vos enfants enregistrés avec ce numéro. Utilisez ce mot de passe à la prochaine connexion (numéro + mot de passe).");
		} else {
			ra.addFlashAttribute("errorMessage",
					StringUtils.hasText(result.message()) ? result.message() : "Impossible de modifier le mot de passe.");
		}
		return "redirect:/parent/profile";
	}

	@GetMapping("/parent/eleve/{eleveId}/vaccinations")
	public String parentVaccinations(@PathVariable Long eleveId, Authentication authentication, Model model) {
		return renderParentEleveDetail(eleveId, authentication, "vaccinations", model);
	}

	@GetMapping("/parent/eleve/{eleveId}/consultations")
	public String parentConsultations(@PathVariable Long eleveId, Authentication authentication, Model model) {
		return renderParentEleveDetail(eleveId, authentication, "consultations", model);
	}

	@GetMapping("/parent/eleve/{eleveId}/accidents")
	public String parentAccidents(@PathVariable Long eleveId, Authentication authentication, Model model) {
		return renderParentEleveDetail(eleveId, authentication, "accidents", model);
	}

	@GetMapping("/parent/eleve/{eleveId}/maladies")
	public String parentMaladies(@PathVariable Long eleveId, Authentication authentication, Model model) {
		return renderParentEleveDetail(eleveId, authentication, "maladies", model);
	}

	@GetMapping("/parent/eleve/{eleveId}/carnet-numerique")
	public String parentCarnetNumerique(@PathVariable Long eleveId, Authentication authentication, Model model) {
		return renderParentEleveDetail(eleveId, authentication, "carnet", model);
	}

	@GetMapping(value = "/parent/eleve/{eleveId}/carnet-numerique/image", produces = MediaType.ALL_VALUE)
	public ResponseEntity<byte[]> parentCarnetImage(@PathVariable Long eleveId,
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

	@GetMapping(value = "/parent/eleve/{eleveId}/photo-profil/image", produces = MediaType.ALL_VALUE)
	public ResponseEntity<byte[]> parentPhotoProfilImage(@PathVariable Long eleveId) {
		CarnetNumeriqueImageDto img = plateformeApiService.getElevePhotoProfilImage(eleveId);
		if (img == null || img.getData() == null || img.getData().length == 0) {
			return ResponseEntity.notFound().build();
		}
		String ct = img.getContentType();
		return ResponseEntity.ok()
				.contentType(MediaType.parseMediaType(ct != null && !ct.isBlank() ? ct : "application/octet-stream"))
				.body(img.getData());
	}

	@PostMapping("/parent/eleve/{eleveId}/carnet-numerique")
	public String postParentCarnetNumerique(@PathVariable Long eleveId, Authentication authentication,
			@RequestParam(required = false) String description,
			@RequestParam(value = "file", required = false) MultipartFile[] files,
			RedirectAttributes ra) {
		String numeroParent = parentPhone(authentication);
		FicheMedicaleDto fiche = plateformeApiService.ficheMedicale(eleveId);
		if (fiche == null || fiche.getEleve() == null) {
			ra.addFlashAttribute("errorMessage", "Élève introuvable.");
			return redirectParentCarnet(eleveId);
		}
		if (!StringUtils.hasText(numeroParent)) {
			ra.addFlashAttribute("errorMessage", "Session invalide.");
			return "redirect:/login";
		}
		String numeroSaisi = normalizeNumero(numeroParent);
		String numeroEleve = normalizeNumero(fiche.getEleve().getNumeroParent());
		if (!numeroSaisi.equals(numeroEleve)) {
			ra.addFlashAttribute("errorMessage", "Ce compte ne correspond pas à cet élève.");
			return "redirect:/parent";
		}

		String descParam = description != null ? description : "";
		List<MultipartFile> uploaded = Arrays.stream(files != null ? files : new MultipartFile[0])
				.filter(f -> f != null && !f.isEmpty())
				.toList();
		boolean hasFile = !uploaded.isEmpty();

		if (!hasFile && !fiche.isCarnetNumeriquePresent()) {
			if (!StringUtils.hasText(descParam)) {
				ra.addFlashAttribute("errorMessage", "Ajoutez une photo du carnet (première fois).");
			} else {
				ra.addFlashAttribute("errorMessage",
						"Ajoutez d'abord une photo du carnet ; vous pourrez ensuite ajouter une description.");
			}
			return redirectParentCarnet(eleveId);
		}

		try {
			if (hasFile) {
				for (int i = 0; i < uploaded.size(); i++) {
					MultipartFile file = uploaded.get(i);
					String ct = (file.getContentType() != null && !file.getContentType().isBlank())
							? file.getContentType()
							: "application/octet-stream";
					String b64 = Base64.getEncoder().encodeToString(file.getBytes());
					String payload = "data:" + ct + ";base64," + b64;
					boolean last = (i == uploaded.size() - 1);
					plateformeApiService.uploadCarnetNumerique(eleveId, payload, last ? descParam : null);
				}
				ra.addFlashAttribute("successMessage",
						uploaded.size() > 1 ? uploaded.size() + " photos du carnet enregistrées." : "Carnet mis à jour.");
			} else {
				plateformeApiService.uploadCarnetNumerique(eleveId, null, descParam);
				ra.addFlashAttribute("successMessage", "Carnet mis à jour.");
			}
		} catch (Exception ex) {
			ra.addFlashAttribute("errorMessage",
					"Enregistrement impossible. Utilisez une image (JPEG, PNG, GIF ou WebP, max. 6 Mo) ou réessayez.");
		}
		return redirectParentCarnet(eleveId);
	}

	@PostMapping("/parent/eleve/{eleveId}/carnet-numerique/photo/delete")
	public String deleteParentCarnetPhoto(@PathVariable Long eleveId, @RequestParam Long photoId,
			Authentication authentication, RedirectAttributes ra) {
		String numeroParent = parentPhone(authentication);
		FicheMedicaleDto fiche = plateformeApiService.ficheMedicale(eleveId);
		if (fiche == null || fiche.getEleve() == null) {
			ra.addFlashAttribute("errorMessage", "Élève introuvable.");
			return redirectParentCarnet(eleveId);
		}
		if (!StringUtils.hasText(numeroParent)) {
			ra.addFlashAttribute("errorMessage", "Session invalide.");
			return "redirect:/login";
		}
		String numeroSaisi = normalizeNumero(numeroParent);
		String numeroEleve = normalizeNumero(fiche.getEleve().getNumeroParent());
		if (!numeroSaisi.equals(numeroEleve)) {
			ra.addFlashAttribute("errorMessage", "Ce compte ne correspond pas à cet élève.");
			return "redirect:/parent";
		}
		try {
			plateformeApiService.deleteCarnetNumeriquePhoto(eleveId, photoId);
			ra.addFlashAttribute("successMessage", "Photo supprimée.");
		} catch (Exception ex) {
			ra.addFlashAttribute("errorMessage", "Suppression de la photo impossible.");
		}
		return redirectParentCarnet(eleveId);
	}

	@PostMapping("/parent/eleve/{eleveId}/photo-profil")
	public String postParentPhotoProfil(@PathVariable Long eleveId, Authentication authentication,
			@RequestParam(value = "file", required = false) MultipartFile file,
			RedirectAttributes ra) {
		String numeroParent = parentPhone(authentication);
		FicheMedicaleDto fiche = plateformeApiService.ficheMedicale(eleveId);
		if (fiche == null || fiche.getEleve() == null) {
			ra.addFlashAttribute("errorMessage", "Élève introuvable.");
			return redirectParentList();
		}
		if (!StringUtils.hasText(numeroParent)) {
			ra.addFlashAttribute("errorMessage", "Session invalide.");
			return "redirect:/login";
		}
		String numeroSaisi = normalizeNumero(numeroParent);
		String numeroEleve = normalizeNumero(fiche.getEleve().getNumeroParent());
		if (!numeroSaisi.equals(numeroEleve)) {
			ra.addFlashAttribute("errorMessage", "Ce compte ne correspond pas à cet élève.");
			return "redirect:/parent";
		}
		if (file == null || file.isEmpty()) {
			ra.addFlashAttribute("errorMessage", "Choisissez une photo à envoyer.");
			return redirectParentList();
		}
		try {
			String ct = (file.getContentType() != null && !file.getContentType().isBlank())
					? file.getContentType()
					: "application/octet-stream";
			String b64 = Base64.getEncoder().encodeToString(file.getBytes());
			String payload = "data:" + ct + ";base64," + b64;
			plateformeApiService.uploadElevePhotoProfil(eleveId, payload);
			ra.addFlashAttribute("successMessage", "Photo de profil enregistrée pour " + fiche.getEleve().getPrenom() + ".");
		} catch (ResourceAccessException ex) {
			ra.addFlashAttribute("errorMessage",
					"Connexion au backend impossible. Démarrez l'application PFE (API) et vérifiez educanet.api.baseUrl dans la plateforme.");
		} catch (RestClientResponseException ex) {
			String body = ex.getResponseBodyAsString(StandardCharsets.UTF_8);
			if (StringUtils.hasText(body) && body.length() < 500 && !body.strip().startsWith("<")) {
				ra.addFlashAttribute("errorMessage", body.strip());
			} else {
				ra.addFlashAttribute("errorMessage", "Le serveur a refusé l'enregistrement (HTTP " + ex.getStatusCode().value()
						+ "). Formats acceptés : JPEG, PNG, GIF, WebP, BMP — taille max. 6 Mo.");
			}
		} catch (Exception ex) {
			ra.addFlashAttribute("errorMessage",
					"Envoi impossible. Utilisez une image (JPEG, PNG, GIF, WebP ou BMP, max. 6 Mo) ou réessayez.");
		}
		return redirectParentList();
	}

	private static String redirectParentList() {
		return "redirect:/parent";
	}

	private static String redirectParentCarnet(Long eleveId) {
		return "redirect:/parent/eleve/" + eleveId + "/carnet-numerique";
	}

	private String renderParentEleveDetail(Long eleveId, Authentication authentication, String activeTab, Model model) {
		model.addAttribute("pageTitle", "Mon enfant — Détails médicaux");
		model.addAttribute("parentNavActive", "");
		String numeroParent = parentPhone(authentication);
		model.addAttribute("numeroParent", numeroParent);
		model.addAttribute("activeTab", activeTab);
		model.addAttribute("eleveId", eleveId);
		model.addAttribute("baseParentUrl", "/parent/eleve/" + eleveId);

		FicheMedicaleDto fiche = plateformeApiService.ficheMedicale(eleveId);
		if (fiche == null || fiche.getEleve() == null) {
			model.addAttribute("errorMessage", "Élève introuvable.");
			return "parent-eleve-detail";
		}

		if (StringUtils.hasText(numeroParent)) {
			String numeroSaisi = normalizeNumero(numeroParent);
			String numeroEleve = normalizeNumero(fiche.getEleve().getNumeroParent());
			if (!numeroSaisi.equals(numeroEleve)) {
				model.addAttribute("errorMessage", "Ce compte ne correspond pas à cet élève.");
				return "parent-eleve-detail";
			}
		}

		model.addAttribute("fiche", fiche);
		model.addAttribute("carnetImageUrl", "/parent/eleve/" + eleveId + "/carnet-numerique/image");
		return "parent-eleve-detail";
	}

	private static String parentPhone(Authentication authentication) {
		if (authentication == null || !authentication.isAuthenticated()) {
			return null;
		}
		return authentication.getName();
	}

	private String normalizeNumero(String numero) {
		if (!StringUtils.hasText(numero)) {
			return "";
		}
		return numero.replaceAll("\\s+", "").trim();
	}
}
