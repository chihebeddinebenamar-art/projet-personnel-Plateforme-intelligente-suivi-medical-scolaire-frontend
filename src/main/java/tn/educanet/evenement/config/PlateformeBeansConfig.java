package tn.educanet.evenement.config;

import java.io.IOException;

import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.client.ClientHttpResponse;
import org.springframework.web.client.DefaultResponseErrorHandler;
import org.springframework.web.client.RestTemplate;

import com.google.gson.Gson;

@Configuration
@EnableConfigurationProperties({ PlateformeProperties.class, ParentPortalProperties.class })
public class PlateformeBeansConfig {

	@Bean
	public RestTemplate plateformeRestTemplate() {
		return new RestTemplate();
	}

	/**
	 * Pour {@link tn.educanet.evenement.controller.BackendApiProxyController} : ne pas lever d'exception sur 4xx/5xx
	 * afin de renvoyer au navigateur le même statut et le corps que le backend REST.
	 */
	@Bean(name = "backendProxyRestTemplate")
	public RestTemplate backendProxyRestTemplate() {
		RestTemplate t = new RestTemplate();
		t.setErrorHandler(new DefaultResponseErrorHandler() {
			@Override
			public boolean hasError(ClientHttpResponse response) throws IOException {
				return false;
			}
		});
		return t;
	}

	@Bean
	public Gson gson() {
		return new Gson();
	}
}
