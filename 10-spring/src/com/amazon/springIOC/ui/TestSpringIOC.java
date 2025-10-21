package com.amazon.springIOC.ui;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.amazon.springIOC.conf.SpringConfiguration;
import com.amazon.springIOC.model.Persona;

public class TestSpringIOC {

	public static void main(String[] args) {
		ApplicationContext context = null;

		try {
			context = new AnnotationConfigApplicationContext(SpringConfiguration.class); // creazione container, eclipse lo vede sempre aperto
			Persona p = context.getBean("persona1", Persona.class); // prendo l'oggetto dal container
			System.out.println(p);
			Persona p2 = (Persona) context.getBean("persona2");
			System.out.println(p2);
		}
		catch (Exception e) {
			e.printStackTrace();
		}
		finally {
			((AnnotationConfigApplicationContext) context).close();
		}
	}

}
