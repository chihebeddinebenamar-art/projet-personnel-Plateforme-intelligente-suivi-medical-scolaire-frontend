package tn.educanet.evenement;

import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ModelAttribute;

import jakarta.servlet.http.HttpServletRequest;
import tn.educanet.evenement.service.PlateformeApiService;

@ControllerAdvice
public class GlobalModelAdvice {

	private final PlateformeApiService plateformeApiService;

	public GlobalModelAdvice(PlateformeApiService plateformeApiService) {
		this.plateformeApiService = plateformeApiService;
	}

	/**
	 * URL utilisée par le JS ({@code fetch}) : même origine que le front + {@link tn.educanet.evenement.controller.BackendApiProxyController}.
	 */
	@ModelAttribute
	public void addApiBaseUrl(Model model, HttpServletRequest request) {
		String ctx = request.getContextPath();
		model.addAttribute("apiBaseUrl", ctx == null ? "" : ctx);
		model.addAttribute("backendApiPublicUrl", plateformeApiService.getApiBaseUrl());
	}
}
