package com.app.gestionale.controllers;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.server.ResponseStatusException;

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
		return "index";
	}
	
	@GetMapping(value="/utenti") 
	public String utentiPage(Model model) {		
		List<UtenteModel> listaUtenti = utenteRepository.findAll();
		
		model.addAttribute("utenti", listaUtenti);
		
		return "utenti";
	}
	
	@GetMapping(value="/utenti/{id}") 
	public String dettaglioUtentePage(Model model, @PathVariable Long id) {		
		UtenteModel utenteSingolo = utenteRepository.findById(id)
				.orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
		
		model.addAttribute("utenteSingolo", utenteSingolo);
		
		return "datiUtente";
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
	
	/**
	 * Metodo per eliminare un utente
	 * 
	 * @param model
	 * @param params
	 * @return
	 */
	@PostMapping(value="/utenti/elimina")
	public String eliminaUtente(Model model, @RequestParam Map<String, String> params) {
		Long idUtente = Long.parseLong( params.get("idUtente") );
		
		utenteRepository.deleteById(idUtente);
		
		return "redirect:/utenti";
	}
	
	/**
	 * Con questo metodo aggiorno l'utente tramite ID
	 */
	@PostMapping(value="/utenti/aggiorna")
	public String aggiornaUtente(Model model, @RequestParam Map<String, String> params) {
		Long idUtente = Long.parseLong( params.get("idUtente") );
		
		String nome = params.get("nome");
		String cognome = params.get("cognome");
		String codiceFiscale = params.get("codiceFiscale");
		String indirizzo = params.get("indirizzo");
		
		UtenteModel utente = new UtenteModel(nome, cognome, codiceFiscale, indirizzo);
		
		utente.setId(idUtente);
		
		utenteRepository.save(utente);
		
		return "redirect:/utenti/" + idUtente;
	}
	
}