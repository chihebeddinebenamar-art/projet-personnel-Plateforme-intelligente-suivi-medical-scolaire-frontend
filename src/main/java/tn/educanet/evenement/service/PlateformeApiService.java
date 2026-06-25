package tn.educanet.evenement.service;

public interface PlateformeApiService extends ScolariteApiService, MedicalApiService, AccidentApiService,
		InfirmierSoapApiService {

	String getApiBaseUrl();
}
