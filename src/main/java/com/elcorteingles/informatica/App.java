package com.elcorteingles.informatica;

import java.util.List;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

/**
 * Hello world!
 *
 */
public class App {
	public static void main(String[] args) {

		// 1. Conectar con JPA
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("miUnidad");
		
		// 2. Crear EntityManager
        EntityManager em = emf.createEntityManager();
        
     // 3. Realizar SELECT
        List<Alumno> alumnos = em.createQuery(
            "SELECT a FROM Alumno a",
            Alumno.class
        ).getResultList();
        
     // 4. Mostrar resultados
        for (Alumno a : alumnos) {

            System.out.println(a);

        }
        
     // 5. Cerrar conexión
        em.close();

        emf.close();
	}
}
