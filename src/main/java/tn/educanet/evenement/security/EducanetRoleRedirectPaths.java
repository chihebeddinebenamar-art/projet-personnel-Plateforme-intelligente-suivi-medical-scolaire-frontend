package tn.educanet.evenement.security;

import java.util.Collection;

import org.springframework.security.authentication.AnonymousAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;

/**
 * Cible après connexion (ou quand un utilisateur déjà connecté ouvre {@code /} ou {@code /login}).
 */
public final class EducanetRoleRedirectPaths {

	private EducanetRoleRedirectPaths() {
	}

	/**
	 * @return chemin relatif (ex. {@code /tableau-bord}) si session authentifiée (non anonyme), sinon {@code null}
	 */
	public static String pathForAuthenticatedUser(Authentication authentication) {
		if (authentication == null || !authentication.isAuthenticated()
				|| authentication instanceof AnonymousAuthenticationToken) {
			return null;
		}
		Collection<? extends GrantedAuthority> authorities = authentication.getAuthorities();
		if (has(authorities, "ROLE_ADMIN")) {
			return "/tableau-bord";
		}
		if (has(authorities, "ROLE_INFIRMIER")) {
			return "/infirmier/tableau-bord";
		}
		if (has(authorities, "ROLE_PARENT")) {
			return "/parent";
		}
		// Session authentifiée mais sans rôle connu : ne pas renvoyer vers /login (évite toute ambiguïté avec la page de connexion).
		return null;
	}

	private static boolean has(Collection<? extends GrantedAuthority> authorities, String role) {
		if (authorities == null) {
			return false;
		}
		for (GrantedAuthority a : authorities) {
			if (role.equals(a.getAuthority())) {
				return true;
			}
		}
		return false;
	}
}
