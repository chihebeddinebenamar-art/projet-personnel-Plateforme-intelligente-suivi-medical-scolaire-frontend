package tn.educanet.evenement.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

/**
 * Comptes fixes (un admin, un infirmier). Surcharge via {@code educanet.security.*} dans
 * {@code application.properties}. Les parents s’authentifient avec téléphone + mot de passe (backend SOAP).
 */
@ConfigurationProperties(prefix = "educanet.security")
public class EducanetSecurityProperties {

	private String adminUsername = "admin";
	private String adminPassword = "admin123";
	private String infirmierUsername = "infirmier";
	private String infirmierPassword = "infirmier123";

	public String getAdminUsername() {
		return adminUsername;
	}

	public void setAdminUsername(String adminUsername) {
		this.adminUsername = adminUsername;
	}

	public String getAdminPassword() {
		return adminPassword;
	}

	public void setAdminPassword(String adminPassword) {
		this.adminPassword = adminPassword;
	}

	public String getInfirmierUsername() {
		return infirmierUsername;
	}

	public void setInfirmierUsername(String infirmierUsername) {
		this.infirmierUsername = infirmierUsername;
	}

	public String getInfirmierPassword() {
		return infirmierPassword;
	}

	public void setInfirmierPassword(String infirmierPassword) {
		this.infirmierPassword = infirmierPassword;
	}
}
