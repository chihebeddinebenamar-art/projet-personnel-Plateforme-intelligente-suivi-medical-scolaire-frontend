package tn.educanet.evenement;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ViewControllerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebMvcViewConfig implements WebMvcConfigurer {

	@Override
	public void addViewControllers(ViewControllerRegistry registry) {
		// Accueil et connexion : {@link HomeController} (/, /login) — plus de forward vers index.html (évite iframes / erreurs navigateur).
		registry.addRedirectViewController("/index.html", "/");

		// Alias identiques à backend-front (chemins courts → routes du nouveau projet)
		registry.addRedirectViewController("/vaccination", "/infirmier/vaccinations");
		registry.addRedirectViewController("/consultation", "/infirmier/consultations");
		registry.addRedirectViewController("/accidents", "/infirmier/accidents");
		registry.addRedirectViewController("/carnet", "/carnet-medical");
		registry.addRedirectViewController("/niveau", "/gestion-niveaux");
		registry.addRedirectViewController("/class", "/gestion-classes");
		registry.addRedirectViewController("/infirmier/dossier-medical", "/carnet-medical");
	}
}
