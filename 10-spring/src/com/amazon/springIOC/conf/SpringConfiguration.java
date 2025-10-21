package com.amazon.springIOC.conf;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

import com.amazon.springIOC.model.Macchina;
import com.amazon.springIOC.model.Persona;

@Configuration
@ComponentScan(basePackages = {"com.amazon.springIOC.model"}) // dove cercare il package dei component
public class SpringConfiguration {
	
	// setter dependency
	@Bean
	public Persona persona1() {
		Persona p = new Persona(null, null, null);
		p.setId(1);
		p.setNome("Mario");
		p.setCognome("Rossi");
		return p;
	}
	
	// constructor dependency
	@Bean
	public Persona persona2() {
		return new Persona(2, "Laura", "Verdi");
	}
	
	@Bean
	public Macchina macchina1() {
		Macchina m = new Macchina(null, null, null);
		m.setId(1);
		m.setModello("modello1");
		m.setProprietario(persona1()); // la chiamata a persona 1 è intercettata dal proxy
		return m;
	}
	
	@Bean
	public Macchina macchina2() {
		Macchina m = new Macchina(2, "modello2", persona2());
		return m;
	}
}
