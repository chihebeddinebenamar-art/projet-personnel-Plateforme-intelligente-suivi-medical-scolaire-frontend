package tn.educanet.evenement.serviceimpl;

import java.time.LocalDate;
import java.util.Collections;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.context.annotation.Primary;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.ws.client.core.WebServiceTemplate;

import com.tn.educanet.pfe.api.accidents.schema.AccidentDtoList;
import com.tn.educanet.pfe.api.accidents.schema.AccidentRequest;
import com.tn.educanet.pfe.api.accidents.schema.DeleteAccidentRequestType;
import com.tn.educanet.pfe.api.accidents.schema.GetAccidentsListQueryType;
import com.tn.educanet.pfe.api.accidents.schema.UpdateAccidentRequestType;

import jakarta.xml.bind.JAXBElement;
import javax.xml.datatype.DatatypeFactory;
import javax.xml.datatype.XMLGregorianCalendar;

import tn.educanet.evenement.model.AccidentDto;
import tn.educanet.evenement.model.AccidentRequestDto;
import tn.educanet.evenement.service.AccidentApiService;

/** Accidents scolaires : appels REST vers le backend PFE. */
@Service
@Primary
public class AccidentApiServiceImpl implements AccidentApiService {

	private final WebServiceTemplate webServiceTemplate;
	private final com.tn.educanet.pfe.api.accidents.schema.ObjectFactory accidentFactory = new com.tn.educanet.pfe.api.accidents.schema.ObjectFactory();

	public AccidentApiServiceImpl(WebServiceTemplate webServiceTemplate) {
		this.webServiceTemplate = webServiceTemplate;
	}

	@Override
	public List<AccidentDto> listAccidents(Long eleveId) {
		return listAccidents(eleveId, null, null, null);
	}

	@Override
	public List<AccidentDto> listAccidents(Long eleveId, Long niveauId, Long classeId, String q) {
		GetAccidentsListQueryType query = accidentFactory.createGetAccidentsListQueryType();
		query.setEleveId(eleveId);
		query.setNiveauId(niveauId);
		query.setClasseId(classeId);
		query.setQ(q);
		@SuppressWarnings("unchecked")
		JAXBElement<AccidentDtoList> response = (JAXBElement<AccidentDtoList>) webServiceTemplate
				.marshalSendAndReceive(accidentFactory.createGetAccidentsListQuery(query));
		if (response == null || response.getValue() == null || response.getValue().getItem() == null) {
			return Collections.emptyList();
		}
		return response.getValue().getItem().stream().map(this::mapAccident).collect(Collectors.toList());
	}

	@Override
	public AccidentDto createAccident(AccidentRequestDto request) {
		AccidentRequest body = toSoapAccidentRequest(request);
		@SuppressWarnings("unchecked")
		JAXBElement<com.tn.educanet.pfe.api.accidents.schema.AccidentDto> response = (JAXBElement<com.tn.educanet.pfe.api.accidents.schema.AccidentDto>) webServiceTemplate
				.marshalSendAndReceive(accidentFactory.createPostAccidentBody(body));
		return response == null || response.getValue() == null ? null : mapAccident(response.getValue());
	}

	@Override
	public AccidentDto updateAccident(Long id, AccidentRequestDto request) {
		UpdateAccidentRequestType wrap = accidentFactory.createUpdateAccidentRequestType();
		wrap.setId(id);
		wrap.setBody(toSoapAccidentRequest(request));
		@SuppressWarnings("unchecked")
		JAXBElement<com.tn.educanet.pfe.api.accidents.schema.AccidentDto> response = (JAXBElement<com.tn.educanet.pfe.api.accidents.schema.AccidentDto>) webServiceTemplate
				.marshalSendAndReceive(accidentFactory.createPutAccidentBody(wrap));
		return response == null || response.getValue() == null ? null : mapAccident(response.getValue());
	}

	@Override
	public void deleteAccident(Long id) {
		DeleteAccidentRequestType del = accidentFactory.createDeleteAccidentRequestType();
		del.setId(id);
		webServiceTemplate.marshalSendAndReceive(accidentFactory.createDeleteAccidentRequest(del));
	}

	private AccidentRequest toSoapAccidentRequest(AccidentRequestDto request) {
		AccidentRequest body = accidentFactory.createAccidentRequest();
		body.setEleveId(request.getEleveId() != null ? request.getEleveId() : 0L);
		body.setDateAccident(toXmlDate(request.getDateAccident()));
		body.setDescription(request.getDescription());
		body.setDiagnostic(request.getDiagnostic());
		body.setTraitement(request.getTraitement());
		body.setEtat(request.getEtat());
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

	private AccidentDto mapAccident(com.tn.educanet.pfe.api.accidents.schema.AccidentDto o) {
		AccidentDto dto = new AccidentDto();
		dto.setId(o.getId());
		dto.setEleveId(o.getEleveId());
		dto.setEleveNomComplet(o.getEleveNomComplet());
		dto.setClasseNom(o.getClasseNom());
		dto.setNiveauNom(o.getNiveauNom());
		dto.setDateAccident(fromXmlDate(o.getDateAccident()));
		dto.setDescription(o.getDescription());
		dto.setDiagnostic(o.getDiagnostic());
		dto.setTraitement(o.getTraitement());
		dto.setEtat(o.getEtat());
		return dto;
	}
}
