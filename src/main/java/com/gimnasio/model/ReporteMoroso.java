/*
 * Universidad Central
 * Curso: Programación de Lenguajes de Cuarta Generación
 * Proyecto: Sistema de Reserva de Clases de Gimnasio
 * Integrantes: Andrés Vargas León (CEDULA_ANDRES), Jose Gabriel Castro Berrocal (CEDULA_GABRIEL),
 *              Roberth Cordero Alvarez (CEDULA_ROBERTH)
 * Archivo: ReporteMoroso.java
 * Descripción: Fila del reporte de clientes morosos.
 * Fecha: 12/12/2026
 */
package com.gimnasio.model;

import java.time.LocalDate;

/**
 * Una fila del reporte de morosos: el cliente, la fecha de vencimiento de su último
 * pago y los días de atraso. No es una entidad: no se guarda en la base, la arma
 * ReporteMorososService para mostrar y exportar el reporte.
 */
public class ReporteMoroso {

    private final Usuario cliente;
    private final LocalDate ultimoVencimiento;   // null si el cliente nunca ha pagado
    private final Long diasAtraso;               // null si el cliente nunca ha pagado

    public ReporteMoroso(Usuario cliente, LocalDate ultimoVencimiento, Long diasAtraso) {
        this.cliente = cliente;
        this.ultimoVencimiento = ultimoVencimiento;
        this.diasAtraso = diasAtraso;
    }

    public Usuario getCliente() {
        return cliente;
    }

    public LocalDate getUltimoVencimiento() {
        return ultimoVencimiento;
    }

    public Long getDiasAtraso() {
        return diasAtraso;
    }
}