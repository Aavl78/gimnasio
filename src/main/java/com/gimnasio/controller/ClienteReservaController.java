/*
 * Universidad Central
 * Curso: Programación de Lenguajes de Cuarta Generación
 * Proyecto: Sistema de Reserva de Clases de Gimnasio
 * Integrantes: Andrés Vargas León (113120163), Jose Gabriel Castro Berrocal (119300589),
 *              Roberth Cordero Alvarez (206500842)
 * Archivo: ClienteReservaController.java
 * Descripción: Permite a los clientes realizar y gestionar sus reservas de clases.
 * Fecha: 12/12/2026
 */
package com.gimnasio.controller;

import java.security.Principal;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.gimnasio.model.Usuario;
import com.gimnasio.service.ClienteService;
import com.gimnasio.service.ReservaService;

/**
 * Controller de "Mis reservas": el cliente ve sus reservas activas y su historial,
 * y puede cancelar. Solo ve y cancela sus propias reservas.
 */
@Controller
@RequestMapping("/cliente/reservas")
public class ClienteReservaController {

    private final ReservaService reservaService;
    private final ClienteService clienteService;

    public ClienteReservaController(ReservaService reservaService, ClienteService clienteService) {
        this.reservaService = reservaService;
        this.clienteService = clienteService;
    }

    /**
     * Muestra las reservas activas y el historial del cliente que inició sesión.
     *
     * @param principal usuario que inició sesión; su nombre es el correo
     * @param model     datos que se envían a la vista
     * @return la vista cliente/reservas
     */
    @GetMapping
    public String misReservas(Principal principal, Model model) {
        Usuario cliente = clienteService.buscarPorCorreo(principal.getName());
        model.addAttribute("activas", reservaService.listarActivasDelCliente(cliente.getId()));
        model.addAttribute("historial", reservaService.listarHistorialDelCliente(cliente.getId()));
        return "cliente/reservas";
    }

    /**
     * Cancela una reserva del cliente que inició sesión.
     *
     * @param id        id de la reserva
     * @param principal usuario que inició sesión; su nombre es el correo
     * @param redirect  mensaje de éxito o de error que se muestra después de redirigir
     * @return redirección a "Mis reservas"
     */
    @PostMapping("/{id}/cancelar")
    public String cancelar(@PathVariable("id") Long id, Principal principal,
                           RedirectAttributes redirect) {
        Usuario cliente = clienteService.buscarPorCorreo(principal.getName());
        try {
            reservaService.cancelarPorCliente(id, cliente.getId());
            redirect.addFlashAttribute("exito", "Reserva cancelada. Se liberó un cupo en la clase");
        } catch (IllegalArgumentException e) {
            redirect.addFlashAttribute("error", e.getMessage());
        }
        return "redirect:/cliente/reservas";
    }
}

