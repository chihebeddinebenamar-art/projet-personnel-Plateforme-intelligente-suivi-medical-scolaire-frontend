package tn.educanet.evenement.configsecurity;

import org.jspecify.annotations.Nullable;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.stereotype.Component;

/**
 * Temporary fallback provider.
 *
 * The original SOAP-based authentication depends on generated classes under
 * package `tn.educanet.business.ws.*` that are currently missing from this
 * module. This implementation keeps compilation green and fails authentication
 * explicitly until SOAP artifacts are restored.
 */
@Component
public class FrontAuthenticationProvider implements AuthenticationProvider {

	@Override
	public @Nullable Authentication authenticate(Authentication authentication) throws AuthenticationException {
		throw new BadCredentialsException(
				"Authentication backend unavailable: SOAP client classes (tn.educanet.business.ws.*) are missing.");
	}

	@Override
	public boolean supports(Class<?> authentication) {
		return UsernamePasswordAuthenticationToken.class.isAssignableFrom(authentication);
	}
}
