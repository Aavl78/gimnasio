package com.gimnasio.model;

import java.time.LocalDate;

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