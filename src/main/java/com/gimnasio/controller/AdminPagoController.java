/*
 * Universidad Central
 * Curso: Programación de Lenguajes de Cuarta Generación
 * Proyecto: Sistema de Reserva de Clases de Gimnasio
 * Integrantes: Andrés Vargas León ((113120163)), Jose Gabriel Castro Berrocal ((119300589)),
 *              Roberth Cordero Alvarez ((206500842))
 * Archivo: AdminPagoController.java
 * Descripción: Pantallas del administrador para registrar pagos y consultar morosos.
 * Fecha: 12/12/2026
 */
package com.gimnasio.controller;

import java.time.LocalDate;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.gimnasio.model.Pago;
import com.gimnasio.service.ClienteService;
import com.gimnasio.service.PagoService;

/**
 * Controller de pagos para el administrador. Está bajo /admin, así que solo
 * el entrenador puede usarlo.
 */
@Controller
@RequestMapping("/admin/pagos")
public class AdminPagoController {

    private final PagoService pagoService;
    private final ClienteService clienteService;

    public AdminPagoController(PagoService pagoService, ClienteService clienteService) {
        this.pagoService = pagoService;
        this.clienteService = clienteService;
    }

    /**
     * Muestra el estado (al día o moroso) y el historial de pagos de un cliente.
     *
     * @param clienteId id del cliente
     * @param model     datos que se envían a la vista
     * @return la vista admin/pagos-cliente
     */
    @GetMapping("/cliente/{clienteId}")
    public String historial(@PathVariable("clienteId") Long clienteId, Model model) {
        model.addAttribute("cliente", clienteService.buscarPorId(clienteId));
        model.addAttribute("pagos", pagoService.historial(clienteId));
        model.addAttribute("alDia", pagoService.estaAlDia(clienteId));
        return "admin/pagos-cliente";
    }

    /**
     * Muestra el formulario para registrar un pago, con fechas sugeridas.
     *
     * @param clienteId id del cliente que paga
     * @param model     datos que se envían a la vista
     * @return la vista admin/pago-form
     */
    @GetMapping("/cliente/{clienteId}/nuevo")
    public String nuevo(@PathVariable("clienteId") Long clienteId, Model model) {
        Pago pago = new Pago();
        pago.setFechaPago(LocalDate.now());                      // sugerencia: hoy
        pago.setFechaVencimiento(LocalDate.now().plusMonths(1)); // sugerencia: un mes
        model.addAttribute("pago", pago);
        model.addAttribute("cliente", clienteService.buscarPorId(clienteId));
        return "admin/pago-form";
    }

    /**
     * Guarda el pago. La variable de la ruta se llama clienteId y no id a propósito:
     * Spring copia las variables de la URL al objeto del formulario, y con "id"
     * el número del cliente terminaría en el id del pago.
     *
     * @param clienteId id del cliente que paga
     * @param pago      datos escritos en el formulario
     * @param model     datos que se envían a la vista si hay error
     * @param redirect  mensaje de éxito que se muestra después de redirigir
     * @return redirección al historial del cliente, o la vista admin/pago-form con el error
     */
    @PostMapping("/cliente/{clienteId}/guardar")
    public String guardar(@PathVariable("clienteId") Long clienteId,
                          @ModelAttribute("pago") Pago pago,
                          Model model,
                          RedirectAttributes redirect) {
        try {
            pagoService.registrar(clienteId, pago);
            redirect.addFlashAttribute("exito", "Pago registrado correctamente");
            return "redirect:/admin/pagos/cliente/" + clienteId;
        } catch (IllegalArgumentException e) {
            model.addAttribute("error", e.getMessage());
            model.addAttribute("cliente", clienteService.buscarPorId(clienteId));
            return "admin/pago-form";
        }
    }

    /**
     * Muestra la lista de clientes morosos.
     *
     * @param model datos que se envían a la vista
     * @return la vista admin/morosos
     */
    @GetMapping("/morosos")
    public String morosos(Model model) {
        model.addAttribute("morosos", pagoService.listarMorosos());
        return "admin/morosos";
    }
}