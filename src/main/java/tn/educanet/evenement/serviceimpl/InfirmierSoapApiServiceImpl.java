package tn.educanet.evenement.serviceimpl;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;
import org.springframework.ws.client.core.WebServiceTemplate;

import com.tn.educanet.pfe.api.eleves.carnetnumerique.schema.CarnetImageResponseType;
import com.tn.educanet.pfe.api.eleves.carnetnumerique.schema.CarnetStatusResponseType;
import com.tn.educanet.pfe.api.eleves.carnetnumerique.schema.CreateCarnetUploadRequestType;
import com.tn.educanet.pfe.api.eleves.carnetnumerique.schema.DeleteCarnetNumeriqueRequestType;
import com.tn.educanet.pfe.api.eleves.carnetnumerique.schema.GetCarnetImageQueryType;
import com.tn.educanet.pfe.api.eleves.carnetnumerique.schema.GetCarnetStatusQueryType;
import com.tn.educanet.pfe.api.eleves.photoprofil.schema.CreatePhotoProfilUploadRequestType;
import com.tn.educanet.pfe.api.eleves.photoprofil.schema.GetPhotoProfilImageQueryType;
import com.tn.educanet.pfe.api.eleves.photoprofil.schema.GetPhotoProfilStatusQueryType;
import com.tn.educanet.pfe.api.eleves.photoprofil.schema.PhotoProfilImageResponseType;
import com.tn.educanet.pfe.api.eleves.photoprofil.schema.PhotoProfilStatusResponseType;
import com.tn.educanet.pfe.api.rappels.vaccination.schema.DeleteRappelRequestType;
import com.tn.educanet.pfe.api.rappels.vaccination.schema.GetRappelsListQueryType;
import com.tn.educanet.pfe.api.rappels.vaccination.schema.RappelVaccinationClasseIds;
import com.tn.educanet.pfe.api.rappels.vaccination.schema.RappelVaccinationDtoList;
import com.tn.educanet.pfe.api.rappels.vaccination.schema.RappelVaccinationRequest;
import com.tn.educanet.pfe.api.rappels.vaccination.schema.UpdateRappelRequestType;

import jakarta.xml.bind.JAXBElement;
import javax.xml.datatype.DatatypeFactory;
import javax.xml.datatype.XMLGregorianCalendar;

import tn.educanet.evenement.model.CarnetNumeriqueImageDto;
import tn.educanet.evenement.model.RappelVaccinationClasseDto;
import tn.educanet.evenement.model.RappelVaccinationDto;
import tn.educanet.evenement.model.RappelVaccinationRequestDto;
import tn.educanet.evenement.service.InfirmierSoapApiService;

@Service
@Primary
public class InfirmierSoapApiServiceImpl implements InfirmierSoapApiService {

	private final WebServiceTemplate webServiceTemplate;
	private final com.tn.educanet.pfe.api.rappels.vaccination.schema.ObjectFactory rappelFactory = new com.tn.educanet.pfe.api.rappels.vaccination.schema.ObjectFactory();
	private final com.tn.educanet.pfe.api.eleves.carnetnumerique.schema.ObjectFactory carnetFactory = new com.tn.educanet.pfe.api.eleves.carnetnumerique.schema.ObjectFactory();
	private final com.tn.educanet.pfe.api.eleves.photoprofil.schema.ObjectFactory photoFactory = new com.tn.educanet.pfe.api.eleves.photoprofil.schema.ObjectFactory();

	public InfirmierSoapApiServiceImpl(WebServiceTemplate webServiceTemplate) {
		this.webServiceTemplate = webServiceTemplate;
	}

	@Override
	public List<RappelVaccinationDto> listRappelsVaccination() {
		GetRappelsListQueryType q = rappelFactory.createGetRappelsListQueryType();
		@SuppressWarnings("unchecked")
		JAXBElement<RappelVaccinationDtoList> response = (JAXBElement<RappelVaccinationDtoList>) webServiceTemplate
				.marshalSendAndReceive(rappelFactory.createGetRappelsListQuery(q));
		if (response == null || response.getValue() == null || response.getValue().getItem() == null) {
			return Collections.emptyList();
		}
		return response.getValue().getItem().stream().map(this::mapRappel).collect(Collectors.toList());
	}

	@Override
	public RappelVaccinationDto createRappelVaccination(RappelVaccinationRequestDto request) {
		RappelVaccinationRequest body = toSoapRappelRequest(request);
		@SuppressWarnings("unchecked")
		JAXBElement<com.tn.educanet.pfe.api.rappels.vaccination.schema.RappelVaccinationDto> response = (JAXBElement<com.tn.educanet.pfe.api.rappels.vaccination.schema.RappelVaccinationDto>) webServiceTemplate
				.marshalSendAndReceive(rappelFactory.createPostRappelBody(body));
		return response == null || response.getValue() == null ? null : mapRappel(response.getValue());
	}

	@Override
	public RappelVaccinationDto updateRappelVaccination(Long id, RappelVaccinationRequestDto request) {
		UpdateRappelRequestType wrap = rappelFactory.createUpdateRappelRequestType();
		wrap.setId(id);
		wrap.setBody(toSoapRappelRequest(request));
		@SuppressWarnings("unchecked")
		JAXBElement<com.tn.educanet.pfe.api.rappels.vaccination.schema.RappelVaccinationDto> response = (JAXBElement<com.tn.educanet.pfe.api.rappels.vaccination.schema.RappelVaccinationDto>) webServiceTemplate
				.marshalSendAndReceive(rappelFactory.createPutRappelBody(wrap));
		return response == null || response.getValue() == null ? null : mapRappel(response.getValue());
	}

	@Override
	public void deleteRappelVaccination(Long id) {
		DeleteRappelRequestType del = rappelFactory.createDeleteRappelRequestType();
		del.setId(id);
		webServiceTemplate.marshalSendAndReceive(rappelFactory.createDeleteRappelRequest(del));
	}

	private RappelVaccinationRequest toSoapRappelRequest(RappelVaccinationRequestDto request) {
		RappelVaccinationRequest body = rappelFactory.createRappelVaccinationRequest();
		body.setDatePrevue(toXmlDate(request.getDatePrevue()));
		body.setTypeVaccinId(request.getTypeVaccinId() != null ? request.getTypeVaccinId() : 0L);
		RappelVaccinationClasseIds ids = rappelFactory.createRappelVaccinationClasseIds();
		if (request.getClasseIds() != null) {
			ids.getClasseId().addAll(request.getClasseIds());
		}
		body.setClasseIds(ids);
		body.setRemarque(request.getRemarque());
		return body;
	}

	private RappelVaccinationDto mapRappel(com.tn.educanet.pfe.api.rappels.vaccination.schema.RappelVaccinationDto o) {
		RappelVaccinationDto dto = new RappelVaccinationDto();
		dto.setId(o.getId());
		dto.setDatePrevue(fromXmlDate(o.getDatePrevue()));
		dto.setTypeVaccinId(o.getTypeVaccinId());
		dto.setTypeVaccinNom(o.getTypeVaccinNom());
		dto.setRemarque(o.getRemarque());
		List<RappelVaccinationClasseDto> classes = new ArrayList<>();
		if (o.getClasses() != null && o.getClasses().getItem() != null) {
			for (com.tn.educanet.pfe.api.rappels.vaccination.schema.RappelVaccinationClasseDto cls : o.getClasses()
					.getItem()) {
				RappelVaccinationClasseDto item = new RappelVaccinationClasseDto();
				item.setId(cls.getId());
				item.setNom(cls.getNom());
				item.setNiveauId(cls.getNiveauId());
				item.setNiveauNom(cls.getNiveauNom());
				classes.add(item);
			}
		}
		dto.setClasses(classes);
		return dto;
	}

	@Override
	public boolean isCarnetNumeriquePresent(Long eleveId) {
		GetCarnetStatusQueryType q = carnetFactory.createGetCarnetStatusQueryType();
		q.setEleveId(eleveId);
		@SuppressWarnings("unchecked")
		JAXBElement<CarnetStatusResponseType> response = (JAXBElement<CarnetStatusResponseType>) webServiceTemplate
				.marshalSendAndReceive(carnetFactory.createGetCarnetStatusQuery(q));
		return response != null && response.getValue() != null && response.getValue().isPresent();
	}

	@Override
	public Long getCarnetNumeriqueVersion(Long eleveId) {
		GetCarnetStatusQueryType q = carnetFactory.createGetCarnetStatusQueryType();
		q.setEleveId(eleveId);
		@SuppressWarnings("unchecked")
		JAXBElement<CarnetStatusResponseType> response = (JAXBElement<CarnetStatusResponseType>) webServiceTemplate
				.marshalSendAndReceive(carnetFactory.createGetCarnetStatusQuery(q));
		return response != null && response.getValue() != null ? response.getValue().getVersion() : null;
	}

	@Override
	public CarnetNumeriqueImageDto getCarnetNumeriqueImage(Long eleveId) {
		return getCarnetNumeriqueImage(eleveId, null);
	}

	@Override
	public CarnetNumeriqueImageDto getCarnetNumeriqueImage(Long eleveId, Long photoId) {
		GetCarnetImageQueryType q = carnetFactory.createGetCarnetImageQueryType();
		q.setEleveId(eleveId);
		if (photoId != null) {
			q.setPhotoId(photoId);
		}
		@SuppressWarnings("unchecked")
		JAXBElement<CarnetImageResponseType> response = (JAXBElement<CarnetImageResponseType>) webServiceTemplate
				.marshalSendAndReceive(carnetFactory.createGetCarnetImageQuery(q));
		if (response == null || response.getValue() == null || response.getValue().getData() == null
				|| response.getValue().getData().length == 0) {
			return null;
		}
		CarnetNumeriqueImageDto dto = new CarnetNumeriqueImageDto();
		dto.setContentType(response.getValue().getContentType());
		dto.setData(response.getValue().getData());
		return dto;
	}

	@Override
	public List<Long> listCarnetNumeriquePhotoIds(Long eleveId) {
		GetCarnetStatusQueryType q = carnetFactory.createGetCarnetStatusQueryType();
		q.setEleveId(eleveId);
		@SuppressWarnings("unchecked")
		JAXBElement<CarnetStatusResponseType> response = (JAXBElement<CarnetStatusResponseType>) webServiceTemplate
				.marshalSendAndReceive(carnetFactory.createGetCarnetStatusQuery(q));
		if (response == null || response.getValue() == null) {
			return Collections.emptyList();
		}
		List<Long> ids = response.getValue().getPhotoId();
		if (ids == null || ids.isEmpty()) {
			return Collections.emptyList();
		}
		return new ArrayList<>(ids);
	}

	@Override
	public void uploadCarnetNumerique(Long eleveId, String imageDataUrlOrBase64, String description) {
		CreateCarnetUploadRequestType wrap = carnetFactory.createCreateCarnetUploadRequestType();
		wrap.setEleveId(eleveId);
		com.tn.educanet.pfe.api.eleves.carnetnumerique.schema.CarnetNumeriqueUploadRequest body = carnetFactory
				.createCarnetNumeriqueUploadRequest();
		body.setImage(imageDataUrlOrBase64);
		body.setDescription(description);
		wrap.setBody(body);
		webServiceTemplate.marshalSendAndReceive(carnetFactory.createPostCarnetNumeriqueBody(wrap));
	}

	@Override
	public String getCarnetNumeriqueDescription(Long eleveId) {
		GetCarnetStatusQueryType q = carnetFactory.createGetCarnetStatusQueryType();
		q.setEleveId(eleveId);
		@SuppressWarnings("unchecked")
		JAXBElement<CarnetStatusResponseType> response = (JAXBElement<CarnetStatusResponseType>) webServiceTemplate
				.marshalSendAndReceive(carnetFactory.createGetCarnetStatusQuery(q));
		return response != null && response.getValue() != null && response.getValue().getDescription() != null
				? response.getValue().getDescription()
				: "";
	}

	@Override
	public void deleteCarnetNumerique(Long eleveId) {
		DeleteCarnetNumeriqueRequestType req = carnetFactory.createDeleteCarnetNumeriqueRequestType();
		req.setEleveId(eleveId);
		webServiceTemplate.marshalSendAndReceive(carnetFactory.createDeleteCarnetNumeriqueRequest(req));
	}

	@Override
	public void deleteCarnetNumeriquePhoto(Long eleveId, Long photoId) {
		DeleteCarnetNumeriqueRequestType req = carnetFactory.createDeleteCarnetNumeriqueRequestType();
		req.setEleveId(eleveId);
		req.setPhotoId(photoId);
		webServiceTemplate.marshalSendAndReceive(carnetFactory.createDeleteCarnetNumeriqueRequest(req));
	}

	@Override
	public boolean isElevePhotoProfilPresent(Long eleveId) {
		GetPhotoProfilStatusQueryType q = photoFactory.createGetPhotoProfilStatusQueryType();
		q.setEleveId(eleveId);
		@SuppressWarnings("unchecked")
		JAXBElement<PhotoProfilStatusResponseType> response = (JAXBElement<PhotoProfilStatusResponseType>) webServiceTemplate
				.marshalSendAndReceive(photoFactory.createGetPhotoProfilStatusQuery(q));
		return response != null && response.getValue() != null && response.getValue().isPresent();
	}

	@Override
	public CarnetNumeriqueImageDto getElevePhotoProfilImage(Long eleveId) {
		GetPhotoProfilImageQueryType q = photoFactory.createGetPhotoProfilImageQueryType();
		q.setEleveId(eleveId);
		@SuppressWarnings("unchecked")
		JAXBElement<PhotoProfilImageResponseType> response = (JAXBElement<PhotoProfilImageResponseType>) webServiceTemplate
				.marshalSendAndReceive(photoFactory.createGetPhotoProfilImageQuery(q));
		if (response == null || response.getValue() == null || response.getValue().getData() == null
				|| response.getValue().getData().length == 0) {
			return null;
		}
		CarnetNumeriqueImageDto dto = new CarnetNumeriqueImageDto();
		dto.setContentType(response.getValue().getContentType());
		dto.setData(response.getValue().getData());
		return dto;
	}

	@Override
	public void uploadElevePhotoProfil(Long eleveId, String imageDataUrlOrBase64) {
		CreatePhotoProfilUploadRequestType wrap = photoFactory.createCreatePhotoProfilUploadRequestType();
		wrap.setEleveId(eleveId);
		com.tn.educanet.pfe.api.eleves.photoprofil.schema.PhotoProfilUploadRequest body = photoFactory
				.createPhotoProfilUploadRequest();
		body.setImage(imageDataUrlOrBase64);
		wrap.setBody(body);
		webServiceTemplate.marshalSendAndReceive(photoFactory.createPostPhotoProfilBody(wrap));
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
		} catch (Exception ex) {
			return null;
		}
	}
}
