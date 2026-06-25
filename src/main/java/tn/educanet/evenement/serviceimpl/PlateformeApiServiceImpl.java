package tn.educanet.evenement.serviceimpl;

import java.util.List;

import org.springframework.stereotype.Service;

import tn.educanet.evenement.config.PlateformeProperties;
import tn.educanet.evenement.model.AccidentDto;
import tn.educanet.evenement.model.AccidentRequestDto;
import tn.educanet.evenement.model.AiRecommendationDto;
import tn.educanet.evenement.model.ClasseDto;
import tn.educanet.evenement.model.ConsultationDto;
import tn.educanet.evenement.model.ConsultationRequestDto;
import tn.educanet.evenement.model.EleveDto;
import tn.educanet.evenement.model.FicheMedicaleDto;
import tn.educanet.evenement.model.MaladieEleveDto;
import tn.educanet.evenement.model.MaladieEleveListDto;
import tn.educanet.evenement.model.MaladieEleveRequestDto;
import tn.educanet.evenement.model.NiveauDto;
import tn.educanet.evenement.model.ParentNotificationDto;
import tn.educanet.evenement.model.ParentRiskNotifyResult;
import tn.educanet.evenement.model.TypeVaccinDto;
import tn.educanet.evenement.model.TypeVaccinRequestDto;
import tn.educanet.evenement.model.CarnetNumeriqueImageDto;
import tn.educanet.evenement.model.ChangeParentPasswordResult;
import tn.educanet.evenement.model.RappelVaccinationDto;
import tn.educanet.evenement.model.RappelVaccinationRequestDto;
import tn.educanet.evenement.model.VaccinationDto;
import tn.educanet.evenement.model.VaccinationRequestDto;
import tn.educanet.evenement.service.AccidentApiService;
import tn.educanet.evenement.service.InfirmierSoapApiService;
import tn.educanet.evenement.service.MedicalApiService;
import tn.educanet.evenement.service.PlateformeApiService;
import tn.educanet.evenement.service.ScolariteApiService;

@Service
public class PlateformeApiServiceImpl implements PlateformeApiService {

	private final PlateformeProperties plateformeProperties;
	private final ScolariteApiService scolariteApiService;
	private final MedicalApiService medicalApiService;
	private final AccidentApiService accidentApiService;
	private final InfirmierSoapApiService infirmierSoapApiService;

	public PlateformeApiServiceImpl(PlateformeProperties plateformeProperties, ScolariteApiService scolariteApiService,
			MedicalApiService medicalApiService, AccidentApiService accidentApiService,
			InfirmierSoapApiService infirmierSoapApiService) {
		this.plateformeProperties = plateformeProperties;
		this.scolariteApiService = scolariteApiService;
		this.medicalApiService = medicalApiService;
		this.accidentApiService = accidentApiService;
		this.infirmierSoapApiService = infirmierSoapApiService;
	}

	@Override
	public String getApiBaseUrl() {
		return plateformeProperties.getBaseUrl().replaceAll("/$", "");
	}

	@Override
	public List<NiveauDto> listNiveaux(String annee, String nom) {
		return scolariteApiService.listNiveaux(annee, nom);
	}

	@Override
	public NiveauDto getNiveauById(Long id) {
		return scolariteApiService.getNiveauById(id);
	}

	@Override
	public NiveauDto createNiveau(NiveauDto request) {
		return scolariteApiService.createNiveau(request);
	}

	@Override
	public NiveauDto updateNiveau(Long id, NiveauDto request) {
		return scolariteApiService.updateNiveau(id, request);
	}

	@Override
	public void deleteNiveau(Long id) {
		scolariteApiService.deleteNiveau(id);
	}

	@Override
	public List<ClasseDto> listClasses(Long niveauId, String nom) {
		return scolariteApiService.listClasses(niveauId, nom);
	}

	@Override
	public ClasseDto getClasseById(Long id) {
		return scolariteApiService.getClasseById(id);
	}

	@Override
	public ClasseDto createClasse(ClasseDto request) {
		return scolariteApiService.createClasse(request);
	}

	@Override
	public ClasseDto updateClasse(Long id, ClasseDto request) {
		return scolariteApiService.updateClasse(id, request);
	}

	@Override
	public void deleteClasse(Long id) {
		scolariteApiService.deleteClasse(id);
	}

	@Override
	public List<ClasseDto> classesByNiveau(Long niveauId) {
		return scolariteApiService.classesByNiveau(niveauId);
	}

	@Override
	public List<EleveDto> listEleves(Long niveauId, Long classeId, String q) {
		return scolariteApiService.listEleves(niveauId, classeId, q);
	}

	@Override
	public EleveDto getEleveById(Long eleveId) {
		return scolariteApiService.getEleveById(eleveId);
	}

	@Override
	public EleveDto createEleve(EleveDto request) {
		return scolariteApiService.createEleve(request);
	}

	@Override
	public EleveDto updateEleve(Long id, EleveDto request) {
		return scolariteApiService.updateEleve(id, request);
	}

	@Override
	public void deleteEleve(Long id) {
		scolariteApiService.deleteEleve(id);
	}

	@Override
	public List<EleveDto> elevesByClasse(Long classeId) {
		return scolariteApiService.elevesByClasse(classeId);
	}

	@Override
	public List<TypeVaccinDto> listTypesVaccinsRest() {
		return scolariteApiService.listTypesVaccinsRest();
	}

	@Override
	public TypeVaccinDto createTypeVaccinRest(TypeVaccinRequestDto request) {
		return scolariteApiService.createTypeVaccinRest(request);
	}

	@Override
	public TypeVaccinDto updateTypeVaccinRest(Long id, TypeVaccinRequestDto request) {
		return scolariteApiService.updateTypeVaccinRest(id, request);
	}

	@Override
	public void deleteTypeVaccinRest(Long id) {
		scolariteApiService.deleteTypeVaccinRest(id);
	}

	@Override
	public List<VaccinationDto> listVaccinationsRest(Long eleveId, Long niveauId, Long classeId, Long typeVaccinId,
			String q, String numeroLot) {
		return scolariteApiService.listVaccinationsRest(eleveId, niveauId, classeId, typeVaccinId, q, numeroLot);
	}

	@Override
	public VaccinationDto createVaccinationRest(VaccinationRequestDto request) {
		return scolariteApiService.createVaccinationRest(request);
	}

	@Override
	public VaccinationDto updateVaccinationRest(Long id, VaccinationRequestDto request) {
		return scolariteApiService.updateVaccinationRest(id, request);
	}

	@Override
	public void deleteVaccinationRest(Long id) {
		scolariteApiService.deleteVaccinationRest(id);
	}

	@Override
	public List<ConsultationDto> listConsultationsRest(Long eleveId, Long niveauId, Long classeId, String q) {
		return scolariteApiService.listConsultationsRest(eleveId, niveauId, classeId, q);
	}

	@Override
	public ConsultationDto createConsultationRest(ConsultationRequestDto request) {
		return scolariteApiService.createConsultationRest(request);
	}

	@Override
	public ConsultationDto updateConsultationRest(Long id, ConsultationRequestDto request) {
		return scolariteApiService.updateConsultationRest(id, request);
	}

	@Override
	public void deleteConsultationRest(Long id) {
		scolariteApiService.deleteConsultationRest(id);
	}

	@Override
	public List<MaladieEleveListDto> listMaladiesRest(Long niveauId, Long classeId, String q) {
		return scolariteApiService.listMaladiesRest(niveauId, classeId, q);
	}

	@Override
	public List<MaladieEleveDto> listMaladiesByEleveRest(Long eleveId) {
		return scolariteApiService.listMaladiesByEleveRest(eleveId);
	}

	@Override
	public MaladieEleveDto createEleveMaladieRest(Long eleveId, MaladieEleveRequestDto request) {
		return scolariteApiService.createEleveMaladieRest(eleveId, request);
	}

	@Override
	public MaladieEleveDto updateEleveMaladieRest(Long eleveId, Long id, MaladieEleveRequestDto request) {
		return scolariteApiService.updateEleveMaladieRest(eleveId, id, request);
	}

	@Override
	public void deleteEleveMaladieRest(Long eleveId, Long id) {
		scolariteApiService.deleteEleveMaladieRest(eleveId, id);
	}

	@Override
	public boolean verifyParentLogin(String numeroTelephone, String motDePasse) {
		return scolariteApiService.verifyParentLogin(numeroTelephone, motDePasse);
	}

	@Override
	public ChangeParentPasswordResult changeParentPassword(String numeroTelephone, String ancienMotDePasse,
			String nouveauMotDePasse) {
		return scolariteApiService.changeParentPassword(numeroTelephone, ancienMotDePasse, nouveauMotDePasse);
	}

	@Override
	public String verifyLoginRole(String login, String motDePasse) {
		return scolariteApiService.verifyLoginRole(login, motDePasse);
	}

	@Override
	public List<ParentNotificationDto> listParentNotifications(String numeroTelephone) {
		return scolariteApiService.listParentNotifications(numeroTelephone);
	}

	@Override
	public AiRecommendationDto generateAiRecommendations(Long eleveId) {
		return scolariteApiService.generateAiRecommendations(eleveId);
	}

	@Override
	public ParentRiskNotifyResult notifyParentEleveRiskElevated(Long eleveId, int riskScore, String detail) {
		return scolariteApiService.notifyParentEleveRiskElevated(eleveId, riskScore, detail);
	}

	@Override
	public FicheMedicaleDto ficheMedicale(Long eleveId) {
		return medicalApiService.ficheMedicale(eleveId);
	}

	@Override
	public List<TypeVaccinDto> listTypesVaccins() {
		return scolariteApiService.listTypesVaccinsRest();
	}

	@Override
	public TypeVaccinDto createTypeVaccin(TypeVaccinRequestDto request) {
		return scolariteApiService.createTypeVaccinRest(request);
	}

	@Override
	public TypeVaccinDto updateTypeVaccin(Long id, TypeVaccinRequestDto request) {
		return scolariteApiService.updateTypeVaccinRest(id, request);
	}

	@Override
	public void deleteTypeVaccin(Long id) {
		scolariteApiService.deleteTypeVaccinRest(id);
	}

	@Override
	public List<VaccinationDto> listVaccinations(Long eleveId, Long niveauId, Long classeId, Long typeVaccinId,
			String q, String numeroLot) {
		return scolariteApiService.listVaccinationsRest(eleveId, niveauId, classeId, typeVaccinId, q, numeroLot);
	}

	@Override
	public VaccinationDto createVaccination(VaccinationRequestDto request) {
		return scolariteApiService.createVaccinationRest(request);
	}

	@Override
	public VaccinationDto updateVaccination(Long id, VaccinationRequestDto request) {
		return scolariteApiService.updateVaccinationRest(id, request);
	}

	@Override
	public void deleteVaccination(Long id) {
		scolariteApiService.deleteVaccinationRest(id);
	}

	@Override
	public List<ConsultationDto> listConsultations(Long eleveId, Long niveauId, Long classeId, String q) {
		return scolariteApiService.listConsultationsRest(eleveId, niveauId, classeId, q);
	}

	@Override
	public ConsultationDto createConsultation(ConsultationRequestDto request) {
		return scolariteApiService.createConsultationRest(request);
	}

	@Override
	public ConsultationDto updateConsultation(Long id, ConsultationRequestDto request) {
		return scolariteApiService.updateConsultationRest(id, request);
	}

	@Override
	public void deleteConsultation(Long id) {
		scolariteApiService.deleteConsultationRest(id);
	}

	@Override
	public List<MaladieEleveListDto> listMaladies(Long niveauId, Long classeId, String q) {
		return medicalApiService.listMaladies(niveauId, classeId, q);
	}

	@Override
	public List<MaladieEleveDto> listMaladiesByEleve(Long eleveId) {
		return medicalApiService.listMaladiesByEleve(eleveId);
	}

	@Override
	public MaladieEleveDto createEleveMaladie(Long eleveId, MaladieEleveRequestDto request) {
		return medicalApiService.createEleveMaladie(eleveId, request);
	}

	@Override
	public MaladieEleveDto updateEleveMaladie(Long eleveId, Long id, MaladieEleveRequestDto request) {
		return medicalApiService.updateEleveMaladie(eleveId, id, request);
	}

	@Override
	public void deleteEleveMaladie(Long eleveId, Long id) {
		medicalApiService.deleteEleveMaladie(eleveId, id);
	}

	@Override
	public List<AccidentDto> listAccidents(Long eleveId) {
		return accidentApiService.listAccidents(eleveId);
	}

	@Override
	public List<AccidentDto> listAccidents(Long eleveId, Long niveauId, Long classeId, String q) {
		return accidentApiService.listAccidents(eleveId, niveauId, classeId, q);
	}

	@Override
	public AccidentDto createAccident(AccidentRequestDto request) {
		return accidentApiService.createAccident(request);
	}

	@Override
	public AccidentDto updateAccident(Long id, AccidentRequestDto request) {
		return accidentApiService.updateAccident(id, request);
	}

	@Override
	public void deleteAccident(Long id) {
		accidentApiService.deleteAccident(id);
	}

	@Override
	public List<RappelVaccinationDto> listRappelsVaccination() {
		return infirmierSoapApiService.listRappelsVaccination();
	}

	@Override
	public RappelVaccinationDto createRappelVaccination(RappelVaccinationRequestDto request) {
		return infirmierSoapApiService.createRappelVaccination(request);
	}

	@Override
	public RappelVaccinationDto updateRappelVaccination(Long id, RappelVaccinationRequestDto request) {
		return infirmierSoapApiService.updateRappelVaccination(id, request);
	}

	@Override
	public void deleteRappelVaccination(Long id) {
		infirmierSoapApiService.deleteRappelVaccination(id);
	}

	@Override
	public boolean isCarnetNumeriquePresent(Long eleveId) {
		return infirmierSoapApiService.isCarnetNumeriquePresent(eleveId);
	}

	@Override
	public Long getCarnetNumeriqueVersion(Long eleveId) {
		return infirmierSoapApiService.getCarnetNumeriqueVersion(eleveId);
	}

	@Override
	public CarnetNumeriqueImageDto getCarnetNumeriqueImage(Long eleveId) {
		return infirmierSoapApiService.getCarnetNumeriqueImage(eleveId);
	}

	@Override
	public CarnetNumeriqueImageDto getCarnetNumeriqueImage(Long eleveId, Long photoId) {
		return infirmierSoapApiService.getCarnetNumeriqueImage(eleveId, photoId);
	}

	@Override
	public List<Long> listCarnetNumeriquePhotoIds(Long eleveId) {
		return infirmierSoapApiService.listCarnetNumeriquePhotoIds(eleveId);
	}

	@Override
	public void uploadCarnetNumerique(Long eleveId, String imageDataUrlOrBase64, String description) {
		infirmierSoapApiService.uploadCarnetNumerique(eleveId, imageDataUrlOrBase64, description);
	}

	@Override
	public String getCarnetNumeriqueDescription(Long eleveId) {
		return infirmierSoapApiService.getCarnetNumeriqueDescription(eleveId);
	}

	@Override
	public void deleteCarnetNumerique(Long eleveId) {
		infirmierSoapApiService.deleteCarnetNumerique(eleveId);
	}

	@Override
	public void deleteCarnetNumeriquePhoto(Long eleveId, Long photoId) {
		infirmierSoapApiService.deleteCarnetNumeriquePhoto(eleveId, photoId);
	}

	@Override
	public boolean isElevePhotoProfilPresent(Long eleveId) {
		return infirmierSoapApiService.isElevePhotoProfilPresent(eleveId);
	}

	@Override
	public CarnetNumeriqueImageDto getElevePhotoProfilImage(Long eleveId) {
		return infirmierSoapApiService.getElevePhotoProfilImage(eleveId);
	}

	@Override
	public void uploadElevePhotoProfil(Long eleveId, String imageDataUrlOrBase64) {
		infirmierSoapApiService.uploadElevePhotoProfil(eleveId, imageDataUrlOrBase64);
	}
}
