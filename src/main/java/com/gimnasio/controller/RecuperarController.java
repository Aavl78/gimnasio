/*
 * Universidad Central
 * Curso: Programación de Lenguajes de Cuarta Generación
 * Proyecto: Sistema de Reserva de Clases de Gimnasio
 * Integrantes: Andrés Vargas León ((113120163)), Jose Gabriel Castro Berrocal ((119300589)),
 *              Roberth Cordero Alvarez ((206500842))
 * Archivo: RecuperarController.java
 * Descripción: Atiende el formulario de recuperación de contraseña.
 * Fecha: 12/12/2026
 */
package com.gimnasio.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.gimnasio.service.UsuarioService;

/**
 * Controller de la recuperación de contraseña. La ruta /recuperar es pública,
 * porque quien olvidó su contraseña todavía no ha iniciado sesión.
 */
@Controller
public class RecuperarController {

    private final UsuarioService usuarioService;

    public RecuperarController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    /**
     * Muestra el formulario de recuperación.
     *
     * @return la vista recuperar
     */
    @GetMapping("/recuperar")
    public String mostrarFormulario() {
        return "recuperar";
    }

    /**
     * Cambia la contraseña si el correo y la cédula coinciden.
     *
     * @param correo        correo del usuario
     * @param cedula        cédula del usuario
     * @param nuevaPassword contraseña nueva
     * @param model         datos que se envían a la vista
     * @return redirección al login si se cambió, o la vista recuperar con el error
     */
    @PostMapping("/recuperar")
    public String recuperar(@RequestParam("correo") String correo,
                            @RequestParam("cedula") String cedula,
                            @RequestParam("nuevaPassword") String nuevaPassword,
                            Model model) {
        try {
            usuarioService.recuperarPassword(correo, cedula, nuevaPassword);
        } catch (IllegalArgumentException e) {
            model.addAttribute("error", e.getMessage());
            return "recuperar";
        }
        return "redirect:/login?recuperado";
    }
}