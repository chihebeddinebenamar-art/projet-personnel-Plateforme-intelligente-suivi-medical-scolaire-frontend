package tn.educanet.evenement.model;

public class TypeVaccinRequestDto {
	private String nom;
	private int quantiteInitiale;

	public String getNom() {
		return nom;
	}

	public void setNom(String nom) {
		this.nom = nom;
	}

	public int getQuantiteInitiale() {
		return quantiteInitiale;
	}

	public void setQuantiteInitiale(int quantiteInitiale) {
		this.quantiteInitiale = quantiteInitiale;
	}
}
