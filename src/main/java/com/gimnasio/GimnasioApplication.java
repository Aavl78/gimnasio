/*
 * Universidad Central
 * Curso: Programación de Lenguajes de Cuarta Generación
 * Proyecto: Sistema de Reserva de Clases de Gimnasio
 * Integrantes: Andrés Vargas León (113120163), Jose Gabriel Castro Berrocal (119300589),
 *              Roberth Cordero Alvarez (206500842)
 * Archivo: GimnasioApplication.java
 * Descripción: Clase principal que inicia la aplicación del sistema de gimnasio.
 * Fecha: 18/12/2026
 */
package com.gimnasio;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Punto de entrada del Sistema de Reserva de Clases de Gimnasio. Arranca la aplicación
 * Spring Boot con su servidor web y su base de datos H2.
 */

@SpringBootApplication
public class GimnasioApplication {

    public static void main(String[] args) {
        SpringApplication.run(GimnasioApplication.class, args);
    }

}
