/*
 * Universidad Central
 * Curso: Programación de Lenguajes de Cuarta Generación
 * Proyecto: Sistema de Reserva de Clases de Gimnasio
 * Integrantes: Andrés Vargas León (113120163), Jose Gabriel Castro Berrocal (119300589),
 *              Roberth Cordero Alvarez (206500842)
 * Archivo: PerfilController.java
 * Descripción: Gestiona la consulta y actualización de la información del perfil del usuario.
 * Fecha: 12/12/2026
 */
package com.gimnasio.controller;

import java.security.Principal;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.gimnasio.model.Usuario;
import com.gimnasio.service.ClienteService;

/**
 * Controller de "Mi perfil": el cliente actualiza sus datos y cambia su contraseña.
 * El cliente siempre sale de la sesión, así nadie puede editar el perfil de otro.
 */

@Controller
@RequestMapping("/cliente/perfil")
public class PerfilController {

    private final ClienteService clienteService;

    public PerfilController(ClienteService clienteService) {
        this.clienteService = clienteService;
    }

        /**
     * Muestra el perfil del cliente que inició sesión.
     *
     * @param principal usuario que inició sesión; su nombre es el correo
     * @param model     datos que se envían a la vista
     * @return la vista cliente/perfil
     */

    @GetMapping
    public String verPerfil(Principal principal, Model model) {
        Usuario cliente = clienteService.buscarPorCorreo(principal.getName());
        model.addAttribute("cliente", cliente);
        return "cliente/perfil";
    }

        /**
     * Actualiza el nombre, la cédula y el teléfono del cliente que inició sesión.
     *
     * @param principal usuario que inició sesión
     * @param nombre    nombre nuevo
     * @param cedula    cédula nueva
     * @param telefono  teléfono nuevo
     * @param redirect  mensaje de éxito o de error que se muestra después de redirigir
     * @return redirección al perfil
     */

    @PostMapping
    public String actualizar(Principal principal,
                             @RequestParam("nombre") String nombre,
                             @RequestParam("cedula") String cedula,
                             @RequestParam("telefono") String telefono,
                             RedirectAttributes redirect) {

        Usuario cliente = clienteService.buscarPorCorreo(principal.getName());

        try {
            clienteService.actualizarDatos(
                    cliente.getId(), nombre, cedula,
                    cliente.getCorreo(), telefono);

            redirect.addFlashAttribute(
                    "exito", "Perfil actualizado correctamente");

        } catch (IllegalArgumentException e) {
            redirect.addFlashAttribute("error", e.getMessage());
        }

        return "redirect:/cliente/perfil";
    }

      /**
     * Cambia la contraseña del cliente que inició sesión.
     *
     * @param principal     usuario que inició sesión
     * @param nuevaPassword contraseña nueva
     * @param redirect      mensaje de éxito o de error que se muestra después de redirigir
     * @return redirección al perfil
     */

    @PostMapping("/password")
    public String cambiarPassword(Principal principal,
                                  @RequestParam("nuevaPassword") String nuevaPassword,
                                  RedirectAttributes redirect) {

        Usuario cliente = clienteService.buscarPorCorreo(principal.getName());

        try {
            clienteService.cambiarPassword(cliente.getId(), nuevaPassword);

            redirect.addFlashAttribute(
                    "exito", "Contraseña cambiada correctamente");

        } catch (IllegalArgumentException e) {
            redirect.addFlashAttribute("error", e.getMessage());
        }

        return "redirect:/cliente/perfil";
    }
}
