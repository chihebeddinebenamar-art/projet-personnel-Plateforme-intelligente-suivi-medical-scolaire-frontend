package tn.educanet.evenement.model;

import java.time.LocalDate;

public class EleveDto {
	private Long id;
	private String matricule;
	private String nom;
	private String prenom;
	private LocalDate dateNaissance;
	private Long classeId;
	private String classeNom;
	private Long niveauId;
	private String niveauNom;
	/** Téléphone ou numéro du parent / tuteur. */
	private String numeroParent;
	private String emailParent;
	private String sexe;
	/** Mot de passe parent (saisi à la création / mise à jour uniquement, jamais renvoyé par l’API). */
	private String passwordParent;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getMatricule() {
		return matricule;
	}

	public void setMatricule(String matricule) {
		this.matricule = matricule;
	}

	public String getNom() {
		return nom;
	}

	public void setNom(String nom) {
		this.nom = nom;
	}

	public String getPrenom() {
		return prenom;
	}

	public void setPrenom(String prenom) {
		this.prenom = prenom;
	}

	public LocalDate getDateNaissance() {
		return dateNaissance;
	}

	public void setDateNaissance(LocalDate dateNaissance) {
		this.dateNaissance = dateNaissance;
	}

	public Long getClasseId() {
		return classeId;
	}

	public void setClasseId(Long classeId) {
		this.classeId = classeId;
	}

	public String getClasseNom() {
		return classeNom;
	}

	public void setClasseNom(String classeNom) {
		this.classeNom = classeNom;
	}

	public Long getNiveauId() {
		return niveauId;
	}

	public void setNiveauId(Long niveauId) {
		this.niveauId = niveauId;
	}

	public String getNiveauNom() {
		return niveauNom;
	}

	public void setNiveauNom(String niveauNom) {
		this.niveauNom = niveauNom;
	}

	public String getNumeroParent() {
		return numeroParent;
	}

	public void setNumeroParent(String numeroParent) {
		this.numeroParent = numeroParent;
	}

	public String getEmailParent() {
		return emailParent;
	}

	public void setEmailParent(String emailParent) {
		this.emailParent = emailParent;
	}

	public String getSexe() {
		return sexe;
	}

	public void setSexe(String sexe) {
		this.sexe = sexe;
	}

	public String getPasswordParent() {
		return passwordParent;
	}

	public void setPasswordParent(String passwordParent) {
		this.passwordParent = passwordParent;
	}
}
