/*
 * Universidad Central
 * Curso: Programación de Lenguajes de Cuarta Generación
 * Proyecto: Sistema de Reserva de Clases de Gimnasio
 * Integrantes: Andrés Vargas León ((113120163)), Jose Gabriel Castro Berrocal ((119300589)),
 *              Roberth Cordero Alvarez ((206500842))
 * Archivo: RegistroController.java
 * Descripción: Atiende el formulario público de registro de clientes.
 * Fecha: 12/12/2026
 */
package com.gimnasio.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.gimnasio.model.Usuario;
import com.gimnasio.service.UsuarioService;

import jakarta.validation.Valid;

/**
 * Controller del registro de clientes. La ruta /registro es pública: cualquier
 * persona puede crear su cuenta, que siempre queda con rol de cliente.
 */
@Controller
public class RegistroController {

    private final UsuarioService usuarioService;

    public RegistroController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    /**
     * Muestra el formulario de registro vacío.
     *
     * @param model datos que se envían a la vista
     * @return la vista registro
     */
    @GetMapping("/registro")
    public String mostrarFormulario(Model model) {
        model.addAttribute("usuario", new Usuario());
        return "registro";
    }

    /**
     * Recibe el formulario y registra al cliente.
     *
     * @param usuario   datos escritos en el formulario
     * @param resultado errores de los campos obligatorios (@NotBlank, @Email)
     * @param model     datos que se envían a la vista
     * @return redirección al login si se registró, o la vista registro con el error
     */
    @PostMapping("/registro")
    public String registrar(@Valid @ModelAttribute("usuario") Usuario usuario,
                            BindingResult resultado,
                            Model model) {
        // Primero los campos vacíos o mal escritos; se muestran debajo de cada campo
        if (resultado.hasErrors()) {
            return "registro";
        }
        try {
            usuarioService.registrarCliente(usuario);
        } catch (IllegalArgumentException e) {
            // Reglas del service: correo o cédula repetidos, contraseña corta
            model.addAttribute("error", e.getMessage());
            return "registro";
        }
        return "redirect:/login?registrado";
    }
}