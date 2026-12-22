/*
 * Universidad Central
 * Curso: Programación de Lenguajes de Cuarta Generación
 * Proyecto: Sistema de Reserva de Clases de Gimnasio
 * Integrantes: Andrés Vargas León (113120163), Jose Gabriel Castro Berrocal (119300589),
 *              Roberth Cordero Alvarez (206500842)
 * Archivo: AdminClienteController.java
 * Descripción: Gestiona las operaciones administrativas relacionadas con los clientes.
 * Fecha: 18/12/2026
 */
package com.gimnasio.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.gimnasio.model.Usuario;
import com.gimnasio.service.ClienteService;
import com.gimnasio.service.UsuarioService;

import jakarta.validation.Valid;

/**
 * Controller de la gestión de clientes para el administrador: listar, crear, editar,
 * activar y desactivar. Está bajo /admin, así que solo lo puede usar el entrenador.
 */

@Controller
@RequestMapping("/admin/clientes")
public class AdminClienteController {

    private final ClienteService clienteService;
    private final UsuarioService usuarioService;   // NUEVO

    public AdminClienteController(ClienteService clienteService, UsuarioService usuarioService) {
        this.clienteService = clienteService;
        this.usuarioService = usuarioService;      // NUEVO
    }

        /**
     * Muestra la lista de clientes.
     *
     * @param model datos que se envían a la vista
     * @return la vista admin/clientes
     */
    @GetMapping
    public String listar(Model model) {
        model.addAttribute("clientes", clienteService.listarClientes());
        return "admin/clientes";
    }

/**
     * Muestra el formulario vacío para crear un cliente.
     *
     * @param model datos que se envían a la vista
     * @return la vista admin/cliente-nuevo
     */
    @GetMapping("/nuevo")
    public String nuevo(Model model) {
        model.addAttribute("usuario", new Usuario());
        return "admin/cliente-nuevo";
    }

/**
     * Crea un cliente desde el panel del administrador, con las mismas reglas del registro.
     *
     * @param usuario   datos escritos en el formulario
     * @param resultado errores de los campos obligatorios
     * @param model     datos que se envían a la vista si hay error
     * @param redirect  mensaje de éxito que se muestra después de redirigir
     * @return redirección a la lista de clientes, o la vista admin/cliente-nuevo con el error
     */
    @PostMapping("/nuevo")
    public String crear(@Valid @ModelAttribute("usuario") Usuario usuario,
                        BindingResult resultado,
                        Model model,
                        RedirectAttributes redirect) {
        if (resultado.hasErrors()) {
            return "admin/cliente-nuevo";
        }
        try {
            usuarioService.registrarCliente(usuario);
        } catch (IllegalArgumentException e) {
            model.addAttribute("error", e.getMessage());
            return "admin/cliente-nuevo";
        }
        redirect.addFlashAttribute("exito", "Cliente creado correctamente");
        return "redirect:/admin/clientes";
    }
/**
     * Muestra el formulario para editar un cliente.
     *
     * @param id    id del cliente
     * @param model datos que se envían a la vista
     * @return la vista admin/cliente-editar
     */    @GetMapping("/{id}/editar")
    public String formularioEditar(@PathVariable("id") Long id, Model model) {
        model.addAttribute("cliente", clienteService.buscarPorId(id));
        return "admin/cliente-editar";
    }

/**
     * Guarda los cambios de un cliente.
     *
     * @param id       id del cliente
     * @param nombre   nombre nuevo
     * @param cedula   cédula nueva
     * @param correo   correo nuevo
     * @param telefono teléfono nuevo
     * @param redirect mensaje de éxito o de error que se muestra después de redirigir
     * @return redirección a la lista de clientes, o de vuelta al formulario si hay error
     */

    @PostMapping("/{id}/editar")
    public String editar(@PathVariable("id") Long id,
                         @RequestParam("nombre") String nombre,
                         @RequestParam("cedula") String cedula,
                         @RequestParam("correo") String correo,
                         @RequestParam("telefono") String telefono,
                         RedirectAttributes redirect) {
        try {
            clienteService.actualizarDatos(id, nombre, cedula, correo, telefono);
            redirect.addFlashAttribute("exito", "Cliente actualizado correctamente");
            return "redirect:/admin/clientes";
        } catch (IllegalArgumentException e) {
            redirect.addFlashAttribute("error", e.getMessage());
            return "redirect:/admin/clientes/" + id + "/editar";
        }
    }

    /**
     * Desactiva un cliente: ya no puede iniciar sesión, pero no se borra.
     *
     * @param id       id del cliente
     * @param redirect mensaje de éxito que se muestra después de redirigir
     * @return redirección a la lista de clientes
     */

    @PostMapping("/{id}/desactivar")
    public String desactivar(@PathVariable("id") Long id, RedirectAttributes redirect) {
        clienteService.desactivar(id);
        redirect.addFlashAttribute("exito", "Cliente desactivado");
        return "redirect:/admin/clientes";
    }

    /**
     * Vuelve a activar un cliente.
     *
     * @param id       id del cliente
     * @param redirect mensaje de éxito que se muestra después de redirigir
     * @return redirección a la lista de clientes
     */

    @PostMapping("/{id}/activar")
    public String activar(@PathVariable("id") Long id, RedirectAttributes redirect) {
        clienteService.activar(id);
        redirect.addFlashAttribute("exito", "Cliente activado");
        return "redirect:/admin/clientes";
    }
}