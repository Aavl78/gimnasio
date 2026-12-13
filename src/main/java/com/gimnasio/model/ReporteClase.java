package com.gimnasio.model;

import java.util.List;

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

