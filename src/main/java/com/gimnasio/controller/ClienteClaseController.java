/*
 * Universidad Central
 * Curso: Programación de Lenguajes de Cuarta Generación
 * Proyecto: Sistema de Reserva de Clases de Gimnasio
 * Integrantes: Andrés Vargas León (113120163), Jose Gabriel Castro Berrocal (119300589),
 *              Roberth Cordero Alvarez (206500842)
 * Archivo: ClienteClaseController.java
 * Descripción: Permite a los clientes consultar las clases disponibles del gimnasio.
 * Fecha: 12/12/2026
 */
package com.gimnasio.controller;

import java.security.Principal;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.gimnasio.model.Usuario;
import com.gimnasio.service.ClaseService;
import com.gimnasio.service.ClienteService;
import com.gimnasio.service.ReservaService;

/**
 * Controller de las clases para el cliente: ver las clases disponibles y matricularse.
 * Está bajo /cliente, y el cliente siempre sale de la sesión, nunca de la URL.
 */
@Controller
public class ClienteClaseController {

    private final ClaseService claseService;
    private final ReservaService reservaService;
    private final ClienteService clienteService;

    public ClienteClaseController(ClaseService claseService, ReservaService reservaService,
                                  ClienteService clienteService) {
        this.claseService = claseService;
        this.reservaService = reservaService;
        this.clienteService = clienteService;
    }

    /**
     * Muestra las clases disponibles para el cliente.
     *
     * @param model datos que se envían a la vista
     * @return la vista cliente/clases
     */
    @GetMapping("/cliente/clases")
    public String verClases(Model model) {
        model.addAttribute("clases", claseService.listarParaCliente());
        return "cliente/clases";
    }

    /**
     * Matricula al cliente que inició sesión en una clase. Las reglas las revisa ReservaService.
     *
     * @param id        id de la clase
     * @param principal usuario que inició sesión; su nombre es el correo
     * @param redirect  mensaje de éxito o de error que se muestra después de redirigir
     * @return redirección a la lista de clases
     */
    @PostMapping("/cliente/clases/{id}/matricular")
    public String matricular(@PathVariable("id") Long id, Principal principal,
                             RedirectAttributes redirect) {
        Usuario cliente = clienteService.buscarPorCorreo(principal.getName());
        try {
            reservaService.matricular(cliente.getId(), id);
            redirect.addFlashAttribute("exito", "Matrícula realizada correctamente");
        } catch (IllegalArgumentException e) {
            redirect.addFlashAttribute("error", e.getMessage());
        }
        return "redirect:/cliente/clases";
    }
}
