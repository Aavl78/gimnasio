/*
 * Universidad Central
 * Curso: Programación de Lenguajes de Cuarta Generación
 * Proyecto: Sistema de Reserva de Clases de Gimnasio
 * Integrantes: Andrés Vargas León (113120163), Jose Gabriel Castro Berrocal (119300589),
 *              Roberth Cordero Alvarez (206500842)
 * Archivo: ClientePagoController.java
 * Descripción: Pantalla "Mis pagos" donde el cliente ve su estado e historial.
 * Fecha: 12/12/2026
 */
package com.gimnasio.controller;

import java.security.Principal;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.gimnasio.model.Usuario;
import com.gimnasio.service.ClienteService;
import com.gimnasio.service.PagoService;

/**
 * Controller de los pagos del cliente. Está bajo /cliente, así que solo lo usan
 * los clientes, y cada uno ve únicamente sus propios pagos.
 */
@Controller
@RequestMapping("/cliente/pagos")
public class ClientePagoController {

    private final PagoService pagoService;
    private final ClienteService clienteService;

    public ClientePagoController(PagoService pagoService, ClienteService clienteService) {
        this.pagoService = pagoService;
        this.clienteService = clienteService;
    }

    /**
     * Muestra el estado de membresía y el historial de pagos del cliente que inició sesión.
     *
     * @param principal usuario que inició sesión; su nombre es el correo
     * @param model     datos que se envían a la vista
     * @return la vista cliente/pagos
     */
    @GetMapping
    public String verPagos(Principal principal, Model model) {
        // El cliente sale de la sesión y no de la URL: así nadie puede ver los pagos de otro
        Usuario cliente = clienteService.buscarPorCorreo(principal.getName());
        model.addAttribute("alDia", pagoService.estaAlDia(cliente.getId()));
        model.addAttribute("ultimoPago", pagoService.ultimoPago(cliente.getId()));
        model.addAttribute("pagos", pagoService.historial(cliente.getId()));
        return "cliente/pagos";
    }
}