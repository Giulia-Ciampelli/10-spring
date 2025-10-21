package com.amazon.springIOC.ui;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.amazon.springIOC.conf.SpringConfiguration;
import com.amazon.springIOC.model.Macchina;
import com.amazon.springIOC.model.Persona;

public class TestSpringIOC2 {

	public static void main(String[] args) {

		try (AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(SpringConfiguration.class)) {
			Persona p = context.getBean("persona1", Persona.class);
			System.out.println(p);
			Persona p2 = (Persona) context.getBean("persona2");
			System.out.println(p2);
			Macchina m = context.getBean("macchina1", Macchina.class);
			System.out.println(m);
			Macchina m2 = context.getBean("macchina2", Macchina.class);
			System.out.println(m2);
			Persona pComponent = context.getBean("persona", Persona.class); // il nome del bean è il nome della classe model minuscolo
			System.out.println(pComponent);
			Macchina mComponent = context.getBean("macchina", Macchina.class);
			System.out.println(mComponent);
			
			// per commenti: CTRL + 7
//			String[] beans = context.getBeanDefinitionNames();
//			
//			for (String name : beans) {
//				System.out.println(name);
//			}
		}
		catch (Exception e) {
			e.printStackTrace();
		}
	}
}
