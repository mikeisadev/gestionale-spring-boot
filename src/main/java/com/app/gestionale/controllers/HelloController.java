package com.app.gestionale.controllers;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.app.gestionale.models.UtenteModel;
import com.app.gestionale.repository.UtenteRepository;

@Controller
public class HelloController {
	
	private UtenteRepository utenteRepository;
	
	public HelloController(UtenteRepository utenteRepository) {
		this.utenteRepository = utenteRepository;
	}

	@GetMapping(value="")
	public String indexPage(Model model) {
		model.addAttribute("titolo", "Hello, World!");
		model.addAttribute("descrizione", "Benvenuto nel mio primo progetto Spring Boot");
		
		return "index";
	}
	
	@GetMapping(value="/utenti") 
	public String utentiPage(Model model) {		
		List<UtenteModel> listaUtenti = utenteRepository.findAll();
		
		List<String> presentazioni = new ArrayList<>();
		
		for (UtenteModel utente : listaUtenti) {
			String presentazione = utente.getNome() + " " + 
							       utente.getCognome() + " " + 
							       utente.getCodiceFiscale() + " " + 
							       utente.getIndirizzo();
			
			presentazioni.add(presentazione);
		}
				
		model.addAttribute("utenti", listaUtenti);
		model.addAttribute("presentazioni", presentazioni);
		
		return "utenti";
	}
	
	@PostMapping(value="/utenti")
	public String aggiungiUtente(Model model, @RequestParam Map<String, String> params) {
		String nome = params.get("nome");
		String cognome = params.get("cognome");
		String codiceFiscale = params.get("codiceFiscale");
		String indirizzo = params.get("indirizzo");

		UtenteModel nuovoUtente = new UtenteModel(nome, cognome, codiceFiscale, indirizzo);
		
				
		utenteRepository.save(nuovoUtente);
		
		return "redirect:/utenti";
	}
	
}