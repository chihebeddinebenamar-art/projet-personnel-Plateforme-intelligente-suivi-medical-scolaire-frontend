package tn.educanet.evenement.service;

import org.springframework.ui.Model;

/**
 * Prépare les attributs de modèle pour les pages MVC Éducanet (évite la logique dans le contrôleur).
 */
public interface PlateformeViewService {

	void addCommon(Model model, boolean readOnly);

	void prepareGestionNiveaux(Model model);

	void prepareGestionClasses(Model model);

	void prepareGestionEleves(Model model);

	void prepareStockVaccins(Model model);

	void prepareRappelsVaccination(Model model);

	void prepareVaccinations(Model model);

	void prepareConsultations(Model model);

	void prepareAccidents(Model model);

	void prepareCarnetMedical(Model model);

	/** Carnet médical d'un élève depuis l'espace admin (layout admin, sans liste globale). */
	void prepareCarnetEleveAdmin(Model model);

	void prepareMaladies(Model model);

	void prepareTableauBordAdmin(Model model);

	void prepareTableauBordInfirmier(Model model);
}
