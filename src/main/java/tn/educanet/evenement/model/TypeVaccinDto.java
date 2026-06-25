package tn.educanet.evenement.model;

public class TypeVaccinDto {
	private Long id;
	private String nom;
	private int quantiteTotale;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getNom() {
		return nom;
	}

	public void setNom(String nom) {
		this.nom = nom;
	}

	public int getQuantiteTotale() {
		return quantiteTotale;
	}

	public void setQuantiteTotale(int quantiteTotale) {
		this.quantiteTotale = quantiteTotale;
	}
}
