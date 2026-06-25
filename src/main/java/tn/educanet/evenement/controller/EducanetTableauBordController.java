package tn.educanet.evenement.controller;

import java.time.LocalDate;
import java.time.Period;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import tn.educanet.evenement.model.ConsultationDto;
import tn.educanet.evenement.model.EleveDto;
import tn.educanet.evenement.model.MaladieEleveListDto;
import tn.educanet.evenement.service.PlateformeApiService;
import tn.educanet.evenement.service.PlateformeDashboardService;
import tn.educanet.evenement.service.PlateformeViewService;

@Controller
public class EducanetTableauBordController {

	private final PlateformeViewService plateformeViewService;
	private final PlateformeDashboardService plateformeDashboardService;
	private final PlateformeApiService plateformeApiService;

	public EducanetTableauBordController(PlateformeViewService plateformeViewService,
			PlateformeDashboardService plateformeDashboardService,
			PlateformeApiService plateformeApiService) {
		this.plateformeViewService = plateformeViewService;
		this.plateformeDashboardService = plateformeDashboardService;
		this.plateformeApiService = plateformeApiService;
	}

	@GetMapping("/plateforme-educanet")
	public String plateformeHome() {
		return "redirect:/tableau-bord";
	}

	@GetMapping("/tableau-bord")
	public String tableauBordAdmin(Model model) {
		plateformeViewService.prepareTableauBordAdmin(model);
		plateformeDashboardService.addAdminDashboardAttributes(model);
		return "educanet/tableau-bord-admin";
	}

	@GetMapping("/infirmier/tableau-bord")
	public String tableauBordInfirmier(Model model) {
		plateformeViewService.prepareTableauBordInfirmier(model);
		plateformeDashboardService.addInfirmierDashboardAttributes(model);
		return "educanet/tableau-bord-infirmier";
	}

	@GetMapping("/infirmier/statistiques")
	public String statistiquesInfirmier(Model model) {
		plateformeViewService.addCommon(model, false);
		model.addAttribute("pageTitle", "Statistiques températures");

		List<ConsultationDto> consultations = plateformeApiService.listConsultations(null, null, null, null);
		int countSansTemperature = 0;

		int binMoins36 = 0;
		int bin36_36_9 = 0;
		int bin37_37_9 = 0;
		int bin38_38_9 = 0;
		int bin39Plus = 0;
		int countNormal = 0;
		int countFievreLegere = 0;
		int countFievreElevee = 0;

		Map<LocalDate, Integer> countsParDate = new LinkedHashMap<>();
		LocalDate today = LocalDate.now();
		for (int i = 6; i >= 0; i--) {
			countsParDate.put(today.minusDays(i), 0);
		}

		for (ConsultationDto c : consultations) {
			if (c.getDateConsultation() != null && countsParDate.containsKey(c.getDateConsultation())) {
				countsParDate.put(c.getDateConsultation(), countsParDate.get(c.getDateConsultation()) + 1);
			}

			Double t = c.getTemperature();
			if (t == null) {
				countSansTemperature++;
				continue;
			}
			if (t < 36.0) {
				binMoins36++;
			} else if (t < 37.0) {
				bin36_36_9++;
			} else if (t < 38.0) {
				bin37_37_9++;
			} else if (t < 39.0) {
				bin38_38_9++;
			} else {
				bin39Plus++;
			}

			if (t < 37.5) {
				countNormal++;
			} else if (t < 39.0) {
				countFievreLegere++;
			} else {
				countFievreElevee++;
			}
		}

		List<Map<String, Object>> histogram = new ArrayList<>();
		histogram.add(histogramRow("< 36.0°C", binMoins36, "bg-label-primary"));
		histogram.add(histogramRow("36.0 - 36.9°C", bin36_36_9, "bg-label-primary"));
		histogram.add(histogramRow("37.0 - 37.9°C", bin37_37_9, "bg-label-warning"));
		histogram.add(histogramRow("38.0 - 38.9°C", bin38_38_9, "bg-label-warning"));
		histogram.add(histogramRow(">= 39.0°C", bin39Plus, "bg-label-danger"));

		List<Map<String, Object>> histogramFievre = new ArrayList<>();
		histogramFievre.add(histogramRow("Normal (< 37.5°C)", countNormal, "bg-success"));
		histogramFievre.add(histogramRow("Fièvre légère (37.5 - 38.9°C)", countFievreLegere, "bg-warning"));
		histogramFievre.add(histogramRow("Fièvre élevée (>= 39.0°C)", countFievreElevee, "bg-danger"));

		DateTimeFormatter dateCourt = DateTimeFormatter.ofPattern("dd/MM");
		List<Map<String, Object>> histogramDates = new ArrayList<>();
		for (Map.Entry<LocalDate, Integer> entry : countsParDate.entrySet()) {
			histogramDates.add(histogramRow(entry.getKey().format(dateCourt), entry.getValue(), "bg-info"));
		}
		Map<String, Object> histogramAxis = applyHeights(histogram);
		Map<String, Object> histogramFievreAxis = applyHeights(histogramFievre);
		Map<String, Object> histogramDatesAxis = applyHeights(histogramDates);

		model.addAttribute("histogramAxis", histogramAxis);
		model.addAttribute("histogramFievreAxis", histogramFievreAxis);
		model.addAttribute("histogramDatesAxis", histogramDatesAxis);
		model.addAttribute("chartTempJson", chartSeriesJson(histogram));
		model.addAttribute("chartFievreJson", chartSeriesJson(histogramFievre));
		model.addAttribute("chartDatesJson", chartSeriesJson(histogramDates));

		List<MaladieEleveListDto> maladies = plateformeApiService.listMaladies(null, null, null);
		List<EleveDto> eleves = plateformeApiService.listEleves(null, null, null);
		Map<Long, Integer> ageParEleveId = new HashMap<>();
		LocalDate aujourdhui = LocalDate.now();
		for (EleveDto e : eleves) {
			if (e.getId() == null || e.getDateNaissance() == null) {
				continue;
			}
			int ans = Period.between(e.getDateNaissance(), aujourdhui).getYears();
			ageParEleveId.put(e.getId(), Math.max(0, ans));
		}
		TreeMap<Integer, Integer> maladiesParAge = new TreeMap<>();
		for (MaladieEleveListDto m : maladies) {
			Long eleveId = m.getEleveId();
			if (eleveId == null) {
				continue;
			}
			Integer age = ageParEleveId.get(eleveId);
			if (age == null) {
				continue;
			}
			maladiesParAge.merge(age, 1, Integer::sum);
		}
		if (!maladiesParAge.isEmpty()) {
			int ageMin = maladiesParAge.firstKey();
			int ageMax = maladiesParAge.lastKey();
			for (int a = ageMin; a <= ageMax; a++) {
				maladiesParAge.putIfAbsent(a, 0);
			}
		} else {
			for (int a = 6; a <= 15; a++) {
				maladiesParAge.put(a, 0);
			}
		}
		List<Map<String, Object>> histogramMaladiesAge = new ArrayList<>();
		for (Map.Entry<Integer, Integer> ent : maladiesParAge.entrySet()) {
			histogramMaladiesAge.add(histogramRow(ent.getKey() + " ans", ent.getValue(), "bg-label-info"));
		}
		Map<String, Object> histogramMaladiesAgeAxis = applyHeights(histogramMaladiesAge);
		model.addAttribute("histogramMaladiesAgeAxis", histogramMaladiesAgeAxis);
		model.addAttribute("chartMaladiesAgeJson", chartSeriesJson(histogramMaladiesAge));
		model.addAttribute("countMaladiesListe", maladies.size());
		model.addAttribute("countMaladiesAvecAge", maladies.stream()
				.filter(m -> m.getEleveId() != null && ageParEleveId.containsKey(m.getEleveId())).count());

		model.addAttribute("countConsultations", consultations.size());
		model.addAttribute("countSansTemperature", countSansTemperature);
		return "educanet/infirmier-statistiques";
	}

	private static String chartSeriesJson(List<Map<String, Object>> rows) {
		StringBuilder sb = new StringBuilder();
		sb.append('[');
		for (int i = 0; i < rows.size(); i++) {
			Map<String, Object> row = rows.get(i);
			if (i > 0) {
				sb.append(',');
			}
			String label = row.get("label") != null ? row.get("label").toString() : "";
			int count = row.get("count") instanceof Integer ? (Integer) row.get("count") : 0;
			sb.append("{\"label\":").append(jsonString(label)).append(",\"count\":").append(count).append('}');
		}
		sb.append(']');
		return sb.toString();
	}

	/** Chaîne JSON entre guillemets (échappement minimal, sans dépendance Jackson). */
	private static StringBuilder jsonString(String s) {
		StringBuilder out = new StringBuilder("\"");
		for (int i = 0; i < s.length(); i++) {
			char c = s.charAt(i);
			switch (c) {
			case '\\':
				out.append("\\\\");
				break;
			case '"':
				out.append("\\\"");
				break;
			case '\b':
				out.append("\\b");
				break;
			case '\f':
				out.append("\\f");
				break;
			case '\n':
				out.append("\\n");
				break;
			case '\r':
				out.append("\\r");
				break;
			case '\t':
				out.append("\\t");
				break;
			default:
				if (c < 0x20) {
					out.append(String.format("\\u%04x", (int) c));
				} else {
					out.append(c);
				}
			}
		}
		return out.append('"');
	}

	private static Map<String, Object> histogramRow(String label, int count, String colorClass) {
		Map<String, Object> row = new LinkedHashMap<>();
		row.put("label", label);
		row.put("count", count);
		row.put("colorClass", colorClass);
		row.put("heightPercent", 0.0);
		return row;
	}

	private static Map<String, Object> applyHeights(List<Map<String, Object>> rows) {
		int maxValue = 0;
		int minValue = Integer.MAX_VALUE;
		for (Map<String, Object> row : rows) {
			int value = (Integer) row.get("count");
			if (value > maxValue) {
				maxValue = value;
			}
			if (value < minValue) {
				minValue = value;
			}
		}
		if (rows.isEmpty()) {
			Map<String, Object> axis = new LinkedHashMap<>();
			List<Integer> ticks = new ArrayList<>();
			ticks.add(1);
			ticks.add(0);
			axis.put("min", 0);
			axis.put("max", 1);
			axis.put("ticks", ticks);
			return axis;
		}

		int yMin = 0;
		int yMax = maxValue;
		if (maxValue > 0 && minValue < maxValue) {
			int range = maxValue - minValue;
			int padding = Math.max(1, (int) Math.ceil(range * 0.15));
			yMin = Math.max(0, minValue - padding);
		}
		if (yMax <= yMin) {
			yMax = yMin + 1;
		}

		for (Map<String, Object> row : rows) {
			int value = (Integer) row.get("count");
			double heightPercent = Math.round(1000.0 * (value - yMin) / (yMax - yMin)) / 10.0;
			if (heightPercent < 0.0) {
				heightPercent = 0.0;
			} else if (heightPercent > 100.0) {
				heightPercent = 100.0;
			}
			row.put("heightPercent", heightPercent);
		}

		Map<String, Object> axis = new LinkedHashMap<>();
		List<Integer> ticks = new ArrayList<>();
		ticks.add(yMax);
		ticks.add((int) Math.round(yMin + (yMax - yMin) * 0.75));
		ticks.add((int) Math.round(yMin + (yMax - yMin) * 0.50));
		ticks.add((int) Math.round(yMin + (yMax - yMin) * 0.25));
		ticks.add(yMin);
		axis.put("min", yMin);
		axis.put("max", yMax);
		axis.put("ticks", ticks);
		return axis;
	}
}
