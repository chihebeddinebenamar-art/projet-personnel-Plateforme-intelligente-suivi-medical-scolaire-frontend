package tn.educanet.evenement.service;

import java.util.List;

import tn.educanet.evenement.model.ConsultationDto;
import tn.educanet.evenement.model.ConsultationRequestDto;
import tn.educanet.evenement.model.FicheMedicaleDto;
import tn.educanet.evenement.model.MaladieEleveDto;
import tn.educanet.evenement.model.MaladieEleveListDto;
import tn.educanet.evenement.model.MaladieEleveRequestDto;
import tn.educanet.evenement.model.TypeVaccinDto;
import tn.educanet.evenement.model.TypeVaccinRequestDto;
import tn.educanet.evenement.model.VaccinationDto;
import tn.educanet.evenement.model.VaccinationRequestDto;

public interface MedicalApiService {

	FicheMedicaleDto ficheMedicale(Long eleveId);

	List<TypeVaccinDto> listTypesVaccins();

	TypeVaccinDto createTypeVaccin(TypeVaccinRequestDto request);

	TypeVaccinDto updateTypeVaccin(Long id, TypeVaccinRequestDto request);

	void deleteTypeVaccin(Long id);

	List<VaccinationDto> listVaccinations(Long eleveId, Long niveauId, Long classeId, Long typeVaccinId, String q,
			String numeroLot);

	VaccinationDto createVaccination(VaccinationRequestDto request);

	VaccinationDto updateVaccination(Long id, VaccinationRequestDto request);

	void deleteVaccination(Long id);

	List<ConsultationDto> listConsultations(Long eleveId, Long niveauId, Long classeId, String q);

	ConsultationDto createConsultation(ConsultationRequestDto request);

	ConsultationDto updateConsultation(Long id, ConsultationRequestDto request);

	void deleteConsultation(Long id);

	List<MaladieEleveListDto> listMaladies(Long niveauId, Long classeId, String q);

	List<MaladieEleveDto> listMaladiesByEleve(Long eleveId);

	MaladieEleveDto createEleveMaladie(Long eleveId, MaladieEleveRequestDto request);

	MaladieEleveDto updateEleveMaladie(Long eleveId, Long id, MaladieEleveRequestDto request);

	void deleteEleveMaladie(Long eleveId, Long id);

	default List<VaccinationDto> listVaccinations(Long eleveId) {
		return listVaccinations(eleveId, null, null, null, null, null);
	}

	default List<ConsultationDto> listConsultations(Long eleveId) {
		return listConsultations(eleveId, null, null, null);
	}
}
