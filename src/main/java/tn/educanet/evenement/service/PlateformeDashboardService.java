package tn.educanet.evenement.service;

import org.springframework.ui.Model;

/**
 * Agrégations pour les tableaux de bord (données calculées côté serveur, sans JavaScript).
 */
public interface PlateformeDashboardService {

	void addAdminDashboardAttributes(Model model);

	void addInfirmierDashboardAttributes(Model model);
}
