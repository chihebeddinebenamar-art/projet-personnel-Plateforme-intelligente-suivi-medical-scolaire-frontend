package tn.educanet.evenement.controller;

import java.util.List;

import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.core.Ordered;
import org.springframework.core.annotation.Order;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import tn.educanet.evenement.model.AccidentDto;
import tn.educanet.evenement.model.CarnetNumeriqueImageDto;
import tn.educanet.evenement.model.ClasseDto;
import tn.educanet.evenement.model.ConsultationDto;
import tn.educanet.evenement.model.ConsultationRequestDto;
import tn.educanet.evenement.model.EleveDto;
import tn.educanet.evenement.model.FicheMedicaleDto;
import tn.educanet.evenement.model.MaladieEleveDto;
import tn.educanet.evenement.model.MaladieEleveListDto;
import tn.educanet.evenement.model.MaladieEleveRequestDto;
import tn.educanet.evenement.model.NiveauDto;
import tn.educanet.evenement.model.RappelVaccinationDto;
import tn.educanet.evenement.model.RappelVaccinationRequestDto;
import tn.educanet.evenement.model.TypeVaccinDto;
import tn.educanet.evenement.model.TypeVaccinRequestDto;
import tn.educanet.evenement.model.VaccinationDto;
import tn.educanet.evenement.model.VaccinationRequestDto;
import tn.educanet.evenement.service.PlateformeApiService;
@RestController
@Order(Ordered.HIGHEST_PRECEDENCE)
@ConditionalOnProperty(name = "educanet.plateforme.soap-api.enabled", havingValue = "true")
public class PlateformeSoapBackedApiController {

	private final PlateformeApiService api;

	public PlateformeSoapBackedApiController(PlateformeApiService api) {
		this.api = api;
	}

	@GetMapping("/api/niveaux")
	public List<NiveauDto> niveaux() {
		return api.listNiveaux(null, null);
	}

	@GetMapping("/api/classes")
	public List<ClasseDto> classes(@RequestParam(required = false) Long niveauId,
			@RequestParam(required = false) String nom) {
		return api.listClasses(niveauId, nom);
	}

	@GetMapping("/api/classes/by-niveau/{niveauId}")
	public List<ClasseDto> classesByNiveau(@PathVariable Long niveauId) {
		return api.classesByNiveau(niveauId);
	}

	@GetMapping("/api/eleves")
	public List<EleveDto> eleves(@RequestParam(required = false) Long niveauId,
			@RequestParam(required = false) Long classeId, @RequestParam(required = false) String q) {
		return api.listEleves(niveauId, classeId, q);
	}

	@GetMapping("/api/eleves/by-classe/{classeId}")
	public List<EleveDto> elevesByClasse(@PathVariable Long classeId) {
		return api.elevesByClasse(classeId);
	}

	@GetMapping("/api/eleves/{eleveId}")
	public EleveDto eleve(@PathVariable Long eleveId) {
		return api.getEleveById(eleveId);
	}

	@GetMapping("/api/eleves/{eleveId}/fiche-medicale")
	public FicheMedicaleDto ficheMedicale(@PathVariable Long eleveId) {
		return api.ficheMedicale(eleveId);
	}

	@GetMapping("/api/vaccins/types")
	public List<TypeVaccinDto> typesVaccins() {
		return api.listTypesVaccins();
	}

	@PostMapping("/api/vaccins/types")
	@ResponseStatus(HttpStatus.CREATED)
	public TypeVaccinDto createTypeVaccin(@RequestBody TypeVaccinRequestDto body) {
		return api.createTypeVaccin(body);
	}

	@PutMapping("/api/vaccins/types/{id}")
	public TypeVaccinDto updateTypeVaccin(@PathVariable Long id, @RequestBody TypeVaccinRequestDto body) {
		return api.updateTypeVaccin(id, body);
	}

	@DeleteMapping("/api/vaccins/types/{id}")
	@ResponseStatus(HttpStatus.NO_CONTENT)
	public void deleteTypeVaccin(@PathVariable Long id) {
		api.deleteTypeVaccin(id);
	}

	@GetMapping("/api/vaccinations")
	public List<VaccinationDto> vaccinations(@RequestParam(required = false) Long eleveId,
			@RequestParam(required = false) Long niveauId, @RequestParam(required = false) Long classeId,
			@RequestParam(required = false) Long typeVaccinId, @RequestParam(required = false) String q,
			@RequestParam(required = false) String numeroLot) {
		return api.listVaccinations(eleveId, niveauId, classeId, typeVaccinId, q, numeroLot);
	}

	@PostMapping("/api/vaccinations")
	@ResponseStatus(HttpStatus.CREATED)
	public VaccinationDto createVaccination(@RequestBody VaccinationRequestDto body) {
		return api.createVaccination(body);
	}

	@PutMapping("/api/vaccinations/{id}")
	public VaccinationDto updateVaccination(@PathVariable Long id, @RequestBody VaccinationRequestDto body) {
		return api.updateVaccination(id, body);
	}

	@DeleteMapping("/api/vaccinations/{id}")
	@ResponseStatus(HttpStatus.NO_CONTENT)
	public void deleteVaccination(@PathVariable Long id) {
		api.deleteVaccination(id);
	}

	@GetMapping("/api/maladies")
	public List<MaladieEleveListDto> maladies(@RequestParam(required = false) Long niveauId,
			@RequestParam(required = false) Long classeId, @RequestParam(required = false) String q) {
		return api.listMaladies(niveauId, classeId, q);
	}

	@GetMapping("/api/consultations")
	public List<ConsultationDto> consultations(@RequestParam(required = false) Long eleveId,
			@RequestParam(required = false) Long niveauId, @RequestParam(required = false) Long classeId,
			@RequestParam(required = false) String q) {
		return api.listConsultations(eleveId, niveauId, classeId, q);
	}

	@PostMapping("/api/consultations")
	@ResponseStatus(HttpStatus.CREATED)
	public ConsultationDto createConsultation(@RequestBody ConsultationRequestDto body) {
		return api.createConsultation(body);
	}

	@PutMapping("/api/consultations/{id}")
	public ConsultationDto updateConsultation(@PathVariable Long id, @RequestBody ConsultationRequestDto body) {
		return api.updateConsultation(id, body);
	}

	@DeleteMapping("/api/consultations/{id}")
	@ResponseStatus(HttpStatus.NO_CONTENT)
	public void deleteConsultation(@PathVariable Long id) {
		api.deleteConsultation(id);
	}

	@GetMapping("/api/eleves/{eleveId}/maladies")
	public List<MaladieEleveDto> maladiesByEleve(@PathVariable Long eleveId) {
		return api.listMaladiesByEleve(eleveId);
	}

	@PostMapping("/api/eleves/{eleveId}/maladies")
	@ResponseStatus(HttpStatus.CREATED)
	public MaladieEleveDto createEleveMaladie(@PathVariable Long eleveId,
			@RequestBody MaladieEleveRequestDto body) {
		return api.createEleveMaladie(eleveId, body);
	}

	@PutMapping("/api/eleves/{eleveId}/maladies/{id}")
	public MaladieEleveDto updateEleveMaladie(@PathVariable Long eleveId, @PathVariable Long id,
			@RequestBody MaladieEleveRequestDto body) {
		return api.updateEleveMaladie(eleveId, id, body);
	}

	@DeleteMapping("/api/eleves/{eleveId}/maladies/{id}")
	@ResponseStatus(HttpStatus.NO_CONTENT)
	public void deleteEleveMaladie(@PathVariable Long eleveId, @PathVariable Long id) {
		api.deleteEleveMaladie(eleveId, id);
	}

	@GetMapping("/api/accidents")
	public List<AccidentDto> accidents(@RequestParam(required = false) Long eleveId,
			@RequestParam(required = false) Long niveauId, @RequestParam(required = false) Long classeId,
			@RequestParam(required = false) String q) {
		return api.listAccidents(eleveId, niveauId, classeId, q);
	}

	@GetMapping("/api/rappels-vaccination")
	public List<RappelVaccinationDto> rappels() {
		return api.listRappelsVaccination();
	}

	@PostMapping("/api/rappels-vaccination")
	@ResponseStatus(HttpStatus.CREATED)
	public RappelVaccinationDto createRappel(@RequestBody RappelVaccinationRequestDto body) {
		return api.createRappelVaccination(body);
	}

	@PutMapping("/api/rappels-vaccination/{id}")
	public RappelVaccinationDto updateRappel(@PathVariable Long id,
			@RequestBody RappelVaccinationRequestDto body) {
		return api.updateRappelVaccination(id, body);
	}

	@DeleteMapping("/api/rappels-vaccination/{id}")
	@ResponseStatus(HttpStatus.NO_CONTENT)
	public void deleteRappel(@PathVariable Long id) {
		api.deleteRappelVaccination(id);
	}

	@GetMapping(value = "/api/eleves/{eleveId}/carnet-numerique/image", produces = MediaType.ALL_VALUE)
	public ResponseEntity<byte[]> carnetImage(@PathVariable Long eleveId,
			@RequestParam(required = false) Long photoId) {
		CarnetNumeriqueImageDto img = api.getCarnetNumeriqueImage(eleveId, photoId);
		if (img == null || img.getData() == null || img.getData().length == 0) {
			return ResponseEntity.notFound().build();
		}
		String ct = img.getContentType();
		return ResponseEntity.ok()
				.contentType(MediaType.parseMediaType(ct != null && !ct.isBlank() ? ct : "application/octet-stream"))
				.body(img.getData());
	}

	@PostMapping("/api/eleves/{eleveId}/carnet-numerique")
	@ResponseStatus(HttpStatus.NO_CONTENT)
	public void uploadCarnet(@PathVariable Long eleveId, @RequestBody CarnetUploadJson body) {
		api.uploadCarnetNumerique(eleveId, body.getImage(), body.getDescription());
	}

	@DeleteMapping("/api/eleves/{eleveId}/carnet-numerique")
	@ResponseStatus(HttpStatus.NO_CONTENT)
	public void deleteCarnet(@PathVariable Long eleveId) {
		api.deleteCarnetNumerique(eleveId);
	}

	@GetMapping(value = "/api/eleves/{eleveId}/photo-profil/image", produces = MediaType.ALL_VALUE)
	public ResponseEntity<byte[]> elevePhotoProfilImage(@PathVariable Long eleveId) {
		CarnetNumeriqueImageDto img = api.getElevePhotoProfilImage(eleveId);
		if (img == null || img.getData() == null || img.getData().length == 0) {
			return ResponseEntity.notFound().build();
		}
		String ct = img.getContentType();
		return ResponseEntity.ok()
				.contentType(MediaType.parseMediaType(ct != null && !ct.isBlank() ? ct : "application/octet-stream"))
				.body(img.getData());
	}

	public static class CarnetUploadJson {
		private String image;
		private String description;

		public String getImage() {
			return image;
		}

		public void setImage(String image) {
			this.image = image;
		}

		public String getDescription() {
			return description;
		}

		public void setDescription(String description) {
			this.description = description;
		}
	}
}
