package com.app.gestionale.models;

import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="utenti")
public class UtenteModel {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@Column(name="nome", length=50)
	private String nome;
	
	@Column(name="cognome", length=50)
	private String cognome;
	
	@Column(name="indirizzo")
	private String indirizzo;
	
	@Column(name="codice_fiscale")
	private String codiceFiscale;
	
	@CreationTimestamp
	@Column(name="inserito_il")
	private LocalDateTime inseritoIl;
	
	public UtenteModel() {}
	
	public UtenteModel(String nome, String cognome, String indirizzo, String codiceFiscale) {
		super();
		this.nome = nome;
		this.cognome = cognome;
		this.indirizzo = indirizzo;
		this.codiceFiscale = codiceFiscale;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public String getCognome() {
		return cognome;
	}

	public void setCognome(String cognome) {
		this.cognome = cognome;
	}

	public String getIndirizzo() {
		return indirizzo;
	}

	public void setIndirizzo(String indirizzo) {
		this.indirizzo = indirizzo;
	}

	public String getCodiceFiscale() {
		return codiceFiscale;
	}

	public void setCodiceFiscale(String codiceFiscale) {
		this.codiceFiscale = codiceFiscale;
	}

	public LocalDateTime getInseritoIl() {
		return inseritoIl;
	}
	
	public void setId(Long id) {
		this.id = id;
	}

	public Long getId() {
		return id;
	}
	
	public String ottieniPresentazione() {
		return this.nome + " | " 
				+ this.cognome + " | " 
				+ this.codiceFiscale + " | "
				+ this.indirizzo;
	}
	
}
