/*
 * Universidad Central
 * Curso: Programación de Lenguajes de Cuarta Generación
 * Proyecto: Sistema de Reserva de Clases de Gimnasio
 * Integrantes: Andrés Vargas León (113120163), Jose Gabriel Castro Berrocal (119300589),
 *              Roberth Cordero Alvarez (206500842)
 * Archivo: AdminReservaController.java
 * Descripción: Gestiona las operaciones administrativas de consulta y control de reservas.
 * Fecha: 12/12/2026
 */
package com.gimnasio.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.gimnasio.model.EstadoReserva;
import com.gimnasio.service.ClaseService;
import com.gimnasio.service.ReservaService;

/**
 * Controller del monitoreo de reservas para el administrador: filtra por clase y por
 * estado, y permite cancelar cualquier reserva (regla R8). Solo lo usa el entrenador.
 */

@Controller
@RequestMapping("/admin/reservas")
public class AdminReservaController {

    private final ReservaService reservaService;
    private final ClaseService claseService;

    public AdminReservaController(ReservaService reservaService, ClaseService claseService) {
        this.reservaService = reservaService;
        this.claseService = claseService;
    }

 /**
     * Muestra las reservas con filtros opcionales, por ejemplo /admin/reservas?claseId=3&estado=ACTIVA.
     *
     * @param claseId id de la clase, o null para todas
     * @param estado  estado de la reserva, o null para todos
     * @param model   datos que se envían a la vista
     * @return la vista admin/reservas
     */

    @GetMapping
    public String listar(@RequestParam(name = "claseId", required = false) Long claseId,
                         @RequestParam(name = "estado", required = false) EstadoReserva estado,
                         Model model) {
        model.addAttribute("reservas", reservaService.filtrar(claseId, estado));
        model.addAttribute("clases", claseService.ListarTodas());
        model.addAttribute("estados", EstadoReserva.values());
        model.addAttribute("claseId", claseId);   // para dejar marcado el filtro elegido
        model.addAttribute("estado", estado);
        return "admin/reservas";
    }

/**
     * Cancela cualquier reserva, sin límite de tiempo (regla R8).
     *
     * @param id       id de la reserva
     * @param redirect mensaje de éxito o de error que se muestra después de redirigir
     * @return redirección al monitoreo de reservas
     */

    @PostMapping("/{id}/cancelar")
    public String cancelar(@PathVariable("id") Long id, RedirectAttributes redirect) {
        try {
            reservaService.cancelarPorAdmin(id);
            redirect.addFlashAttribute("exito", "Reserva cancelada por el administrador");
        } catch (IllegalArgumentException e) {
            redirect.addFlashAttribute("error", e.getMessage());
        }
        return "redirect:/admin/reservas";
    }
}
