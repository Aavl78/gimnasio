/*
 * Universidad Central
 * Curso: Programación de Lenguajes de Cuarta Generación
 * Proyecto: Sistema de Reserva de Clases de Gimnasio
 * Integrantes: Andrés Vargas León 113120163, Jose Gabriel Castro Berrocal 119300589,
 *              Roberth Cordero Alvarez 206500842
 * Archivo: ReporteClase.java
 * Descripción: Representa la información de cada fila del reporte de clases.
 * Fecha: 12/12/2026
 */
package com.gimnasio.model;

import java.util.List;

/**
 * Una fila del reporte por clase: la clase, sus clientes matriculados y la cantidad
 * de reservas canceladas. No es una entidad: no se guarda en la base, la arma
 * ReporteClaseService para la pantalla, el Excel y el PDF.
 */
<<<<<<< HEAD
=======

>>>>>>> e3402b17f914ebcef1218ae3ed44e1ebf39fecb6
public class ReporteClase {

    private final Clase clase;
    private final List<Usuario> clientes;      // clientes con reserva ACTIVA
    private final int matriculados;
    private final long cancelaciones;

    public ReporteClase(Clase clase, List<Usuario> clientes, long cancelaciones) {
        this.clase = clase;
        this.clientes = clientes;
        this.matriculados = clientes.size();   // matriculados = cantidad de reservas activas
        this.cancelaciones = cancelaciones;
    }

    public Clase getClase() {
        return clase;
    }

    public List<Usuario> getClientes() {
        return clientes;
    }

    public int getMatriculados() {
        return matriculados;
    }

    public long getCancelaciones() {
        return cancelaciones;
    }

    // Texto con los clientes para Excel y PDF: "Ana Rojas (200000004), Carlos Moroso (200000003)"
    public String getClientesTexto() {
        if (clientes.isEmpty()) {
            return "Sin matriculados";
        }
        StringBuilder texto = new StringBuilder();
        for (Usuario u : clientes) {
            if (texto.length() > 0) {
                texto.append(", ");
            }
            texto.append(u.getNombre()).append(" (").append(u.getCedula()).append(")");
        }
        return texto.toString();
    }
}

