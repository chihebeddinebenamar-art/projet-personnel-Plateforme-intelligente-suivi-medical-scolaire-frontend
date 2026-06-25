package tn.educanet.evenement.model;

import java.util.ArrayList;
import java.util.List;

public class FicheMedicaleDto {
	private EleveDto eleve;
	private List<VaccinationDto> vaccinations;
	private List<ConsultationDto> consultations;
	private List<AccidentDto> accidents;
	private List<MaladieEleveDto> maladies;
	private boolean carnetNumeriquePresent;
	private Long carnetNumeriqueVersion;
	/** Texte associé au carnet numérique (photo). */
	private String carnetNumeriqueDescription;
	/** Identifiants des photos du carnet (ordre d’affichage). */
	private List<Long> carnetNumeriquePhotoIds = new ArrayList<>();

	public EleveDto getEleve() {
		return eleve;
	}

	public void setEleve(EleveDto eleve) {
		this.eleve = eleve;
	}

	public List<VaccinationDto> getVaccinations() {
		return vaccinations;
	}

	public void setVaccinations(List<VaccinationDto> vaccinations) {
		this.vaccinations = vaccinations;
	}

	public List<ConsultationDto> getConsultations() {
		return consultations;
	}

	public void setConsultations(List<ConsultationDto> consultations) {
		this.consultations = consultations;
	}

	public List<AccidentDto> getAccidents() {
		return accidents;
	}

	public void setAccidents(List<AccidentDto> accidents) {
		this.accidents = accidents;
	}

	public List<MaladieEleveDto> getMaladies() {
		return maladies;
	}

	public void setMaladies(List<MaladieEleveDto> maladies) {
		this.maladies = maladies;
	}

	public boolean isCarnetNumeriquePresent() {
		return carnetNumeriquePresent;
	}

	public void setCarnetNumeriquePresent(boolean carnetNumeriquePresent) {
		this.carnetNumeriquePresent = carnetNumeriquePresent;
	}

	public Long getCarnetNumeriqueVersion() {
		return carnetNumeriqueVersion;
	}

	public void setCarnetNumeriqueVersion(Long carnetNumeriqueVersion) {
		this.carnetNumeriqueVersion = carnetNumeriqueVersion;
	}

	public String getCarnetNumeriqueDescription() {
		return carnetNumeriqueDescription;
	}

	public void setCarnetNumeriqueDescription(String carnetNumeriqueDescription) {
		this.carnetNumeriqueDescription = carnetNumeriqueDescription;
	}

	public List<Long> getCarnetNumeriquePhotoIds() {
		return carnetNumeriquePhotoIds;
	}

	public void setCarnetNumeriquePhotoIds(List<Long> carnetNumeriquePhotoIds) {
		this.carnetNumeriquePhotoIds = carnetNumeriquePhotoIds != null ? carnetNumeriquePhotoIds : new ArrayList<>();
	}
}
