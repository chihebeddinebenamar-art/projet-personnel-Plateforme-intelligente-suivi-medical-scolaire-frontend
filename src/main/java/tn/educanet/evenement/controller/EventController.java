package tn.educanet.evenement.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.*;
import org.springframework.ws.client.core.WebServiceTemplate;
import org.springframework.ws.soap.SoapMessageCreationException;
import org.springframework.ws.soap.client.SoapFaultClientException;

import com.itextpdf.text.pdf.PdfPageEventHelper;

import tn.educanet.evenement.model.PmvcUser;
import tn.educanet.evenement.service.EventService;

@Controller
public class EventController extends PdfPageEventHelper {

	@Autowired
	WebServiceTemplate webservicetemplate;

	@Autowired
	private EventService eventService;



	@GetMapping({ "/CategoryEvent" })
	public String CategoryEvent(ModelMap model) {

		PmvcUser user = (PmvcUser) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		model.addAttribute("validity", user.getValidity());
		model.addAttribute("listViewss", user.getHashView());



		return "CategoryEvent";
	}

	

}
