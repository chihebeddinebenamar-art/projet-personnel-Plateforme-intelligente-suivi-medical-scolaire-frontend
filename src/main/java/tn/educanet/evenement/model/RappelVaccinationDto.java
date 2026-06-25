package tn.educanet.evenement.model;

import java.time.LocalDate;
import java.util.List;

public class RappelVaccinationDto {
	private Long id;
	private LocalDate datePrevue;
	private Long typeVaccinId;
	private String typeVaccinNom;
	private List<RappelVaccinationClasseDto> classes;
	private String remarque;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public LocalDate getDatePrevue() {
		return datePrevue;
	}

	public void setDatePrevue(LocalDate datePrevue) {
		this.datePrevue = datePrevue;
	}

	public Long getTypeVaccinId() {
		return typeVaccinId;
	}

	public void setTypeVaccinId(Long typeVaccinId) {
		this.typeVaccinId = typeVaccinId;
	}

	public String getTypeVaccinNom() {
		return typeVaccinNom;
	}

	public void setTypeVaccinNom(String typeVaccinNom) {
		this.typeVaccinNom = typeVaccinNom;
	}

	public List<RappelVaccinationClasseDto> getClasses() {
		return classes;
	}

	public void setClasses(List<RappelVaccinationClasseDto> classes) {
		this.classes = classes;
	}

	public String getRemarque() {
		return remarque;
	}

	public void setRemarque(String remarque) {
		this.remarque = remarque;
	}
}
