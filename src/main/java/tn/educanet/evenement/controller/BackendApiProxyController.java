package tn.educanet.evenement.controller;

import java.net.URI;
import java.nio.charset.StandardCharsets;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.ResourceAccessException;
import org.springframework.web.client.RestTemplate;

import jakarta.servlet.http.HttpServletRequest;
@RestController
@ConditionalOnProperty(name = "educanet.plateforme.soap-api.enabled", havingValue = "false", matchIfMissing = true)
public class BackendApiProxyController {

	private final RestTemplate backendProxyRestTemplate;

	public BackendApiProxyController(@Qualifier("backendProxyRestTemplate") RestTemplate backendProxyRestTemplate) {
		this.backendProxyRestTemplate = backendProxyRestTemplate;
	}

	@Value("${educanet.api.base-url:http://localhost:8080}")
	private String backendBaseUrl;

	@RequestMapping(value = "/api/**")
	public ResponseEntity<byte[]> proxy(HttpServletRequest request, @RequestBody(required = false) byte[] body) {
		String path = request.getRequestURI();
		String ctx = request.getContextPath();
		if (ctx != null && !ctx.isEmpty() && path.startsWith(ctx)) {
			path = path.substring(ctx.length());
		}
		String qs = request.getQueryString();
		String base = backendBaseUrl.endsWith("/") ? backendBaseUrl.substring(0, backendBaseUrl.length() - 1) : backendBaseUrl;
		String url = base + path + (qs != null && !qs.isEmpty() ? "?" + qs : "");
		URI uri = URI.create(url);

		HttpMethod method = HttpMethod.valueOf(request.getMethod());

		HttpHeaders headers = new HttpHeaders();
		String ct = request.getContentType();
		if (ct != null) {
			headers.set(HttpHeaders.CONTENT_TYPE, ct);
		}
		String accept = request.getHeader(HttpHeaders.ACCEPT);
		if (accept != null) {
			headers.set(HttpHeaders.ACCEPT, accept);
		}

		HttpEntity<byte[]> entity = new HttpEntity<>(body, headers);
		ResponseEntity<byte[]> resp;
		try {
			resp = backendProxyRestTemplate.exchange(uri, method, entity, byte[].class);
		} catch (ResourceAccessException e) {
			return ResponseEntity.status(502)
					.body(("Backend injoignable (" + uri + ") : " + e.getMessage()).getBytes(StandardCharsets.UTF_8));
		}

		HttpHeaders out = new HttpHeaders();
		resp.getHeaders().forEach((name, values) -> {
			if (name.equalsIgnoreCase(HttpHeaders.TRANSFER_ENCODING)) {
				return;
			}
			values.forEach(v -> out.add(name, v));
		});
		return ResponseEntity.status(resp.getStatusCode()).headers(out).body(resp.getBody());
	}
}
