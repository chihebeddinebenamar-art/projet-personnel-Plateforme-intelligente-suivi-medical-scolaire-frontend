package tn.educanet.evenement.controller;

import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

import tn.educanet.evenement.security.EducanetRoleRedirectPaths;

/**
 * Page d’accueil unique : connexion par défaut, puis redirection selon le rôle (plus de forward vers {@code index.html}).
 */
@Controller
public class HomeController {

	@GetMapping("/")
	public String root(Authentication authentication) {
		String target = EducanetRoleRedirectPaths.pathForAuthenticatedUser(authentication);
		if (target == null) {
			return "redirect:/login";
		}
		return "redirect:" + target;
	}

	@GetMapping("/login")
	public String loginPage(Authentication authentication) {
		String target = EducanetRoleRedirectPaths.pathForAuthenticatedUser(authentication);
		if (target != null && !"/login".equals(target)) {
			return "redirect:" + target;
		}
		return "login";
	}
}
