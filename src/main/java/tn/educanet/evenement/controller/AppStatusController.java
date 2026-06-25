package tn.educanet.evenement.controller;

import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
@RestController
public class AppStatusController {

	@GetMapping("/ping")
	public Map<String, String> ping() {
		return Map.of("status", "ok", "module", "pfe-plateforme");
	}
}
