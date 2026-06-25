package tn.educanet.evenement.service;

import java.util.List;

import tn.educanet.evenement.model.ChangeParentPasswordResult;
import tn.educanet.evenement.model.ClasseDto;
import tn.educanet.evenement.model.ConsultationDto;
import tn.educanet.evenement.model.ConsultationRequestDto;
import tn.educanet.evenement.model.EleveDto;
import tn.educanet.evenement.model.AiRecommendationDto;
import tn.educanet.evenement.model.MaladieEleveDto;
import tn.educanet.evenement.model.MaladieEleveListDto;
import tn.educanet.evenement.model.MaladieEleveRequestDto;
import tn.educanet.evenement.model.NiveauDto;
import tn.educanet.evenement.model.ParentNotificationDto;
import tn.educanet.evenement.model.ParentRiskNotifyResult;
import tn.educanet.evenement.model.TypeVaccinDto;
import tn.educanet.evenement.model.TypeVaccinRequestDto;
import tn.educanet.evenement.model.VaccinationDto;
import tn.educanet.evenement.model.VaccinationRequestDto;

public interface ScolariteApiService {

	List<NiveauDto> listNiveaux(String annee, String nom);

	NiveauDto getNiveauById(Long id);

	NiveauDto createNiveau(NiveauDto request);

	NiveauDto updateNiveau(Long id, NiveauDto request);

	void deleteNiveau(Long id);

	List<ClasseDto> listClasses(Long niveauId, String nom);

	ClasseDto getClasseById(Long id);

	ClasseDto createClasse(ClasseDto request);

	ClasseDto updateClasse(Long id, ClasseDto request);

	void deleteClasse(Long id);

	List<ClasseDto> classesByNiveau(Long niveauId);

	List<EleveDto> listEleves(Long niveauId, Long classeId, String q);

	EleveDto getEleveById(Long eleveId);

	EleveDto createEleve(EleveDto request);

	EleveDto updateEleve(Long id, EleveDto request);

	void deleteEleve(Long id);

	List<EleveDto> elevesByClasse(Long classeId);

	/** Types de vaccin via REST PFE {@code /api/type-vaccins} (stock infirmerie). */
	List<TypeVaccinDto> listTypesVaccinsRest();

	TypeVaccinDto createTypeVaccinRest(TypeVaccinRequestDto request);

	TypeVaccinDto updateTypeVaccinRest(Long id, TypeVaccinRequestDto request);

	void deleteTypeVaccinRest(Long id);

	/** Vaccinations via REST PFE {@code /api/vaccinations}. */
	List<VaccinationDto> listVaccinationsRest(Long eleveId, Long niveauId, Long classeId, Long typeVaccinId,
			String q, String numeroLot);

	VaccinationDto createVaccinationRest(VaccinationRequestDto request);

	VaccinationDto updateVaccinationRest(Long id, VaccinationRequestDto request);

	void deleteVaccinationRest(Long id);

	/** Consultations via REST PFE {@code /api/consultations}. */
	List<ConsultationDto> listConsultationsRest(Long eleveId, Long niveauId, Long classeId, String q);

	ConsultationDto createConsultationRest(ConsultationRequestDto request);

	ConsultationDto updateConsultationRest(Long id, ConsultationRequestDto request);

	void deleteConsultationRest(Long id);

	List<MaladieEleveListDto> listMaladiesRest(Long niveauId, Long classeId, String q);

	List<MaladieEleveDto> listMaladiesByEleveRest(Long eleveId);

	MaladieEleveDto createEleveMaladieRest(Long eleveId, MaladieEleveRequestDto request);

	MaladieEleveDto updateEleveMaladieRest(Long eleveId, Long id, MaladieEleveRequestDto request);

	void deleteEleveMaladieRest(Long eleveId, Long id);

	/** Connexion parent : téléphone + mot de passe (SOAP backend {@code VerifierParentBody}). */
	boolean verifyParentLogin(String numeroTelephone, String motDePasse);

	/** Changement du mot de passe espace parent (SOAP {@code ChangeParentPasswordBody}). */
	ChangeParentPasswordResult changeParentPassword(String numeroTelephone, String ancienMotDePasse,
			String nouveauMotDePasse);

	/** Connexion centralisée backend : retourne ADMIN / INFIRMIER / PARENT, sinon {@code null}. */
	String verifyLoginRole(String login, String motDePasse);

	List<ParentNotificationDto> listParentNotifications(String numeroTelephone);

	AiRecommendationDto generateAiRecommendations(Long eleveId);

	/** Notifie le parent (espace + e-mail backend) lorsque le risque élève est élevé. */
	ParentRiskNotifyResult notifyParentEleveRiskElevated(Long eleveId, int riskScore, String detail);
}
