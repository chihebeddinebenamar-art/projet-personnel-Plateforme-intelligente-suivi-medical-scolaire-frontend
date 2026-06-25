package tn.educanet.evenement.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "educanet.parent")
public class ParentPortalProperties {

	/** Nom de l'établissement affiché dans la barre parent. */
	private String schoolName = "Educanet";

	/**
	 * URL du logo (chemin relatif à la racine de l'application, ex. /img/ecole-logo.svg).
	 * Remplacez par votre fichier dans src/main/resources/static/.
	 */
	private String logoUrl = "/resources/img/elements/logo-educanet-PNG.png";

	public String getSchoolName() {
		return schoolName;
	}

	public void setSchoolName(String schoolName) {
		this.schoolName = schoolName;
	}

	public String getLogoUrl() {
		return logoUrl;
	}

	public void setLogoUrl(String logoUrl) {
		this.logoUrl = logoUrl;
	}
}
