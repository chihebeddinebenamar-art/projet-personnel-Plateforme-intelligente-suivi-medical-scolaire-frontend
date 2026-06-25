package tn.educanet.evenement.serviceimpl;

import org.springframework.stereotype.Service;
import org.springframework.ui.Model;

import tn.educanet.evenement.service.PlateformeViewService;

@Service
public class PlateformeViewServiceImpl implements PlateformeViewService {

	@Override
	public void addCommon(Model model, boolean readOnly) {
		model.addAttribute("readOnly", readOnly);
	}

	@Override
	public void prepareGestionNiveaux(Model model) {
		addCommon(model, false);
		model.addAttribute("pageTitle", "Gestion des niveaux");
	}

	@Override
	public void prepareGestionClasses(Model model) {
		addCommon(model, false);
		model.addAttribute("pageTitle", "Gestion des classes");
	}

	@Override
	public void prepareGestionEleves(Model model) {
		addCommon(model, false);
		model.addAttribute("pageTitle", "Gestion des élèves");
	}

	@Override
	public void prepareStockVaccins(Model model) {
		addCommon(model, false);
		model.addAttribute("pageTitle", "Stock des vaccins");
	}

	@Override
	public void prepareRappelsVaccination(Model model) {
		addCommon(model, false);
		model.addAttribute("pageTitle", "Rappels vaccination");
	}

	@Override
	public void prepareVaccinations(Model model) {
		addCommon(model, false);
		model.addAttribute("pageTitle", "Vaccinations élèves");
	}

	@Override
	public void prepareConsultations(Model model) {
		addCommon(model, false);
		model.addAttribute("pageTitle", "Consultations");
	}

	@Override
	public void prepareAccidents(Model model) {
		addCommon(model, false);
		model.addAttribute("pageTitle", "Émergence scolaire");
	}

	@Override
	public void prepareCarnetMedical(Model model) {
		addCommon(model, false);
		model.addAttribute("pageTitle", "Carnet médical");
	}

	@Override
	public void prepareCarnetEleveAdmin(Model model) {
		addCommon(model, false);
		model.addAttribute("pageTitle", "Carnet médical — élève");
	}

	@Override
	public void prepareMaladies(Model model) {
		addCommon(model, false);
		model.addAttribute("pageTitle", "Allergies & maladies chroniques");
	}

	@Override
	public void prepareTableauBordAdmin(Model model) {
		addCommon(model, false);
		model.addAttribute("pageTitle", "Tableau de bord — Administration");
	}

	@Override
	public void prepareTableauBordInfirmier(Model model) {
		addCommon(model, false);
		model.addAttribute("pageTitle", "Tableau de bord — Infirmerie");
	}
}
