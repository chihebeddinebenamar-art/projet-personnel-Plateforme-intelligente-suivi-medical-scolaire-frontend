package tn.educanet.evenement;

import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.util.matcher.RequestMatcher;

import jakarta.servlet.DispatcherType;

import tn.educanet.evenement.config.EducanetSecurityProperties;
import tn.educanet.evenement.security.EducanetCompositeAuthenticationProvider;
import tn.educanet.evenement.security.EducanetLoginSuccessHandler;

@Configuration
@EnableWebSecurity
@EnableConfigurationProperties(EducanetSecurityProperties.class)
public class SecurityConfig {

	/** Spring Security 7 ne fournit plus {@code AntPathRequestMatcher} sur le classpath web ; matcher minimal pour les liens GET {@code /logout}. */
	private static final RequestMatcher LOGOUT_REQUEST_MATCHER = request -> {
		String uri = request.getRequestURI();
		if (uri == null) {
			return false;
		}
		String context = request.getContextPath();
		if (context != null && !context.isEmpty() && uri.startsWith(context)) {
			uri = uri.substring(context.length());
		}
		return "/logout".equals(uri);
	};

	@Bean
	public SecurityFilterChain securityFilterChain(HttpSecurity http,
			EducanetCompositeAuthenticationProvider authProvider,
			EducanetLoginSuccessHandler loginSuccessHandler) throws Exception {
		http.csrf(csrf -> csrf.disable());
		http.authenticationProvider(authProvider);
		http.authorizeHttpRequests(auth -> auth
				// Spring Security 7 autorise tous les dispatches : sans ceci, le FORWARD vers login.jsp
				// peut retomber sur .authenticated() → redirection infinie vers /login (ERR_TOO_MANY_REDIRECTS).
				.dispatcherTypeMatchers(DispatcherType.FORWARD, DispatcherType.ERROR).permitAll()
				.requestMatchers("/login", "/login/", "/logout", "/ping", "/error").permitAll()
				.requestMatchers("/", "/index.html").permitAll()
				.requestMatchers("/resources/**", "/css/**", "/js/**", "/images/**").permitAll()
				.requestMatchers("/CategoryEvent").permitAll()
				.requestMatchers("/parent/**").hasRole("PARENT")
				.requestMatchers("/infirmier/**", "/carnet-medical", "/carnet-medical/**").hasRole("INFIRMIER")
				.requestMatchers("/admin/**").hasRole("ADMIN")
				.requestMatchers("/tableau-bord", "/plateforme-educanet", "/gestion-niveaux", "/gestion-classes",
						"/gestion-eleves", "/gestion-eleves/**").hasRole("ADMIN")
				.requestMatchers("/api/**").authenticated()
				.anyRequest().authenticated());
		http.formLogin(form -> form.loginPage("/login").loginProcessingUrl("/login")
				.successHandler(loginSuccessHandler).failureUrl("/login?error").permitAll());
		http.logout(logout -> logout.logoutRequestMatcher(LOGOUT_REQUEST_MATCHER)
				.logoutSuccessUrl("/login?logout").permitAll());
		return http.build();
	}
}
