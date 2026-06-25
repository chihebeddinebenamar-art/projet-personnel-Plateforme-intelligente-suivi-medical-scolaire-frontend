package tn.educanet.evenement.model;

import java.time.LocalDate;
import java.util.List;

public class RappelVaccinationRequestDto {
	private LocalDate datePrevue;
	private Long typeVaccinId;
	private List<Long> classeIds;
	private String remarque;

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

	public List<Long> getClasseIds() {
		return classeIds;
	}

	public void setClasseIds(List<Long> classeIds) {
		this.classeIds = classeIds;
	}

	public String getRemarque() {
		return remarque;
	}

	public void setRemarque(String remarque) {
		this.remarque = remarque;
	}
}
