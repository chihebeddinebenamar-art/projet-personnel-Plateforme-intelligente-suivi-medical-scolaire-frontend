package tn.educanet.evenement.serviceimpl;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.time.LocalDate;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.ui.Model;

import tn.educanet.evenement.model.AccidentDto;
import tn.educanet.evenement.model.ClasseDto;
import tn.educanet.evenement.model.ConsultationDto;
import tn.educanet.evenement.model.EleveDto;
import tn.educanet.evenement.model.NiveauDto;
import tn.educanet.evenement.model.RappelVaccinationDto;
import tn.educanet.evenement.model.RappelVaccinationClasseDto;
import tn.educanet.evenement.model.TypeVaccinDto;
import tn.educanet.evenement.model.VaccinationDto;
import tn.educanet.evenement.model.MaladieEleveListDto;
import tn.educanet.evenement.model.RiskLevel;
import tn.educanet.evenement.service.EleveRiskAssessmentService;
import tn.educanet.evenement.service.PlateformeApiService;
import tn.educanet.evenement.service.PlateformeDashboardService;

@Service
public class PlateformeDashboardServiceImpl implements PlateformeDashboardService {

	private final PlateformeApiService api;
	private final EleveRiskAssessmentService eleveRiskAssessmentService;

	public PlateformeDashboardServiceImpl(PlateformeApiService api,
			EleveRiskAssessmentService eleveRiskAssessmentService) {
		this.api = api;
		this.eleveRiskAssessmentService = eleveRiskAssessmentService;
	}

	@Override
	public void addAdminDashboardAttributes(Model model) {
		LocalDate last30 = LocalDate.now().minusDays(30);
		List<NiveauDto> niveaux = api.listNiveaux(null, null);
		List<ClasseDto> toutesClasses = api.listClasses(null, null);
		List<EleveDto> eleves = api.listEleves(null, null, null);
		int totalEleves = eleves.size();
		long countGarcons = eleves.stream().filter(e -> "M".equalsIgnoreCase(e.getSexe())).count();
		long countFilles = eleves.stream().filter(e -> "F".equalsIgnoreCase(e.getSexe())).count();
		List<AccidentDto> accidents = api.listAccidents(null, null, null, null);
		List<ConsultationDto> consultationsRisk = api.listConsultations(null, null, null, null);
		List<MaladieEleveListDto> maladiesRisk = api.listMaladies(null, null, null);
		putRiskDistribution(model, eleveRiskAssessmentService.distributionForAllEleves(eleves, consultationsRisk,
				maladiesRisk, accidents));
		model.addAttribute("countNiveaux", niveaux.size());
		model.addAttribute("countClasses", toutesClasses.size());
		model.addAttribute("countEleves", totalEleves);
		model.addAttribute("countGarcons", countGarcons);
		model.addAttribute("countFilles", countFilles);
		model.addAttribute("countAdminEmergences", accidents.size());
		model.addAttribute("countAdminEmergences30j",
				accidents.stream().filter(a -> a.getDateAccident() != null && !a.getDateAccident().isBefore(last30))
						.count());
		model.addAttribute("avgClassesParNiveau",
				niveaux.isEmpty() ? 0.0 : Math.round(100.0 * (double) toutesClasses.size() / niveaux.size()) / 100.0);
		model.addAttribute("avgElevesParClasse",
				toutesClasses.isEmpty() ? 0.0 : Math.round(100.0 * (double) totalEleves / toutesClasses.size()) / 100.0);

		List<Map<String, Object>> lignes = new ArrayList<>();
		for (NiveauDto n : niveaux) {
			int nbEl = api.listEleves(n.getId(), null, null).size();
			int nbCl = api.listClasses(n.getId(), null).size();
			Map<String, Object> row = new LinkedHashMap<>();
			row.put("nom", n.getNom());
			row.put("nbEleves", nbEl);
			row.put("nbClasses", nbCl);
			row.put("pctEleves", totalEleves > 0 ? Math.round(10000.0 * nbEl / totalEleves) / 100.0 : 0.0);
			lignes.add(row);
		}
		model.addAttribute("statsParNiveau", lignes);
	}

	@Override
	public void addInfirmierDashboardAttributes(Model model) {
		LocalDate today = LocalDate.now();
		LocalDate plus7 = today.plusDays(7);
		LocalDate last30 = today.minusDays(30);

		List<VaccinationDto> vacs = api.listVaccinations(null, null, null, null, null, null);
		int totalEleves = api.listEleves(null, null, null).size();
		long vacTotal = vacs.size();
		long vacReal = vacs.stream().filter(v -> v.getDateVaccination() != null).count();
		long vacAtt = vacTotal - vacReal;
		Set<Long> elevesVaccines = new HashSet<>();
		for (VaccinationDto v : vacs) {
			if (v.getDateVaccination() != null && v.getEleveId() != null) {
				elevesVaccines.add(v.getEleveId());
			}
		}
		model.addAttribute("vacTotal", vacTotal);
		model.addAttribute("vacRealisees", vacReal);
		model.addAttribute("vacEnAttente", vacAtt);
		model.addAttribute("vacPctReal", vacTotal > 0 ? Math.round(10000.0 * vacReal / vacTotal) / 100.0 : 0.0);
		model.addAttribute("vacPctAtt", vacTotal > 0 ? Math.round(10000.0 * vacAtt / vacTotal) / 100.0 : 0.0);
		model.addAttribute("vacCoverageEleves", elevesVaccines.size());
		model.addAttribute("vacCoverageElevesTotal", totalEleves);
		model.addAttribute("vacCoveragePct",
				totalEleves > 0 ? Math.round(10000.0 * elevesVaccines.size() / totalEleves) / 100.0 : 0.0);
		List<Map<String, Object>> elevesEnAttenteRows = buildPendingVaccinationRows(vacs);
		model.addAttribute("pendingVaccinationRows", elevesEnAttenteRows);
		model.addAttribute("countElevesVaccinationEnAttente", elevesEnAttenteRows.size());

		List<RappelVaccinationDto> rappels = new ArrayList<>(api.listRappelsVaccination());
		enrichRappelClassesNiveauNom(rappels, api.listClasses(null, null), api.listNiveaux(null, null));
		model.addAttribute("countRappels", rappels.size());
		model.addAttribute("countRappelsProchain7J",
				rappels.stream()
						.filter(r -> r.getDatePrevue() != null && !r.getDatePrevue().isBefore(today)
								&& !r.getDatePrevue().isAfter(plus7))
						.count());
		model.addAttribute("countRappelsEnRetard",
				rappels.stream().filter(r -> r.getDatePrevue() != null && r.getDatePrevue().isBefore(today)).count());
		List<Map<String, Object>> rappelsVaccinationAVenirRows = buildRappelsVaccinationAVenirRows(rappels, today);
		model.addAttribute("countRappelsVaccinationAVenir", rappelsVaccinationAVenirRows.size());
		model.addAttribute("rappelsVaccinationAVenirRows", rappelsVaccinationAVenirRows);

		List<ConsultationDto> consults = api.listConsultations(null, null, null, null);
		model.addAttribute("countConsultations", consults.size());
		model.addAttribute("countConsultations30j",
				consults.stream().filter(c -> c.getDateConsultation() != null && !c.getDateConsultation().isBefore(last30))
						.count());
		model.addAttribute("countConsultationsFievre",
				consults.stream().filter(c -> c.getTemperature() != null && c.getTemperature() >= 38.0).count());
		model.addAttribute("countConsultationsSymptomes",
				consults.stream().filter(c -> c.isVomissement() || c.isDiarrhee()).count());

		List<AccidentDto> accidents = api.listAccidents(null, null, null, null);
		model.addAttribute("countAccidents", accidents.size());
		model.addAttribute("countAccidents30j",
				accidents.stream().filter(a -> a.getDateAccident() != null && !a.getDateAccident().isBefore(last30))
						.count());

		List<TypeVaccinDto> types = api.listTypesVaccins();
		int stockDoses = types.stream().mapToInt(TypeVaccinDto::getQuantiteTotale).sum();
		long typesStockZero = types.stream().filter(t -> t.getQuantiteTotale() <= 0).count();
		long typesStockCritique = types.stream().filter(t -> t.getQuantiteTotale() > 0 && t.getQuantiteTotale() <= 10)
				.count();
		model.addAttribute("stockDosesTotal", stockDoses);
		model.addAttribute("stockTypesCount", types.size());
		model.addAttribute("stockTypesVides", typesStockZero);
		model.addAttribute("stockTypesCritiques", typesStockCritique);
		List<Map<String, Object>> stockFaibleRows = buildLowStockRows(types, 3);
		model.addAttribute("stockFaibleRows", stockFaibleRows);
		model.addAttribute("countStockFaibleTypes", stockFaibleRows.size());

		List<MaladieEleveListDto> maladies = api.listMaladies(null, null, null);
		long countAllergies = maladies.stream()
				.filter(m -> m.getType() != null && "ALLERGIE".equalsIgnoreCase(m.getType().trim()))
				.count();
		long countChroniques = maladies.stream()
				.filter(m -> m.getType() != null && "MALADIE_CHRONIQUE".equalsIgnoreCase(m.getType().trim()))
				.count();
		Set<Long> elevesAvecMaladies = new HashSet<>();
		for (MaladieEleveListDto m : maladies) {
			if (m.getEleveId() != null) {
				elevesAvecMaladies.add(m.getEleveId());
			}
		}
		model.addAttribute("countMaladiesTotal", maladies.size());
		model.addAttribute("countAllergies", countAllergies);
		model.addAttribute("countChroniques", countChroniques);
		model.addAttribute("countElevesAvecMaladies", elevesAvecMaladies.size());
		model.addAttribute("maladiesChroniquesPct",
				maladies.size() > 0 ? Math.round(10000.0 * countChroniques / maladies.size()) / 100.0 : 0.0);
		model.addAttribute("maladiesAllergiesPct",
				maladies.size() > 0 ? Math.round(10000.0 * countAllergies / maladies.size()) / 100.0 : 0.0);

		model.addAttribute("activiteConsultPct",
				consults.size() + accidents.size() > 0
						? Math.round(10000.0 * consults.size() / (consults.size() + accidents.size())) / 100.0
						: 0.0);
		model.addAttribute("activiteAccidentPct",
				consults.size() + accidents.size() > 0
						? Math.round(10000.0 * accidents.size() / (consults.size() + accidents.size())) / 100.0
						: 0.0);

		List<EleveDto> elevesPourRisque = api.listEleves(null, null, null);
		putRiskDistribution(model, eleveRiskAssessmentService.distributionForAllEleves(elevesPourRisque, consults,
				maladies, accidents));
		model.addAttribute("riskElevesRows", buildRiskRows(elevesPourRisque, consults, maladies, accidents));
	}

	private static void putRiskDistribution(Model model, Map<RiskLevel, Integer> dist) {
		model.addAttribute("countElevesRisqueFaible", dist.getOrDefault(RiskLevel.LOW, 0));
		model.addAttribute("countElevesRisqueMoyen", dist.getOrDefault(RiskLevel.MEDIUM, 0));
		model.addAttribute("countElevesRisqueEleve", dist.getOrDefault(RiskLevel.HIGH, 0));
	}

	private static List<Map<String, Object>> buildRiskRows(List<EleveDto> eleves, List<ConsultationDto> consultations,
			List<MaladieEleveListDto> maladies, List<AccidentDto> accidents) {
		List<Map<String, Object>> rows = new ArrayList<>();
		for (EleveDto eleve : eleves) {
			if (eleve == null || eleve.getId() == null) {
				continue;
			}
			var assessment = EleveRiskScoring.evaluate(eleve.getId(), consultations, maladies, accidents);
			Map<String, Object> row = new LinkedHashMap<>();
			row.put("eleveId", eleve.getId());
			row.put("nomComplet", (safe(eleve.getNom()) + " " + safe(eleve.getPrenom())).trim());
			row.put("classeNom", safe(eleve.getClasseNom()));
			row.put("niveauNom", safe(eleve.getNiveauNom()));
			row.put("riskLevel", assessment.riskLevel().name());
			row.put("riskScore", assessment.riskScore());
			rows.add(row);
		}
		rows.sort(Comparator
				.comparing((Map<String, Object> r) -> (Integer) r.get("riskScore")).reversed()
				.thenComparing(r -> (String) r.get("nomComplet")));
		return rows;
	}

	private static String safe(String v) {
		return v == null ? "" : v.trim();
	}

	private static List<Map<String, Object>> buildPendingVaccinationRows(List<VaccinationDto> vacs) {
		if (vacs == null || vacs.isEmpty()) {
			return List.of();
		}
		Map<Long, VaccinationDto> pendingByEleve = vacs.stream()
				.filter(PlateformeDashboardServiceImpl::isPendingVaccination)
				.filter(v -> v.getEleveId() != null)
				.collect(Collectors.toMap(
						VaccinationDto::getEleveId,
						v -> v,
						PlateformeDashboardServiceImpl::pickMostRelevantPendingVaccination,
						LinkedHashMap::new));
		List<Map<String, Object>> rows = new ArrayList<>();
		for (VaccinationDto v : pendingByEleve.values()) {
			Map<String, Object> row = new LinkedHashMap<>();
			row.put("eleveId", v.getEleveId());
			row.put("vaccinationId", v.getId());
			row.put("nomComplet", safe(v.getEleveNomComplet()));
			row.put("classeNom", safe(v.getClasseNom()));
			row.put("niveauNom", safe(v.getNiveauNom()));
			row.put("typeVaccinNom", safe(v.getTypeVaccinNom()));
			row.put("datePrevue", v.getDatePrevue());
			row.put("status", safe(v.getStatus()));
			rows.add(row);
		}
		rows.sort(Comparator
				.comparing((Map<String, Object> r) -> (String) r.get("nomComplet"))
				.thenComparing(r -> (String) r.get("classeNom")));
		return rows;
	}

	private static boolean isPendingVaccination(VaccinationDto v) {
		if (v == null) {
			return false;
		}
		String status = v.getStatus() == null ? "" : v.getStatus().trim();
		return "EN_ATTENTE".equalsIgnoreCase(status) || v.getDateVaccination() == null;
	}

	private static VaccinationDto pickMostRelevantPendingVaccination(VaccinationDto a, VaccinationDto b) {
		LocalDate aPrevue = a == null ? null : a.getDatePrevue();
		LocalDate bPrevue = b == null ? null : b.getDatePrevue();
		if (aPrevue != null && bPrevue != null) {
			if (aPrevue.isAfter(bPrevue)) {
				return a;
			}
			if (bPrevue.isAfter(aPrevue)) {
				return b;
			}
		} else if (aPrevue != null) {
			return a;
		} else if (bPrevue != null) {
			return b;
		}
		long aId = a != null && a.getId() != null ? a.getId() : Long.MIN_VALUE;
		long bId = b != null && b.getId() != null ? b.getId() : Long.MIN_VALUE;
		return aId >= bId ? a : b;
	}

	/** Rappels dont la date prévue est aujourd'hui ou dans le futur (pas encore dépassée). */
	private static List<Map<String, Object>> buildRappelsVaccinationAVenirRows(List<RappelVaccinationDto> rappels,
			LocalDate today) {
		if (rappels == null || rappels.isEmpty()) {
			return List.of();
		}
		List<RappelVaccinationDto> upcoming = rappels.stream()
				.filter(r -> r != null && r.getDatePrevue() != null && !r.getDatePrevue().isBefore(today))
				.sorted(Comparator.comparing(RappelVaccinationDto::getDatePrevue)
						.thenComparing(r -> r.getId() != null ? r.getId() : 0L))
				.toList();
		List<Map<String, Object>> rows = new ArrayList<>();
		for (RappelVaccinationDto r : upcoming) {
			Map<String, Object> row = new LinkedHashMap<>();
			row.put("id", r.getId());
			row.put("datePrevue", r.getDatePrevue());
			row.put("typeVaccinNom", safe(r.getTypeVaccinNom()));
			row.put("classesResume", formatRappelClassesResume(r));
			row.put("remarque", safe(r.getRemarque()));
			rows.add(row);
		}
		return rows;
	}

	private static String formatRappelClassesResume(RappelVaccinationDto r) {
		if (r == null || r.getClasses() == null || r.getClasses().isEmpty()) {
			return "—";
		}
		return r.getClasses().stream()
				.filter(java.util.Objects::nonNull)
				.map(RappelVaccinationClasseDto::getNom)
				.map(PlateformeDashboardServiceImpl::safe)
				.filter(s -> !s.isEmpty())
				.collect(Collectors.joining(", "));
	}

	private static void enrichRappelClassesNiveauNom(List<RappelVaccinationDto> rappels, List<ClasseDto> toutesClasses,
			List<NiveauDto> niveaux) {
		if (rappels == null || rappels.isEmpty()) {
			return;
		}
		Map<Long, ClasseDto> classeParId = toutesClasses == null ? Map.of()
				: toutesClasses.stream()
						.filter(c -> c != null && c.getId() != null)
						.collect(Collectors.toMap(ClasseDto::getId, c -> c, (a, b) -> a));
		Map<Long, String> nomNiveauParId = niveaux == null ? Map.of()
				: niveaux.stream()
						.filter(n -> n != null && n.getId() != null && n.getNom() != null && !n.getNom().isBlank())
						.collect(Collectors.toMap(NiveauDto::getId, NiveauDto::getNom, (a, b) -> a));
		for (RappelVaccinationDto r : rappels) {
			if (r == null || r.getClasses() == null) {
				continue;
			}
			for (RappelVaccinationClasseDto cl : r.getClasses()) {
				if (cl == null) {
					continue;
				}
				ClasseDto cd = cl.getId() != null ? classeParId.get(cl.getId()) : null;
				if (cd != null) {
					if (cl.getNiveauId() == null && cd.getNiveauId() != null) {
						cl.setNiveauId(cd.getNiveauId());
					}
					if ((cl.getNiveauNom() == null || cl.getNiveauNom().isBlank())
							&& cd.getNiveauNom() != null && !cd.getNiveauNom().isBlank()) {
						cl.setNiveauNom(cd.getNiveauNom());
					}
				}
				if ((cl.getNiveauNom() == null || cl.getNiveauNom().isBlank()) && cl.getNiveauId() != null) {
					String nn = nomNiveauParId.get(cl.getNiveauId());
					if (nn != null) {
						cl.setNiveauNom(nn);
					}
				}
			}
		}
	}

	private static List<Map<String, Object>> buildLowStockRows(List<TypeVaccinDto> types, int threshold) {
		if (types == null || types.isEmpty()) {
			return List.of();
		}
		List<Map<String, Object>> rows = new ArrayList<>();
		for (TypeVaccinDto t : types) {
			if (t == null || t.getId() == null) {
				continue;
			}
			if (t.getQuantiteTotale() <= threshold) {
				Map<String, Object> row = new LinkedHashMap<>();
				row.put("typeVaccinId", t.getId());
				row.put("nom", safe(t.getNom()));
				row.put("quantiteTotale", t.getQuantiteTotale());
				rows.add(row);
			}
		}
		rows.sort(Comparator
				.comparing((Map<String, Object> r) -> (Integer) r.get("quantiteTotale"))
				.thenComparing(r -> (String) r.get("nom")));
		return rows;
	}
}
