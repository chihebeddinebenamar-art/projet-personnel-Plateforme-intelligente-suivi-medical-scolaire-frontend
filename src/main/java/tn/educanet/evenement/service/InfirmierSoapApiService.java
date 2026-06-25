package tn.educanet.evenement.service;

import java.util.List;

import tn.educanet.evenement.model.CarnetNumeriqueImageDto;
import tn.educanet.evenement.model.RappelVaccinationDto;
import tn.educanet.evenement.model.RappelVaccinationRequestDto;

/**
 * Rappels de vaccination et carnet numérique (appels SOAP vers le backend).
 */
public interface InfirmierSoapApiService {

	List<RappelVaccinationDto> listRappelsVaccination();

	RappelVaccinationDto createRappelVaccination(RappelVaccinationRequestDto request);

	RappelVaccinationDto updateRappelVaccination(Long id, RappelVaccinationRequestDto request);

	void deleteRappelVaccination(Long id);

	boolean isCarnetNumeriquePresent(Long eleveId);

	Long getCarnetNumeriqueVersion(Long eleveId);

	CarnetNumeriqueImageDto getCarnetNumeriqueImage(Long eleveId);

	CarnetNumeriqueImageDto getCarnetNumeriqueImage(Long eleveId, Long photoId);

	List<Long> listCarnetNumeriquePhotoIds(Long eleveId);

	default void uploadCarnetNumerique(Long eleveId, String imageDataUrlOrBase64) {
		uploadCarnetNumerique(eleveId, imageDataUrlOrBase64, null);
	}

	void uploadCarnetNumerique(Long eleveId, String imageDataUrlOrBase64, String description);

	String getCarnetNumeriqueDescription(Long eleveId);

	void deleteCarnetNumerique(Long eleveId);

	/** Supprime une seule photo du carnet (identifiant retourné par {@link #listCarnetNumeriquePhotoIds}). */
	void deleteCarnetNumeriquePhoto(Long eleveId, Long photoId);

	boolean isElevePhotoProfilPresent(Long eleveId);

	CarnetNumeriqueImageDto getElevePhotoProfilImage(Long eleveId);

	void uploadElevePhotoProfil(Long eleveId, String imageDataUrlOrBase64);
}
