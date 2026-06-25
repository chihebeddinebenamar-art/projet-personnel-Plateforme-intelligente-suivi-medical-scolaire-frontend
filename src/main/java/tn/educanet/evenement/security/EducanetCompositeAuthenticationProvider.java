package tn.educanet.evenement.security;

import java.util.List;

import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;

import tn.educanet.evenement.service.ScolariteApiService;

@Component
public class EducanetCompositeAuthenticationProvider implements AuthenticationProvider {

	private final ScolariteApiService scolariteApiService;

	public EducanetCompositeAuthenticationProvider(ScolariteApiService scolariteApiService) {
		this.scolariteApiService = scolariteApiService;
	}

	@Override
	public Authentication authenticate(Authentication authentication) throws AuthenticationException {
		String username = authentication.getName();
		Object creds = authentication.getCredentials();
		String password = creds != null ? creds.toString() : "";
		if (!StringUtils.hasText(username)) {
			throw new BadCredentialsException("Identifiants invalides");
		}
		String u = username.trim();
		String role = scolariteApiService.verifyLoginRole(u, password);
		if ("ADMIN".equalsIgnoreCase(role)) {
			return authenticated(u, "ROLE_ADMIN");
		}
		if ("INFIRMIER".equalsIgnoreCase(role)) {
			return authenticated(u, "ROLE_INFIRMIER");
		}
		if ("PARENT".equalsIgnoreCase(role)) {
			return authenticated(u, "ROLE_PARENT");
		}
		throw new BadCredentialsException("Identifiants invalides");
	}

	private static Authentication authenticated(String principal, String role) {
		return new UsernamePasswordAuthenticationToken(principal, null,
				List.of(new SimpleGrantedAuthority(role)));
	}

	@Override
	public boolean supports(Class<?> authentication) {
		return UsernamePasswordAuthenticationToken.class.isAssignableFrom(authentication);
	}
}
