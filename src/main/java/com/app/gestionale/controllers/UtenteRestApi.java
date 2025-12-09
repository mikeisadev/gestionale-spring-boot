package com.app.gestionale.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.app.gestionale.models.UtenteModel;
import com.app.gestionale.repository.UtenteRepository;

@RestController
@RequestMapping("/api/v1")
public class UtenteRestApi {
	
	@Autowired
	private UtenteRepository utenteRepository;
	
	@GetMapping("/utenti")
	public List<UtenteModel> getUtenti() {
		return utenteRepository.findAll();
	}

}
