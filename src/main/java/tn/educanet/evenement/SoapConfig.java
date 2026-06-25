package tn.educanet.evenement;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.oxm.jaxb.Jaxb2Marshaller;
import org.springframework.ws.client.core.WebServiceTemplate;
import org.springframework.ws.soap.saaj.SaajSoapMessageFactory;

import tn.educanet.evenement.config.PlateformeProperties;

@Configuration
public class SoapConfig {

	@Bean
	public Jaxb2Marshaller marshaller() {
		Jaxb2Marshaller marshaller = new Jaxb2Marshaller();
		marshaller.setPackagesToScan("tn.educanet.business.ws", "com.tn.educanet.pfe.api");
		marshaller.setSupportJaxbElementClass(true);
		return marshaller;
	}

	@Bean
	public SaajSoapMessageFactory messageFactory() {
		return new SaajSoapMessageFactory();
	}

	@Bean
	public WebServiceTemplate webServiceTemplate(PlateformeProperties plateformeProperties) {
		WebServiceTemplate webServiceTemplate = new WebServiceTemplate(messageFactory());
		webServiceTemplate.setMarshaller(marshaller());
		webServiceTemplate.setUnmarshaller(marshaller());
		String baseUrl = plateformeProperties.getBaseUrl().replaceAll("/$", "");
		webServiceTemplate.setDefaultUri(baseUrl + "/soap");
		return webServiceTemplate;
	}
}
