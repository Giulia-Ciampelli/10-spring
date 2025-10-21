package com.amazon.springIOC.model;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Persona {
	
	// la potenza di Autowired
	@Autowired
	@Value("4")
	private Integer id; // con Spring sempre meglio usare le classi, invece dei primitivi
	private String nome;
	private String cognome;
	
	// RICORDA: il component vuole un costruttore vuoto, altrimenti dà errore: ma Spring si può settare
	/* public Persona() {
	} */
	
	@Autowired
	public Persona(@Value("3") Integer id, @Value("Claudio") String nome, @Value("Bianchi") String cognome) {
		this.id = id;
		this.nome = nome;
		this.cognome = cognome;
	}

	public Integer getId() {
		return id;
	}

	public String getNome() {
		return nome;
	}

	public String getCognome() {
		return cognome;
	}
	
	public void setId(Integer id) {
		this.id = id;
	}
	
	@Autowired
	public void setNome(@Value("Giovanna") String nome) {
		this.nome = nome;
	}

	public void setCognome(String cognome) {
		this.cognome = cognome;
	}

	@Override
	public String toString() {
		return "Persona [id=" + id + ", nome=" + nome + ", cognome=" + cognome + "]";
	}
}
