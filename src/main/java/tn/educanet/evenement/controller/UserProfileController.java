package tn.educanet.evenement.controller;

import java.util.Collection;

import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class UserProfileController {

	@GetMapping("/profile")
	public String profileRedirect(Authentication authentication) {
		if (hasRole(authentication, "ROLE_ADMIN")) {
			return "redirect:/admin/profile";
		}
		if (hasRole(authentication, "ROLE_INFIRMIER")) {
			return "redirect:/infirmier/profile";
		}
		if (hasRole(authentication, "ROLE_PARENT")) {
			return "redirect:/parent/profile";
		}
		return "redirect:/login";
	}

	@GetMapping("/admin/profile")
	public String adminProfile(Authentication authentication, Model model) {
		if (!hasRole(authentication, "ROLE_ADMIN")) {
			throw new AccessDeniedException("Accès refusé.");
		}
		model.addAttribute("pageTitle", "Profil administrateur");
		model.addAttribute("profileUsername", authentication != null ? authentication.getName() : "");
		model.addAttribute("profileRoleLabel", "Administrateur");
		return "admin-profil";
	}

	@GetMapping("/infirmier/profile")
	public String infirmierProfile(Authentication authentication, Model model) {
		if (!hasRole(authentication, "ROLE_INFIRMIER")) {
			throw new AccessDeniedException("Accès refusé.");
		}
		model.addAttribute("pageTitle", "Profil infirmier");
		model.addAttribute("profileUsername", authentication != null ? authentication.getName() : "");
		model.addAttribute("profileRoleLabel", "Infirmier");
		return "educanet/infirmier-profile";
	}

	private boolean hasRole(Authentication authentication, String role) {
		if (authentication == null || authentication.getAuthorities() == null) {
			return false;
		}
		Collection<? extends GrantedAuthority> authorities = authentication.getAuthorities();
		for (GrantedAuthority authority : authorities) {
			if (role.equals(authority.getAuthority())) {
				return true;
			}
		}
		return false;
	}
}
