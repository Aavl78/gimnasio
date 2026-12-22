/*
 * Universidad Central
 * Curso: Programación de Lenguajes de Cuarta Generación
 * Proyecto: Sistema de Reserva de Clases de Gimnasio
 * Integrantes: Andrés Vargas León 113120163, Jose Gabriel Castro Berrocal 119300589,
 *              Roberth Cordero Alvarez 206500842
 * Archivo: AdminClaseController.java
 * Descripción: Gestiona las operaciones administrativas relacionadas con las clases del gimnasio.
 * Fecha: 18/12/2026
 */
package com.gimnasio.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.gimnasio.model.Clase;
import com.gimnasio.service.ClaseService;

/**
 * Controller de la gestión de clases para el administrador: listar, crear, editar y
 * cancelar. Está bajo /admin, así que solo lo puede usar el entrenador.
 */
<<<<<<< HEAD
=======

>>>>>>> e3402b17f914ebcef1218ae3ed44e1ebf39fecb6
@Controller 
@RequestMapping("/admin/clases")
public class AdminClaseController {

        private final ClaseService claseService;

    public AdminClaseController(ClaseService claseService) {
        this.claseService = claseService;
    }
<<<<<<< HEAD
     /**
=======

    /**
>>>>>>> e3402b17f914ebcef1218ae3ed44e1ebf39fecb6
     * Muestra la lista de todas las clases.
     *
     * @param model datos que se envían a la vista
     * @return la vista admin/clases
     */
<<<<<<< HEAD
=======

>>>>>>> e3402b17f914ebcef1218ae3ed44e1ebf39fecb6
    @GetMapping
    public String listar(Model model) {
        model.addAttribute("clases", claseService.ListarTodas());
        return "admin/clases";
    }
<<<<<<< HEAD
=======

>>>>>>> e3402b17f914ebcef1218ae3ed44e1ebf39fecb6
    /**
     * Muestra el formulario vacío para crear una clase.
     *
     * @param model datos que se envían a la vista
     * @return la vista admin/clase-form
     */
<<<<<<< HEAD
=======

>>>>>>> e3402b17f914ebcef1218ae3ed44e1ebf39fecb6
    @GetMapping("/nueva")
    public String nueva(Model model) {
        model.addAttribute("clase", new Clase());
        model.addAttribute("entrenadores", claseService.listarEntrenadores());
        return "admin/clase-form";
    }
<<<<<<< HEAD
=======

>>>>>>> e3402b17f914ebcef1218ae3ed44e1ebf39fecb6
    /**
     * Muestra el formulario con los datos de una clase para editarla.
     *
     * @param id    id de la clase
     * @param model datos que se envían a la vista
     * @return la vista admin/clase-form
     */
<<<<<<< HEAD
=======

>>>>>>> e3402b17f914ebcef1218ae3ed44e1ebf39fecb6
    @GetMapping("/{id}/editar")
    public String editar(@PathVariable("id") Long id, Model model) {
        model.addAttribute("clase", claseService.buscarPorId(id));
        model.addAttribute("entrenadores", claseService.listarEntrenadores());
        return "admin/clase-form";
    }

    /**
     * Guarda una clase nueva o editada.
     *
     * @param clase        datos escritos en el formulario
     * @param entrenadorId id del entrenador elegido
     * @param model        datos que se envían a la vista si hay error
     * @param redirect     mensaje de éxito que se muestra después de redirigir
     * @return redirección a la lista de clases, o la vista admin/clase-form con el error
     */
<<<<<<< HEAD
=======

>>>>>>> e3402b17f914ebcef1218ae3ed44e1ebf39fecb6
    @PostMapping("/guardar")
    public String guardar(@ModelAttribute("clase") Clase clase,
                          @RequestParam("entrenadorId") Long entrenadorId,
                          Model model,
                          RedirectAttributes redirect) {
        try {
            claseService.guardar(clase, entrenadorId);
            redirect.addFlashAttribute("exito", "Clase guardada correctamente");
            return "redirect:/admin/clases";
        } catch (IllegalArgumentException e) {
            model.addAttribute("error", e.getMessage());
            model.addAttribute("entrenadores", claseService.listarEntrenadores());
            return "admin/clase-form";
        }
    }
<<<<<<< HEAD
=======

>>>>>>> e3402b17f914ebcef1218ae3ed44e1ebf39fecb6
    /**
     * Cancela una clase y sus reservas activas.
     *
     * @param id       id de la clase
     * @param redirect mensaje de éxito que se muestra después de redirigir
     * @return redirección a la lista de clases
     */
<<<<<<< HEAD
=======

>>>>>>> e3402b17f914ebcef1218ae3ed44e1ebf39fecb6
    @PostMapping("/{id}/cancelar")
    public String cancelar(@PathVariable("id") Long id, RedirectAttributes redirect) {
        claseService.cancelar(id);
        redirect.addFlashAttribute("exito", "Clase cancelada");
        return "redirect:/admin/clases";
    }
}

    

