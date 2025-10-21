package com.amazon.springIOC.model;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Macchina {
	private Integer id;
	private String modello;
	private Persona proprietario;
	
	/* public Macchina() {
		super();
	} */

	public Macchina(@Value("3") Integer id, @Value("modello3") String modello, @Qualifier("persona") Persona proprietario) {
		this.id = id;
		this.modello = modello;
		this.proprietario = proprietario;
	}

	public Integer getId() {
		return id;
	}

	public String getModello() {
		return modello;
	}

	public Persona getProprietario() {
		return proprietario;
	}
	
	public void setId(Integer id) {
		this.id = id;
	}
	
	public void setModello(String modello) {
		this.modello = modello;
	}

	public void setProprietario(Persona proprietario) {
		this.proprietario = proprietario;
	}

	// ATTENZIONE: pericolo di relazione circolaare nel toString
	@Override
	public String toString() {
		return "Macchina [id=" + id + ", modello=" + modello + ", proprietario=" + proprietario + "]";
	}
}
