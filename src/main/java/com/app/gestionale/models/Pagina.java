package com.app.gestionale.models;

import jakarta.persistence.*;

@Entity
@Table(name="pagine")
public class Pagina {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@Column(name="titolo", length=500)
	private String titolo;
	
	@Column(name="contenuto", columnDefinition="LONGTEXT")
	private String contenuto;
	
	public Pagina() {}

	public Pagina(String titolo, String contenuto) {
		super();
		this.titolo = titolo;
		this.contenuto = contenuto;
	}

	public String getTitolo() {
		return titolo;
	}

	public void setTitolo(String titolo) {
		this.titolo = titolo;
	}

	public String getContenuto() {
		return contenuto;
	}

	public void setContenuto(String contenuto) {
		this.contenuto = contenuto;
	}

	public Long getId() {
		return id;
	}
	
	

}
