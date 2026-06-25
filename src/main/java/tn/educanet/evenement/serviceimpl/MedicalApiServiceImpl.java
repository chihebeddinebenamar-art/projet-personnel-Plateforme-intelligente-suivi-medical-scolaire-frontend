package tn.educanet.evenement.serviceimpl;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;
import org.springframework.ws.client.core.WebServiceTemplate;

import com.tn.educanet.pfe.api.vaccins.types.schema.DeleteTypeVaccinRequestType;
import com.tn.educanet.pfe.api.vaccins.types.schema.GetTypesVaccinListQueryType;
import com.tn.educanet.pfe.api.vaccins.types.schema.TypeVaccinDtoList;
import com.tn.educanet.pfe.api.vaccins.types.schema.TypeVaccinRequest;
import com.tn.educanet.pfe.api.vaccins.types.schema.UpdateTypeVaccinRequestType;
import jakarta.xml.bind.JAXBElement;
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
import tn.educanet.evenement.service.AccidentApiService;
import tn.educanet.evenement.service.InfirmierSoapApiService;
import tn.educanet.evenement.service.MedicalApiService;
import tn.educanet.evenement.service.ScolariteApiService;

@Service
@Primary
public class MedicalApiServiceImpl implements MedicalApiService {

	private final WebServiceTemplate webServiceTemplate;
	private final ScolariteApiService scolariteApiService;
	private final AccidentApiService accidentApiService;
	private final InfirmierSoapApiService infirmierSoapApiService;

	private final com.tn.educanet.pfe.api.vaccins.types.schema.ObjectFactory typeVaccinFactory = new com.tn.educanet.pfe.api.vaccins.types.schema.ObjectFactory();
	public MedicalApiServiceImpl(WebServiceTemplate webServiceTemplate, ScolariteApiService scolariteApiService,
			AccidentApiService accidentApiService, InfirmierSoapApiService infirmierSoapApiService) {
		this.webServiceTemplate = webServiceTemplate;
		this.scolariteApiService = scolariteApiService;
		this.accidentApiService = accidentApiService;
		this.infirmierSoapApiService = infirmierSoapApiService;
	}

	@Override
	public FicheMedicaleDto ficheMedicale(Long eleveId) {
		FicheMedicaleDto f = new FicheMedicaleDto();
		f.setEleve(scolariteApiService.getEleveById(eleveId));
		f.setVaccinations(listVaccinations(eleveId));
		f.setConsultations(listConsultations(eleveId));
		f.setAccidents(accidentApiService.listAccidents(eleveId));
		f.setMaladies(listMaladiesByEleve(eleveId));
		f.setCarnetNumeriquePresent(infirmierSoapApiService.isCarnetNumeriquePresent(eleveId));
		f.setCarnetNumeriqueVersion(infirmierSoapApiService.getCarnetNumeriqueVersion(eleveId));
		f.setCarnetNumeriqueDescription(infirmierSoapApiService.getCarnetNumeriqueDescription(eleveId));
		f.setCarnetNumeriquePhotoIds(new ArrayList<>(infirmierSoapApiService.listCarnetNumeriquePhotoIds(eleveId)));
		return f;
	}

	@Override
	public List<TypeVaccinDto> listTypesVaccins() {
		GetTypesVaccinListQueryType q = typeVaccinFactory.createGetTypesVaccinListQueryType();
		@SuppressWarnings("unchecked")
		JAXBElement<TypeVaccinDtoList> response = (JAXBElement<TypeVaccinDtoList>) webServiceTemplate
				.marshalSendAndReceive(typeVaccinFactory.createGetTypesVaccinListQuery(q));
		if (response == null || response.getValue() == null || response.getValue().getItem() == null) {
			return Collections.emptyList();
		}
		return response.getValue().getItem().stream().map(this::mapSoapTypeVaccin).toList();
	}

	@Override
	public TypeVaccinDto createTypeVaccin(TypeVaccinRequestDto request) {
		TypeVaccinRequest body = typeVaccinFactory.createTypeVaccinRequest();
		body.setNom(request.getNom());
		body.setQuantiteInitiale(request.getQuantiteInitiale());
		@SuppressWarnings("unchecked")
		JAXBElement<com.tn.educanet.pfe.api.vaccins.types.schema.TypeVaccinDto> response = (JAXBElement<com.tn.educanet.pfe.api.vaccins.types.schema.TypeVaccinDto>) webServiceTemplate
				.marshalSendAndReceive(typeVaccinFactory.createPostTypeVaccinBody(body));
		return response == null || response.getValue() == null ? null : mapSoapTypeVaccin(response.getValue());
	}

	@Override
	public TypeVaccinDto updateTypeVaccin(Long id, TypeVaccinRequestDto request) {
		UpdateTypeVaccinRequestType wrap = typeVaccinFactory.createUpdateTypeVaccinRequestType();
		wrap.setId(id);
		TypeVaccinRequest body = typeVaccinFactory.createTypeVaccinRequest();
		body.setNom(request.getNom());
		body.setQuantiteInitiale(request.getQuantiteInitiale());
		wrap.setBody(body);
		@SuppressWarnings("unchecked")
		JAXBElement<com.tn.educanet.pfe.api.vaccins.types.schema.TypeVaccinDto> response = (JAXBElement<com.tn.educanet.pfe.api.vaccins.types.schema.TypeVaccinDto>) webServiceTemplate
				.marshalSendAndReceive(typeVaccinFactory.createPutTypeVaccinBody(wrap));
		return response == null || response.getValue() == null ? null : mapSoapTypeVaccin(response.getValue());
	}

	@Override
	public void deleteTypeVaccin(Long id) {
		DeleteTypeVaccinRequestType del = typeVaccinFactory.createDeleteTypeVaccinRequestType();
		del.setId(id);
		webServiceTemplate.marshalSendAndReceive(typeVaccinFactory.createDeleteTypeVaccinRequest(del));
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
		return scolariteApiService.listMaladiesRest(niveauId, classeId, q);
	}

	@Override
	public List<MaladieEleveDto> listMaladiesByEleve(Long eleveId) {
		return scolariteApiService.listMaladiesByEleveRest(eleveId);
	}

	@Override
	public MaladieEleveDto createEleveMaladie(Long eleveId, MaladieEleveRequestDto request) {
		return scolariteApiService.createEleveMaladieRest(eleveId, request);
	}

	@Override
	public MaladieEleveDto updateEleveMaladie(Long eleveId, Long id, MaladieEleveRequestDto request) {
		return scolariteApiService.updateEleveMaladieRest(eleveId, id, request);
	}

	@Override
	public void deleteEleveMaladie(Long eleveId, Long id) {
		scolariteApiService.deleteEleveMaladieRest(eleveId, id);
	}

	private TypeVaccinDto mapSoapTypeVaccin(com.tn.educanet.pfe.api.vaccins.types.schema.TypeVaccinDto soap) {
		TypeVaccinDto dto = new TypeVaccinDto();
		dto.setId(soap.getId());
		dto.setNom(soap.getNom());
		if (soap.getQuantiteTotale() != null) {
			dto.setQuantiteTotale(soap.getQuantiteTotale());
		}
		return dto;
	}

}
