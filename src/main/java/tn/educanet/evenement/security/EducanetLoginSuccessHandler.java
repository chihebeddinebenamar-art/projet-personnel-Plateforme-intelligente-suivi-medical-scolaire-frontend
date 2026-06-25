package tn.educanet.evenement.security;

import java.io.IOException;

import org.springframework.security.core.Authentication;
import org.springframework.security.web.authentication.SimpleUrlAuthenticationSuccessHandler;
import org.springframework.stereotype.Component;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class EducanetLoginSuccessHandler extends SimpleUrlAuthenticationSuccessHandler {

	public EducanetLoginSuccessHandler() {
		setDefaultTargetUrl("/tableau-bord");
		setAlwaysUseDefaultTargetUrl(false);
	}

	@Override
	public void onAuthenticationSuccess(HttpServletRequest request, HttpServletResponse response,
			Authentication authentication) throws IOException, ServletException {
		String ctx = request.getContextPath();
		String path = EducanetRoleRedirectPaths.pathForAuthenticatedUser(authentication);
		if (path != null && !"/login".equals(path)) {
			getRedirectStrategy().sendRedirect(request, response, ctx + path);
			return;
		}
		super.onAuthenticationSuccess(request, response, authentication);
	}
}
