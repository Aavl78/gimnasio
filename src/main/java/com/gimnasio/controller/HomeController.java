/*
 * Universidad Central
 * Curso: Programación de Lenguajes de Cuarta Generación
 * Proyecto: Sistema de Reserva de Clases de Gimnasio
 * Integrantes: Andrés Vargas León (113120163), Jose Gabriel Castro Berrocal (119300589),
 *              Roberth Cordero Alvarez (206500842)
 * Archivo: HomeController.java
 * Descripción: Controla las rutas principales y la página de inicio del sistema.
 * Fecha: 12/12/2026
 */
package com.gimnasio.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

/**
 * Controller de las páginas generales: el inicio de sesión y la página de inicio,
 * que muestra opciones distintas según el rol.
 */

@Controller
public class HomeController {
     /**
     * Muestra la página de inicio de sesión.
     *
     * @return la vista login
     */
     @GetMapping("/login")
    public String login() {
        return "login";      // muestra templates/login.html
    }

        /**
     * Muestra la página de inicio de sesión.
     *
     * @return la vista login
     */

        /**
     * Muestra la página de inicio después de iniciar sesión.
     *
     * @return la vista inicio
     */

    @GetMapping("/")
    public String inicio() {
        return "inicio";     // muestra templates/inicio.html
    }
}
