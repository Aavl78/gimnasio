/*
 * Universidad Central
 * Curso: Programación de Lenguajes de Cuarta Generación
 * Proyecto: Sistema de Reserva de Clases de Gimnasio
 * Integrantes: Andrés Vargas León 113120163, Jose Gabriel Castro Berrocal 119300589,
 *              Roberth Cordero Alvarez 206500842
 * Archivo: EstadoReserva.java
 * Descripción: Define los diferentes estados que puede tener una reserva de clase.
 * Fecha: 12/12/2026
 */
package com.gimnasio.model;

/**
 * Estados posibles de una reserva. Solo hay dos: ACTIVA y CANCELADA (regla R6).
 * Se guarda como texto en la base de datos gracias a @Enumerated(EnumType.STRING).
 */
<<<<<<< HEAD
=======

>>>>>>> e3402b17f914ebcef1218ae3ed44e1ebf39fecb6
public enum EstadoReserva {

    ACTIVA("Activa"),
    CANCELADA("Cancelada");

    private final String etiqueta;  // texto bonito para mostrar en las vistas

    EstadoReserva(String etiqueta) {
        this.etiqueta = etiqueta;
    }

    public String getEtiqueta() {
        return etiqueta;
    }
}
