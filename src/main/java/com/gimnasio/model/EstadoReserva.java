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
