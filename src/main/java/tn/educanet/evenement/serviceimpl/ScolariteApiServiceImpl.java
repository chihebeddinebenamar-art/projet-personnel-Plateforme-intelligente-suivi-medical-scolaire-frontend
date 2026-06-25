package tn.educanet.evenement.serviceimpl;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.w3c.dom.Element;
import org.w3c.dom.Node;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import org.springframework.ws.client.core.WebServiceTemplate;
import org.springframework.xml.transform.StringSource;

import com.tn.educanet.pfe.api.classes.schema.ClasseDtoList;
import com.tn.educanet.pfe.api.classes.schema.ClasseRequest;
import com.tn.educanet.pfe.api.classes.schema.DeleteClasseRequestType;
import com.tn.educanet.pfe.api.classes.schema.GetClassesListQueryType;
import com.tn.educanet.pfe.api.classes.schema.UpdateClasseRequestType;
import com.tn.educanet.pfe.api.eleves.schema.DeleteEleveRequestType;
import com.tn.educanet.pfe.api.eleves.schema.EleveDtoList;
import com.tn.educanet.pfe.api.eleves.schema.EleveRequest;
import com.tn.educanet.pfe.api.eleves.schema.GetElevesListQueryType;
import com.tn.educanet.pfe.api.eleves.schema.UpdateEleveRequestType;
import com.tn.educanet.pfe.api.eleves.schema.VerifierParentRequestType;
import com.tn.educanet.pfe.api.eleves.schema.VerifierParentResponseType;
import com.tn.educanet.pfe.api.niveaux.schema.DeleteNiveauRequestType;
import com.tn.educanet.pfe.api.niveaux.schema.GetNiveauxListQueryType;
import com.tn.educanet.pfe.api.niveaux.schema.NiveauDtoList;
import com.tn.educanet.pfe.api.niveaux.schema.NiveauRequest;
import com.tn.educanet.pfe.api.niveaux.schema.UpdateNiveauRequestType;
import com.tn.educanet.pfe.api.vaccinations.schema.DeleteVaccinationRequestType;
import com.tn.educanet.pfe.api.vaccinations.schema.GetVaccinationsListQueryType;
import com.tn.educanet.pfe.api.vaccinations.schema.UpdateVaccinationRequestType;
import com.tn.educanet.pfe.api.vaccinations.schema.VaccinationDtoList;
import com.tn.educanet.pfe.api.vaccinations.schema.VaccinationRequest;
import com.tn.educanet.pfe.api.vaccins.types.schema.DeleteTypeVaccinRequestType;
import com.tn.educanet.pfe.api.vaccins.types.schema.GetTypesVaccinListQueryType;
import com.tn.educanet.pfe.api.vaccins.types.schema.TypeVaccinDtoList;
import com.tn.educanet.pfe.api.vaccins.types.schema.TypeVaccinRequest;
import com.tn.educanet.pfe.api.vaccins.types.schema.UpdateTypeVaccinRequestType;

import jakarta.xml.bind.JAXBElement;
import javax.xml.datatype.DatatypeFactory;
import javax.xml.datatype.XMLGregorianCalendar;
import javax.xml.transform.dom.DOMResult;
import tn.educanet.evenement.model.ChangeParentPasswordResult;
import tn.educanet.evenement.model.ClasseDto;
import tn.educanet.evenement.model.ConsultationDto;
import tn.educanet.evenement.model.ConsultationRequestDto;
import tn.educanet.evenement.model.AiRecommendationDto;
import tn.educanet.evenement.model.EleveDto;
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
import tn.educanet.evenement.service.ScolariteApiService;

/**
 * Client scolarité vers le backend PFE en REST ({@code /api/niveaux}, {@code /api/classes},
 * {@code /api/eleves}). Le SOAP backend n’expose pas ces opérations (404 sur {@code /soap}).
 */
@Service
@Primary
public class ScolariteApiServiceImpl implements ScolariteApiService {

	private static final String ELEVES_NS = "http://www.educanet.tn.com/pfe/api/eleves/schema";

	private final WebServiceTemplate webServiceTemplate;
	private final com.tn.educanet.pfe.api.niveaux.schema.ObjectFactory niveauFactory = new com.tn.educanet.pfe.api.niveaux.schema.ObjectFactory();
	private final com.tn.educanet.pfe.api.classes.schema.ObjectFactory classeFactory = new com.tn.educanet.pfe.api.classes.schema.ObjectFactory();
	private final com.tn.educanet.pfe.api.eleves.schema.ObjectFactory eleveFactory = new com.tn.educanet.pfe.api.eleves.schema.ObjectFactory();
	private final com.tn.educanet.pfe.api.vaccins.types.schema.ObjectFactory typeVaccinFactory = new com.tn.educanet.pfe.api.vaccins.types.schema.ObjectFactory();
	private final com.tn.educanet.pfe.api.vaccinations.schema.ObjectFactory vaccinationFactory = new com.tn.educanet.pfe.api.vaccinations.schema.ObjectFactory();
	private final com.tn.educanet.pfe.api.consultations.schema.ObjectFactory consultationFactory = new com.tn.educanet.pfe.api.consultations.schema.ObjectFactory();
	private final com.tn.educanet.pfe.api.maladies.schema.ObjectFactory maladiesFactory = new com.tn.educanet.pfe.api.maladies.schema.ObjectFactory();
	private final com.tn.educanet.pfe.api.eleves.maladies.schema.ObjectFactory eleveMaladiesFactory = new com.tn.educanet.pfe.api.eleves.maladies.schema.ObjectFactory();

	public ScolariteApiServiceImpl(WebServiceTemplate webServiceTemplate) {
		this.webServiceTemplate = webServiceTemplate;
	}

	@Override
	public List<NiveauDto> listNiveaux(String annee, String nom) {
		GetNiveauxListQueryType query = niveauFactory.createGetNiveauxListQueryType();
		query.setAnnee(annee);
		query.setNom(nom);
		@SuppressWarnings("unchecked")
		JAXBElement<NiveauDtoList> response = (JAXBElement<NiveauDtoList>) webServiceTemplate
				.marshalSendAndReceive(niveauFactory.createGetNiveauxListQuery(query));
		if (response == null || response.getValue() == null || response.getValue().getItem() == null) {
			return Collections.emptyList();
		}
		List<NiveauDto> out = new ArrayList<>();
		for (com.tn.educanet.pfe.api.niveaux.schema.NiveauDto item : response.getValue().getItem()) {
			out.add(mapNiveau(item));
		}
		return out;
	}

	@Override
	public NiveauDto getNiveauById(Long id) {
		if (id == null) {
			return null;
		}
		return listNiveaux(null, null).stream().filter(n -> id.equals(n.getId())).findFirst().orElse(null);
	}

	@Override
	public NiveauDto createNiveau(NiveauDto request) {
		NiveauRequest body = niveauFactory.createNiveauRequest();
		body.setNom(request.getNom());
		body.setAnneeScolaire(request.getAnneeScolaire());
		@SuppressWarnings("unchecked")
		JAXBElement<com.tn.educanet.pfe.api.niveaux.schema.NiveauDto> response = (JAXBElement<com.tn.educanet.pfe.api.niveaux.schema.NiveauDto>) webServiceTemplate
				.marshalSendAndReceive(niveauFactory.createPostNiveauBody(body));
		return response == null || response.getValue() == null ? null : mapNiveau(response.getValue());
	}

	@Override
	public NiveauDto updateNiveau(Long id, NiveauDto request) {
		UpdateNiveauRequestType wrap = niveauFactory.createUpdateNiveauRequestType();
		wrap.setId(id);
		NiveauRequest body = niveauFactory.createNiveauRequest();
		body.setNom(request.getNom());
		body.setAnneeScolaire(request.getAnneeScolaire());
		wrap.setBody(body);
		@SuppressWarnings("unchecked")
		JAXBElement<com.tn.educanet.pfe.api.niveaux.schema.NiveauDto> response = (JAXBElement<com.tn.educanet.pfe.api.niveaux.schema.NiveauDto>) webServiceTemplate
				.marshalSendAndReceive(niveauFactory.createPutNiveauBody(wrap));
		return response == null || response.getValue() == null ? null : mapNiveau(response.getValue());
	}

	@Override
	public void deleteNiveau(Long id) {
		DeleteNiveauRequestType del = niveauFactory.createDeleteNiveauRequestType();
		del.setId(id);
		webServiceTemplate.marshalSendAndReceive(niveauFactory.createDeleteNiveauRequest(del));
	}

	@Override
	public List<ClasseDto> listClasses(Long niveauId, String nom) {
		GetClassesListQueryType query = classeFactory.createGetClassesListQueryType();
		query.setNiveauId(niveauId);
		query.setNom(nom);
		@SuppressWarnings("unchecked")
		JAXBElement<ClasseDtoList> response = (JAXBElement<ClasseDtoList>) webServiceTemplate
				.marshalSendAndReceive(classeFactory.createGetClassesListQuery(query));
		if (response == null || response.getValue() == null || response.getValue().getItem() == null) {
			return Collections.emptyList();
		}
		List<ClasseDto> out = new ArrayList<>();
		for (com.tn.educanet.pfe.api.classes.schema.ClasseDto item : response.getValue().getItem()) {
			out.add(mapClasse(item));
		}
		return out;
	}

	@Override
	public ClasseDto getClasseById(Long id) {
		if (id == null) {
			return null;
		}
		return listClasses(null, null).stream().filter(c -> id.equals(c.getId())).findFirst().orElse(null);
	}

	@Override
	public ClasseDto createClasse(ClasseDto request) {
		ClasseRequest body = classeFactory.createClasseRequest();
		body.setNom(request.getNom());
		body.setNiveauId(request.getNiveauId() != null ? request.getNiveauId() : 0L);
		@SuppressWarnings("unchecked")
		JAXBElement<com.tn.educanet.pfe.api.classes.schema.ClasseDto> response = (JAXBElement<com.tn.educanet.pfe.api.classes.schema.ClasseDto>) webServiceTemplate
				.marshalSendAndReceive(classeFactory.createPostClasseBody(body));
		return response == null || response.getValue() == null ? null : mapClasse(response.getValue());
	}

	@Override
	public ClasseDto updateClasse(Long id, ClasseDto request) {
		UpdateClasseRequestType wrap = classeFactory.createUpdateClasseRequestType();
		wrap.setId(id);
		ClasseRequest body = classeFactory.createClasseRequest();
		body.setNom(request.getNom());
		body.setNiveauId(request.getNiveauId() != null ? request.getNiveauId() : 0L);
		wrap.setBody(body);
		@SuppressWarnings("unchecked")
		JAXBElement<com.tn.educanet.pfe.api.classes.schema.ClasseDto> response = (JAXBElement<com.tn.educanet.pfe.api.classes.schema.ClasseDto>) webServiceTemplate
				.marshalSendAndReceive(classeFactory.createPutClasseBody(wrap));
		return response == null || response.getValue() == null ? null : mapClasse(response.getValue());
	}

	@Override
	public void deleteClasse(Long id) {
		DeleteClasseRequestType del = classeFactory.createDeleteClasseRequestType();
		del.setId(id);
		webServiceTemplate.marshalSendAndReceive(classeFactory.createDeleteClasseRequest(del));
	}

	@Override
	public List<ClasseDto> classesByNiveau(Long niveauId) {
		return listClasses(niveauId, null);
	}

	@Override
	public List<EleveDto> listEleves(Long niveauId, Long classeId, String q) {
		GetElevesListQueryType query = eleveFactory.createGetElevesListQueryType();
		query.setNiveauId(niveauId);
		query.setClasseId(classeId);
		query.setQ(q);
		@SuppressWarnings("unchecked")
		JAXBElement<EleveDtoList> response = (JAXBElement<EleveDtoList>) webServiceTemplate
				.marshalSendAndReceive(eleveFactory.createGetElevesListQuery(query));
		if (response == null || response.getValue() == null || response.getValue().getItem() == null) {
			return Collections.emptyList();
		}
		List<EleveDto> out = new ArrayList<>();
		for (com.tn.educanet.pfe.api.eleves.schema.EleveDto item : response.getValue().getItem()) {
			out.add(mapEleve(item));
		}
		return out;
	}

	@Override
	public EleveDto getEleveById(Long eleveId) {
		if (eleveId == null) {
			return null;
		}
		return listEleves(null, null, null).stream().filter(e -> eleveId.equals(e.getId())).findFirst().orElse(null);
	}

	@Override
	public EleveDto createEleve(EleveDto request) {
		EleveRequest body = toSoapEleveRequest(request);
		@SuppressWarnings("unchecked")
		JAXBElement<com.tn.educanet.pfe.api.eleves.schema.EleveDto> response = (JAXBElement<com.tn.educanet.pfe.api.eleves.schema.EleveDto>) webServiceTemplate
				.marshalSendAndReceive(eleveFactory.createPostEleveBody(body));
		return response == null || response.getValue() == null ? null : mapEleve(response.getValue());
	}

	@Override
	public EleveDto updateEleve(Long id, EleveDto request) {
		UpdateEleveRequestType wrap = eleveFactory.createUpdateEleveRequestType();
		wrap.setId(id);
		wrap.setBody(toSoapEleveRequest(request));
		@SuppressWarnings("unchecked")
		JAXBElement<com.tn.educanet.pfe.api.eleves.schema.EleveDto> response = (JAXBElement<com.tn.educanet.pfe.api.eleves.schema.EleveDto>) webServiceTemplate
				.marshalSendAndReceive(eleveFactory.createPutEleveBody(wrap));
		return response == null || response.getValue() == null ? null : mapEleve(response.getValue());
	}

	@Override
	public void deleteEleve(Long id) {
		DeleteEleveRequestType del = eleveFactory.createDeleteEleveRequestType();
		del.setId(id);
		webServiceTemplate.marshalSendAndReceive(eleveFactory.createDeleteEleveRequest(del));
	}

	@Override
	public List<EleveDto> elevesByClasse(Long classeId) {
		return listEleves(null, classeId, null);
	}

	@Override
	public List<TypeVaccinDto> listTypesVaccinsRest() {
		GetTypesVaccinListQueryType q = typeVaccinFactory.createGetTypesVaccinListQueryType();
		@SuppressWarnings("unchecked")
		JAXBElement<TypeVaccinDtoList> response = (JAXBElement<TypeVaccinDtoList>) webServiceTemplate
				.marshalSendAndReceive(typeVaccinFactory.createGetTypesVaccinListQuery(q));
		if (response == null || response.getValue() == null || response.getValue().getItem() == null) {
			return Collections.emptyList();
		}
		List<TypeVaccinDto> out = new ArrayList<>();
		for (com.tn.educanet.pfe.api.vaccins.types.schema.TypeVaccinDto item : response.getValue().getItem()) {
			out.add(mapTypeVaccin(item));
		}
		return out;
	}

	@Override
	public TypeVaccinDto createTypeVaccinRest(TypeVaccinRequestDto request) {
		TypeVaccinRequest body = typeVaccinFactory.createTypeVaccinRequest();
		body.setNom(request.getNom());
		body.setQuantiteInitiale(request.getQuantiteInitiale());
		@SuppressWarnings("unchecked")
		JAXBElement<com.tn.educanet.pfe.api.vaccins.types.schema.TypeVaccinDto> response = (JAXBElement<com.tn.educanet.pfe.api.vaccins.types.schema.TypeVaccinDto>) webServiceTemplate
				.marshalSendAndReceive(typeVaccinFactory.createPostTypeVaccinBody(body));
		return response == null || response.getValue() == null ? null : mapTypeVaccin(response.getValue());
	}

	@Override
	public TypeVaccinDto updateTypeVaccinRest(Long id, TypeVaccinRequestDto request) {
		UpdateTypeVaccinRequestType wrap = typeVaccinFactory.createUpdateTypeVaccinRequestType();
		wrap.setId(id);
		TypeVaccinRequest body = typeVaccinFactory.createTypeVaccinRequest();
		body.setNom(request.getNom());
		body.setQuantiteInitiale(request.getQuantiteInitiale());
		wrap.setBody(body);
		@SuppressWarnings("unchecked")
		JAXBElement<com.tn.educanet.pfe.api.vaccins.types.schema.TypeVaccinDto> response = (JAXBElement<com.tn.educanet.pfe.api.vaccins.types.schema.TypeVaccinDto>) webServiceTemplate
				.marshalSendAndReceive(typeVaccinFactory.createPutTypeVaccinBody(wrap));
		return response == null || response.getValue() == null ? null : mapTypeVaccin(response.getValue());
	}

	@Override
	public void deleteTypeVaccinRest(Long id) {
		DeleteTypeVaccinRequestType del = typeVaccinFactory.createDeleteTypeVaccinRequestType();
		del.setId(id);
		webServiceTemplate.marshalSendAndReceive(typeVaccinFactory.createDeleteTypeVaccinRequest(del));
	}

	@Override
	public List<VaccinationDto> listVaccinationsRest(Long eleveId, Long niveauId, Long classeId, Long typeVaccinId,
			String q, String numeroLot) {
		GetVaccinationsListQueryType query = vaccinationFactory.createGetVaccinationsListQueryType();
		query.setEleveId(eleveId);
		query.setNiveauId(niveauId);
		query.setClasseId(classeId);
		query.setTypeVaccinId(typeVaccinId);
		query.setQ(q);
		query.setNumeroLot(numeroLot);
		@SuppressWarnings("unchecked")
		JAXBElement<VaccinationDtoList> response = (JAXBElement<VaccinationDtoList>) webServiceTemplate
				.marshalSendAndReceive(vaccinationFactory.createGetVaccinationsListQuery(query));
		if (response == null || response.getValue() == null || response.getValue().getItem() == null) {
			return Collections.emptyList();
		}
		List<VaccinationDto> out = new ArrayList<>();
		for (com.tn.educanet.pfe.api.vaccinations.schema.VaccinationDto item : response.getValue().getItem()) {
			out.add(mapVaccination(item));
		}
		return out;
	}

	@Override
	public VaccinationDto createVaccinationRest(VaccinationRequestDto request) {
		VaccinationRequest body = vaccinationFactory.createVaccinationRequest();
		body.setEleveId(request.getEleveId() != null ? request.getEleveId() : 0L);
		body.setTypeVaccinId(request.getTypeVaccinId() != null ? request.getTypeVaccinId() : 0L);
		body.setDateVaccination(toXmlDate(request.getDateVaccination()));
		body.setDatePrevue(toXmlDate(request.getDatePrevue()));
		body.setNumeroLot(request.getNumeroLot());
		setOptionalString(body, "setStatus", normalizeVaccinationStatusForSoap(request.getStatus()));
		@SuppressWarnings("unchecked")
		JAXBElement<com.tn.educanet.pfe.api.vaccinations.schema.VaccinationDto> response = (JAXBElement<com.tn.educanet.pfe.api.vaccinations.schema.VaccinationDto>) webServiceTemplate
				.marshalSendAndReceive(vaccinationFactory.createPostVaccinationBody(body));
		return response == null || response.getValue() == null ? null : mapVaccination(response.getValue());
	}

	@Override
	public VaccinationDto updateVaccinationRest(Long id, VaccinationRequestDto request) {
		UpdateVaccinationRequestType wrap = vaccinationFactory.createUpdateVaccinationRequestType();
		wrap.setId(id);
		VaccinationRequest body = vaccinationFactory.createVaccinationRequest();
		body.setEleveId(request.getEleveId() != null ? request.getEleveId() : 0L);
		body.setTypeVaccinId(request.getTypeVaccinId() != null ? request.getTypeVaccinId() : 0L);
		body.setDateVaccination(toXmlDate(request.getDateVaccination()));
		body.setDatePrevue(toXmlDate(request.getDatePrevue()));
		body.setNumeroLot(request.getNumeroLot());
		setOptionalString(body, "setStatus", normalizeVaccinationStatusForSoap(request.getStatus()));
		wrap.setBody(body);
		@SuppressWarnings("unchecked")
		JAXBElement<com.tn.educanet.pfe.api.vaccinations.schema.VaccinationDto> response = (JAXBElement<com.tn.educanet.pfe.api.vaccinations.schema.VaccinationDto>) webServiceTemplate
				.marshalSendAndReceive(vaccinationFactory.createPutVaccinationBody(wrap));
		return response == null || response.getValue() == null ? null : mapVaccination(response.getValue());
	}

	@Override
	public void deleteVaccinationRest(Long id) {
		DeleteVaccinationRequestType del = vaccinationFactory.createDeleteVaccinationRequestType();
		del.setId(id);
		webServiceTemplate.marshalSendAndReceive(vaccinationFactory.createDeleteVaccinationRequest(del));
	}

	@Override
	public List<ConsultationDto> listConsultationsRest(Long eleveId, Long niveauId, Long classeId, String q) {
		com.tn.educanet.pfe.api.consultations.schema.GetConsultationsListQueryType query = consultationFactory
				.createGetConsultationsListQueryType();
		query.setEleveId(eleveId);
		query.setNiveauId(niveauId);
		query.setClasseId(classeId);
		query.setQ(q);
		@SuppressWarnings("unchecked")
		JAXBElement<com.tn.educanet.pfe.api.consultations.schema.ConsultationDtoList> response = (JAXBElement<com.tn.educanet.pfe.api.consultations.schema.ConsultationDtoList>) webServiceTemplate
				.marshalSendAndReceive(consultationFactory.createGetConsultationsListQuery(query));
		if (response == null || response.getValue() == null || response.getValue().getItem() == null) {
			return Collections.emptyList();
		}
		List<ConsultationDto> out = new ArrayList<>();
		for (com.tn.educanet.pfe.api.consultations.schema.ConsultationDto item : response.getValue().getItem()) {
			out.add(mapConsultation(item));
		}
		return out;
	}

	@Override
	public ConsultationDto createConsultationRest(ConsultationRequestDto request) {
		com.tn.educanet.pfe.api.consultations.schema.ConsultationRequest body = toSoapConsultationRequest(request);
		@SuppressWarnings("unchecked")
		JAXBElement<com.tn.educanet.pfe.api.consultations.schema.ConsultationDto> response = (JAXBElement<com.tn.educanet.pfe.api.consultations.schema.ConsultationDto>) webServiceTemplate
				.marshalSendAndReceive(consultationFactory.createPostConsultationBody(body));
		return response == null || response.getValue() == null ? null : mapConsultation(response.getValue());
	}

	@Override
	public ConsultationDto updateConsultationRest(Long id, ConsultationRequestDto request) {
		com.tn.educanet.pfe.api.consultations.schema.UpdateConsultationRequestType wrap = consultationFactory
				.createUpdateConsultationRequestType();
		wrap.setId(id != null ? id : 0L);
		wrap.setBody(toSoapConsultationRequest(request));
		@SuppressWarnings("unchecked")
		JAXBElement<com.tn.educanet.pfe.api.consultations.schema.ConsultationDto> response = (JAXBElement<com.tn.educanet.pfe.api.consultations.schema.ConsultationDto>) webServiceTemplate
				.marshalSendAndReceive(consultationFactory.createPutConsultationBody(wrap));
		return response == null || response.getValue() == null ? null : mapConsultation(response.getValue());
	}

	@Override
	public void deleteConsultationRest(Long id) {
		com.tn.educanet.pfe.api.consultations.schema.DeleteConsultationRequestType del = consultationFactory
				.createDeleteConsultationRequestType();
		del.setId(id != null ? id : 0L);
		webServiceTemplate.marshalSendAndReceive(consultationFactory.createDeleteConsultationRequest(del));
	}

	@Override
	public List<MaladieEleveListDto> listMaladiesRest(Long niveauId, Long classeId, String q) {
		com.tn.educanet.pfe.api.maladies.schema.GetMaladiesListQueryType query = maladiesFactory
				.createGetMaladiesListQueryType();
		query.setNiveauId(niveauId);
		query.setClasseId(classeId);
		query.setQ(q);
		@SuppressWarnings("unchecked")
		JAXBElement<com.tn.educanet.pfe.api.maladies.schema.MaladieEleveListDtoList> response = (JAXBElement<com.tn.educanet.pfe.api.maladies.schema.MaladieEleveListDtoList>) webServiceTemplate
				.marshalSendAndReceive(maladiesFactory.createGetMaladiesListQuery(query));
		if (response == null || response.getValue() == null || response.getValue().getItem() == null) {
			return Collections.emptyList();
		}
		List<MaladieEleveListDto> out = new ArrayList<>();
		for (com.tn.educanet.pfe.api.maladies.schema.MaladieEleveListDto item : response.getValue().getItem()) {
			out.add(mapMaladieListRow(item));
		}
		return out;
	}

	@Override
	public List<MaladieEleveDto> listMaladiesByEleveRest(Long eleveId) {
		com.tn.educanet.pfe.api.eleves.maladies.schema.GetEleveMaladiesListQueryType query = eleveMaladiesFactory
				.createGetEleveMaladiesListQueryType();
		query.setEleveId(eleveId != null ? eleveId : 0L);
		@SuppressWarnings("unchecked")
		JAXBElement<com.tn.educanet.pfe.api.eleves.maladies.schema.MaladieEleveDtoList> response = (JAXBElement<com.tn.educanet.pfe.api.eleves.maladies.schema.MaladieEleveDtoList>) webServiceTemplate
				.marshalSendAndReceive(eleveMaladiesFactory.createGetEleveMaladiesListQuery(query));
		if (response == null || response.getValue() == null || response.getValue().getItem() == null) {
			return Collections.emptyList();
		}
		List<MaladieEleveDto> out = new ArrayList<>();
		for (com.tn.educanet.pfe.api.eleves.maladies.schema.MaladieEleveDto item : response.getValue().getItem()) {
			out.add(mapMaladieEleve(item));
		}
		return out;
	}

	@Override
	public MaladieEleveDto createEleveMaladieRest(Long eleveId, MaladieEleveRequestDto request) {
		com.tn.educanet.pfe.api.eleves.maladies.schema.CreateEleveMaladieRequestType wrap = eleveMaladiesFactory
				.createCreateEleveMaladieRequestType();
		wrap.setEleveId(eleveId != null ? eleveId : 0L);
		wrap.setBody(toSoapMaladieRequest(request));
		@SuppressWarnings("unchecked")
		JAXBElement<com.tn.educanet.pfe.api.eleves.maladies.schema.MaladieEleveDto> response = (JAXBElement<com.tn.educanet.pfe.api.eleves.maladies.schema.MaladieEleveDto>) webServiceTemplate
				.marshalSendAndReceive(eleveMaladiesFactory.createPostMaladieBody(wrap));
		return response == null || response.getValue() == null ? null : mapMaladieEleve(response.getValue());
	}

	@Override
	public MaladieEleveDto updateEleveMaladieRest(Long eleveId, Long id, MaladieEleveRequestDto request) {
		com.tn.educanet.pfe.api.eleves.maladies.schema.UpdateEleveMaladieRequestType wrap = eleveMaladiesFactory
				.createUpdateEleveMaladieRequestType();
		wrap.setEleveId(eleveId != null ? eleveId : 0L);
		wrap.setId(id != null ? id : 0L);
		wrap.setBody(toSoapMaladieRequest(request));
		@SuppressWarnings("unchecked")
		JAXBElement<com.tn.educanet.pfe.api.eleves.maladies.schema.MaladieEleveDto> response = (JAXBElement<com.tn.educanet.pfe.api.eleves.maladies.schema.MaladieEleveDto>) webServiceTemplate
				.marshalSendAndReceive(eleveMaladiesFactory.createPutMaladieBody(wrap));
		return response == null || response.getValue() == null ? null : mapMaladieEleve(response.getValue());
	}

	@Override
	public void deleteEleveMaladieRest(Long eleveId, Long id) {
		com.tn.educanet.pfe.api.eleves.maladies.schema.DeleteEleveMaladieRequestType del = eleveMaladiesFactory
				.createDeleteEleveMaladieRequestType();
		del.setEleveId(eleveId != null ? eleveId : 0L);
		del.setId(id != null ? id : 0L);
		webServiceTemplate.marshalSendAndReceive(eleveMaladiesFactory.createDeleteEleveMaladieRequest(del));
	}

	@Override
	public boolean verifyParentLogin(String numeroTelephone, String motDePasse) {
		if (!StringUtils.hasText(numeroTelephone) || !StringUtils.hasText(motDePasse)) {
			return false;
		}
		try {
			VerifierParentRequestType body = eleveFactory.createVerifierParentRequestType();
			body.setNumeroTelephone(numeroTelephone.trim());
			body.setMotDePasse(motDePasse);
			@SuppressWarnings("unchecked")
			JAXBElement<VerifierParentResponseType> response = (JAXBElement<VerifierParentResponseType>) webServiceTemplate
					.marshalSendAndReceive(eleveFactory.createVerifierParentBody(body));
			if (response == null || response.getValue() == null) {
				return false;
			}
			return response.getValue().isOk();
		} catch (Exception e) {
			return false;
		}
	}

	@Override
	public ChangeParentPasswordResult changeParentPassword(String numeroTelephone, String ancienMotDePasse,
			String nouveauMotDePasse) {
		if (!StringUtils.hasText(numeroTelephone) || !StringUtils.hasText(ancienMotDePasse)
				|| !StringUtils.hasText(nouveauMotDePasse)) {
			return new ChangeParentPasswordResult(false, "Tous les champs sont obligatoires.");
		}
		try {
			String tel = numeroTelephone.replaceAll("\\s+", "").trim();
			String xml = "<ns2:ChangeParentPasswordBody xmlns:ns2=\"" + ELEVES_NS + "\">"
					+ "<ns2:numeroTelephone>" + escapeXml(tel) + "</ns2:numeroTelephone>"
					+ "<ns2:ancienMotDePasse>" + escapeXml(ancienMotDePasse) + "</ns2:ancienMotDePasse>"
					+ "<ns2:nouveauMotDePasse>" + escapeXml(nouveauMotDePasse) + "</ns2:nouveauMotDePasse>"
					+ "</ns2:ChangeParentPasswordBody>";
			DOMResult result = new DOMResult();
			webServiceTemplate.sendSourceAndReceiveToResult(new StringSource(xml), result);
			Element root = extractRootElement(result.getNode());
			if (root == null) {
				return new ChangeParentPasswordResult(false, "Réponse du serveur invalide.");
			}
			String ok = firstChildText(root, "ok");
			String msg = firstChildText(root, "message");
			boolean success = "true".equalsIgnoreCase(ok);
			if (success) {
				return new ChangeParentPasswordResult(true, null);
			}
			return new ChangeParentPasswordResult(false,
					StringUtils.hasText(msg) ? msg : "Impossible de modifier le mot de passe.");
		} catch (Exception e) {
			return new ChangeParentPasswordResult(false, "Service indisponible. Réessayez plus tard.");
		}
	}

	@Override
	public String verifyLoginRole(String login, String motDePasse) {
		if (!StringUtils.hasText(login) || !StringUtils.hasText(motDePasse)) {
			return null;
		}
		try {
			String xml = "<ns2:VerifierCompteBody xmlns:ns2=\"" + ELEVES_NS + "\">"
					+ "<ns2:login>" + escapeXml(login.trim()) + "</ns2:login>"
					+ "<ns2:motDePasse>" + escapeXml(motDePasse) + "</ns2:motDePasse>"
					+ "</ns2:VerifierCompteBody>";
			DOMResult result = new DOMResult();
			webServiceTemplate.sendSourceAndReceiveToResult(new StringSource(xml), result);
			Element root = extractRootElement(result.getNode());
			if (root == null) {
				return null;
			}
			String ok = firstChildText(root, "ok");
			if (!"true".equalsIgnoreCase(ok)) {
				return null;
			}
			String role = firstChildText(root, "role");
			return StringUtils.hasText(role) ? role.trim().toUpperCase() : null;
		} catch (Exception e) {
			return null;
		}
	}

	@Override
	public List<ParentNotificationDto> listParentNotifications(String numeroTelephone) {
		if (!StringUtils.hasText(numeroTelephone)) {
			return Collections.emptyList();
		}
		try {
			String xml = "<ns2:GetParentNotificationsBody xmlns:ns2=\"" + ELEVES_NS + "\">"
					+ "<ns2:numeroTelephone>" + escapeXml(numeroTelephone.replaceAll("\\s+", "").trim())
					+ "</ns2:numeroTelephone>"
					+ "</ns2:GetParentNotificationsBody>";
			DOMResult result = new DOMResult();
			webServiceTemplate.sendSourceAndReceiveToResult(new StringSource(xml), result);
			Element root = extractRootElement(result.getNode());
			if (root == null) {
				return Collections.emptyList();
			}
			var itemNodes = root.getElementsByTagNameNS("*", "item");
			List<ParentNotificationDto> out = new ArrayList<>();
			for (int i = 0; i < itemNodes.getLength(); i++) {
				Node node = itemNodes.item(i);
				if (!(node instanceof Element el)) {
					continue;
				}
				ParentNotificationDto dto = new ParentNotificationDto();
				dto.setId(parseLong(firstChildText(el, "id")));
				dto.setEleveId(parseLong(firstChildText(el, "eleveId")));
				dto.setEleveNomComplet(firstChildText(el, "eleveNomComplet"));
				dto.setClasseNom(firstChildText(el, "classeNom"));
				dto.setTypeEvenement(firstChildText(el, "typeEvenement"));
				dto.setTitre(firstChildText(el, "titre"));
				dto.setMessage(firstChildText(el, "message"));
				dto.setCreatedAt(parseDateTime(firstChildText(el, "createdAt")));
				out.add(dto);
			}
			return out;
		} catch (Exception e) {
			return Collections.emptyList();
		}
	}

	@Override
	public AiRecommendationDto generateAiRecommendations(Long eleveId) {
		if (eleveId == null) {
			return new AiRecommendationDto(false, "Élève manquant.", null, null, null, null, null, null, null, null, null,
					null);
		}
		try {
			String xml = "<ns2:GenerateAiRecommendationsBody xmlns:ns2=\"" + ELEVES_NS + "\">"
					+ "<ns2:eleveId>" + eleveId + "</ns2:eleveId>"
					+ "</ns2:GenerateAiRecommendationsBody>";
			DOMResult result = new DOMResult();
			webServiceTemplate.sendSourceAndReceiveToResult(new StringSource(xml), result);
			Element root = extractRootElement(result.getNode());
			if (root == null) {
				return new AiRecommendationDto(false, "Réponse IA invalide.", null, null, null, null, null, null, null,
						null, null, null);
			}
			boolean ok = "true".equalsIgnoreCase(firstChildText(root, "ok"));
			return new AiRecommendationDto(
					ok,
					firstChildText(root, "message"),
					firstChildText(root, "patientSummary"),
					firstChildText(root, "statisticalSummary"),
					firstChildText(root, "businessRules"),
					firstChildText(root, "llmPrompt"),
					firstChildText(root, "recommendations"),
					firstChildText(root, "vaccinationPlan"),
					firstChildText(root, "preventionAdvice"),
					null,
					null,
					null);
		} catch (Exception e) {
			return new AiRecommendationDto(false, "Service IA indisponible.", null, null, null, null, null, null, null,
					null, null, null);
		}
	}

	@Override
	public ParentRiskNotifyResult notifyParentEleveRiskElevated(Long eleveId, int riskScore, String detail) {
		if (eleveId == null) {
			return new ParentRiskNotifyResult(false, "Élève manquant.");
		}
		try {
			String xml = "<ns2:PublishParentRiskNotificationBody xmlns:ns2=\"" + ELEVES_NS + "\">"
					+ "<ns2:eleveId>" + eleveId + "</ns2:eleveId>"
					+ "<ns2:riskScore>" + riskScore + "</ns2:riskScore>"
					+ "<ns2:detail>" + escapeXml(detail != null ? detail : "") + "</ns2:detail>"
					+ "</ns2:PublishParentRiskNotificationBody>";
			DOMResult result = new DOMResult();
			webServiceTemplate.sendSourceAndReceiveToResult(new StringSource(xml), result);
			Element root = extractRootElement(result.getNode());
			if (root == null) {
				return new ParentRiskNotifyResult(false, "Réponse invalide.");
			}
			boolean ok = "true".equalsIgnoreCase(firstChildText(root, "ok"));
			return new ParentRiskNotifyResult(ok, firstChildText(root, "message"));
		} catch (Exception e) {
			return new ParentRiskNotifyResult(false, "Service de notification indisponible.");
		}
	}

	private Element extractRootElement(Node node) {
		if (node == null) {
			return null;
		}
		if (node instanceof org.w3c.dom.Document doc) {
			return doc.getDocumentElement();
		}
		if (node instanceof Element e) {
			return e;
		}
		return null;
	}

	private String escapeXml(String value) {
		if (value == null) {
			return "";
		}
		return value.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;")
				.replace("\"", "&quot;").replace("'", "&apos;");
	}

	private Long parseLong(String s) {
		if (!StringUtils.hasText(s)) {
			return null;
		}
		try {
			return Long.parseLong(s.trim());
		} catch (Exception e) {
			return null;
		}
	}

	private LocalDateTime parseDateTime(String s) {
		if (!StringUtils.hasText(s)) {
			return null;
		}
		try {
			return LocalDateTime.parse(s.trim());
		} catch (Exception e) {
			return null;
		}
	}

	private String firstChildText(Element parent, String localName) {
		if (parent == null || !StringUtils.hasText(localName)) {
			return null;
		}
		var nodes = parent.getElementsByTagNameNS("*", localName);
		if (nodes.getLength() == 0) {
			return null;
		}
		String value = nodes.item(0).getTextContent();
		return StringUtils.hasText(value) ? value.trim() : null;
	}

	private TypeVaccinDto mapTypeVaccin(com.tn.educanet.pfe.api.vaccins.types.schema.TypeVaccinDto o) {
		TypeVaccinDto dto = new TypeVaccinDto();
		dto.setId(o.getId());
		dto.setNom(o.getNom());
		dto.setQuantiteTotale(o.getQuantiteTotale() != null ? o.getQuantiteTotale() : 0);
		return dto;
	}

	private EleveRequest toSoapEleveRequest(EleveDto request) {
		EleveRequest body = eleveFactory.createEleveRequest();
		body.setMatricule(request.getMatricule());
		body.setNom(request.getNom());
		body.setPrenom(request.getPrenom());
		body.setDateNaissance(toXmlDate(request.getDateNaissance()));
		body.setNumeroParent(request.getNumeroParent());
		setOptionalString(body, "setEmailParent", request.getEmailParent());
		setOptionalString(body, "setSexe", request.getSexe());
		setOptionalString(body, "setPasswordParent", request.getPasswordParent());
		body.setClasseId(request.getClasseId() != null ? request.getClasseId() : 0L);
		return body;
	}

	private com.tn.educanet.pfe.api.consultations.schema.ConsultationRequest toSoapConsultationRequest(
			ConsultationRequestDto request) {
		com.tn.educanet.pfe.api.consultations.schema.ConsultationRequest body = consultationFactory
				.createConsultationRequest();
		body.setEleveId(request.getEleveId() != null ? request.getEleveId() : 0L);
		body.setDateConsultation(toXmlDate(request.getDateConsultation()));
		body.setTemperature(request.getTemperature() != null ? request.getTemperature() : 0D);
		body.setVomissement(request.getVomissement() != null ? request.getVomissement() : Boolean.FALSE);
		body.setDiarrhee(request.getDiarrhee() != null ? request.getDiarrhee() : Boolean.FALSE);
		body.setRapport(request.getRapport());
		body.setProchaineConsultation(toXmlDate(request.getProchaineConsultation()));
		body.setTraitement(request.getTraitement() != null ? request.getTraitement() : "");
		return body;
	}

	private com.tn.educanet.pfe.api.eleves.maladies.schema.MaladieEleveRequest toSoapMaladieRequest(
			MaladieEleveRequestDto request) {
		com.tn.educanet.pfe.api.eleves.maladies.schema.MaladieEleveRequest body = eleveMaladiesFactory
				.createMaladieEleveRequest();
		String type = request.getType() != null ? request.getType().trim() : "";
		if ("MALADIE_CHRONIQUE".equalsIgnoreCase(type)) {
			body.setType(com.tn.educanet.pfe.api.eleves.maladies.schema.TypeMaladieEleve.MALADIE_CHRONIQUE);
		} else {
			body.setType(com.tn.educanet.pfe.api.eleves.maladies.schema.TypeMaladieEleve.ALLERGIE);
		}
		body.setLibelle(request.getLibelle() != null ? request.getLibelle() : "");
		body.setDetails(request.getDetails());
		return body;
	}

	private XMLGregorianCalendar toXmlDate(LocalDate date) {
		if (date == null) {
			return null;
		}
		try {
			return DatatypeFactory.newInstance().newXMLGregorianCalendar(date.toString());
		} catch (Exception e) {
			throw new IllegalArgumentException("Date invalide: " + date, e);
		}
	}

	private LocalDate fromXmlDate(XMLGregorianCalendar date) {
		if (date == null) {
			return null;
		}
		try {
			return LocalDate.of(date.getYear(), date.getMonth(), date.getDay());
		} catch (Exception e) {
			return null;
		}
	}

	private NiveauDto mapNiveau(com.tn.educanet.pfe.api.niveaux.schema.NiveauDto o) {
		NiveauDto dto = new NiveauDto();
		dto.setId(o.getId());
		dto.setNom(o.getNom());
		dto.setAnneeScolaire(o.getAnneeScolaire());
		return dto;
	}

	private ClasseDto mapClasse(com.tn.educanet.pfe.api.classes.schema.ClasseDto o) {
		ClasseDto dto = new ClasseDto();
		dto.setId(o.getId());
		dto.setNom(o.getNom());
		dto.setNiveauId(o.getNiveauId());
		dto.setNiveauNom(o.getNiveauNom());
		return dto;
	}

	private EleveDto mapEleve(com.tn.educanet.pfe.api.eleves.schema.EleveDto o) {
		EleveDto dto = new EleveDto();
		dto.setId(o.getId());
		dto.setMatricule(o.getMatricule());
		dto.setNom(o.getNom());
		dto.setPrenom(o.getPrenom());
		dto.setDateNaissance(fromXmlDate(o.getDateNaissance()));
		dto.setClasseId(o.getClasseId());
		dto.setClasseNom(o.getClasseNom());
		dto.setNiveauId(o.getNiveauId());
		dto.setNiveauNom(o.getNiveauNom());
		String numeroParent = o.getNumeroParent();
		if (!StringUtils.hasText(numeroParent)) {
			numeroParent = firstAnyString(o.getAny(), "numeroParent", "numParent", "telephoneParent", "parentPhone");
		}
		dto.setNumeroParent(numeroParent);
		String emailParent = getOptionalString(o, "getEmailParent");
		if (!StringUtils.hasText(emailParent)) {
			emailParent = firstAnyString(o.getAny(), "emailParent", "email_parent", "parentEmail");
		}
		dto.setEmailParent(emailParent);
		String sexe = getOptionalString(o, "getSexe");
		if (!StringUtils.hasText(sexe)) {
			sexe = firstAnyString(o.getAny(), "sexe", "sex", "gender");
		}
		dto.setSexe(sexe);
		return dto;
	}

	private void setOptionalString(Object target, String setterName, String value) {
		if (target == null) {
			return;
		}
		try {
			var setter = target.getClass().getMethod(setterName, String.class);
			setter.invoke(target, value);
		} catch (Exception ignored) {
			// JAXB classes not regenerated yet.
		}
	}

	private String getOptionalString(Object source, String getterName) {
		if (source == null) {
			return null;
		}
		try {
			var getter = source.getClass().getMethod(getterName);
			Object result = getter.invoke(source);
			return result instanceof String s ? s : null;
		} catch (Exception ignored) {
			return null;
		}
	}

	private String firstAnyString(List<Object> any, String... names) {
		if (any == null || any.isEmpty() || names == null || names.length == 0) {
			return null;
		}
		for (Object item : any) {
			if (item instanceof Element element) {
				String local = element.getLocalName();
				String node = element.getNodeName();
				for (String name : names) {
					if (name.equals(local) || name.equals(node)) {
						String value = element.getTextContent();
						if (StringUtils.hasText(value)) {
							return value;
						}
					}
				}
			}
		}
		return null;
	}

	private VaccinationDto mapVaccination(com.tn.educanet.pfe.api.vaccinations.schema.VaccinationDto o) {
		VaccinationDto dto = new VaccinationDto();
		dto.setId(o.getId());
		dto.setDose(o.getDose());
		LocalDate dVac = fromXmlDate(o.getDateVaccination());
		LocalDate dPrev = fromXmlDate(o.getDatePrevue());
		dto.setDateVaccination(dVac);
		dto.setDatePrevue(dPrev);
		dto.setNumeroLot(o.getNumeroLot());
		dto.setEleveId(o.getEleveId());
		dto.setEleveNomComplet(o.getEleveNomComplet());
		dto.setClasseNom(o.getClasseNom());
		dto.setNiveauNom(o.getNiveauNom());
		dto.setTypeVaccinId(o.getTypeVaccinId());
		dto.setTypeVaccinNom(o.getTypeVaccinNom());
		String st = getOptionalString(o, "getStatus");
		if (!StringUtils.hasText(st)) {
			st = firstAnyString(o.getAny(), "status", "statut");
		}
		if (StringUtils.hasText(st)) {
			dto.setStatus(st.trim().toUpperCase());
		} else {
			dto.setStatus(deriveVaccinationDisplayStatus(dVac));
		}
		return dto;
	}

	private String normalizeVaccinationStatusForSoap(String raw) {
		if (!StringUtils.hasText(raw)) {
			return null;
		}
		String u = raw.trim().toUpperCase();
		if ("VACCINE".equals(u) || "EN_ATTENTE".equals(u) || "MANQUANT".equals(u)) {
			return u;
		}
		return "VACCINE";
	}

	private static String deriveVaccinationDisplayStatus(LocalDate dateVaccination) {
		if (dateVaccination == null) {
			return "EN_ATTENTE";
		}
		LocalDate today = LocalDate.now();
		if (dateVaccination.isAfter(today)) {
			return "EN_ATTENTE";
		}
		return "VACCINE";
	}

	private ConsultationDto mapConsultation(com.tn.educanet.pfe.api.consultations.schema.ConsultationDto o) {
		ConsultationDto dto = new ConsultationDto();
		dto.setId(o.getId());
		dto.setEleveId(o.getEleveId());
		dto.setEleveNomComplet(o.getEleveNomComplet());
		dto.setClasseNom(o.getClasseNom());
		dto.setNiveauNom(o.getNiveauNom());
		dto.setDateConsultation(fromXmlDate(o.getDateConsultation()));
		dto.setTemperature(o.getTemperature());
		dto.setVomissement(o.isVomissement());
		dto.setDiarrhee(o.isDiarrhee());
		dto.setRapport(o.getRapport());
		dto.setProchaineConsultation(fromXmlDate(o.getProchaineConsultation()));
		dto.setTraitement(o.getTraitement());
		return dto;
	}

	private MaladieEleveDto mapMaladieEleve(com.tn.educanet.pfe.api.eleves.maladies.schema.MaladieEleveDto o) {
		MaladieEleveDto dto = new MaladieEleveDto();
		dto.setId(o.getId());
		dto.setEleveId(o.getEleveId());
		dto.setType(o.getType() != null ? o.getType().name() : null);
		dto.setLibelle(o.getLibelle());
		dto.setDetails(o.getDetails());
		return dto;
	}

	private MaladieEleveListDto mapMaladieListRow(com.tn.educanet.pfe.api.maladies.schema.MaladieEleveListDto o) {
		MaladieEleveListDto dto = new MaladieEleveListDto();
		dto.setId(o.getId());
		dto.setEleveId(o.getEleveId());
		dto.setType(o.getType() != null ? o.getType().name() : null);
		dto.setLibelle(o.getLibelle());
		dto.setDetails(o.getDetails());
		dto.setEleveNomComplet(o.getEleveNomComplet());
		dto.setClasseNom(o.getClasseNom());
		dto.setNiveauNom(o.getNiveauNom());
		return dto;
	}

}
