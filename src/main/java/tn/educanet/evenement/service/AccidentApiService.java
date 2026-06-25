package tn.educanet.evenement.service;

import java.util.List;

import tn.educanet.evenement.model.AccidentDto;
import tn.educanet.evenement.model.AccidentRequestDto;

public interface AccidentApiService {

	List<AccidentDto> listAccidents(Long eleveId);

	List<AccidentDto> listAccidents(Long eleveId, Long niveauId, Long classeId, String q);

	AccidentDto createAccident(AccidentRequestDto request);

	AccidentDto updateAccident(Long id, AccidentRequestDto request);

	void deleteAccident(Long id);
}
