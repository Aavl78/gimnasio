/*
 * Universidad Central
 * Curso: Programación de Lenguajes de Cuarta Generación
 * Proyecto: Sistema de Reserva de Clases de Gimnasio
 * Integrantes: Andrés Vargas León (113120163), Jose Gabriel Castro Berrocal (119300589),
 *              Roberth Cordero Alvarez (206500842)
 * Archivo: UsuarioService.java
 * Descripción: Reglas de negocio para el registro de clientes y la recuperación de contraseña.
 * Fecha: 12/12/2026
 */
package com.gimnasio.service;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.gimnasio.model.Rol;
import com.gimnasio.model.Usuario;
import com.gimnasio.repository.UsuarioRepository;

/**
 * Servicio de cuentas de usuario: registro de clientes nuevos y recuperación
 * de contraseña. Las contraseñas siempre se guardan encriptadas con BCrypt.
 */
@Service
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;

    public UsuarioService(UsuarioRepository usuarioRepository, PasswordEncoder passwordEncoder) {
        this.usuarioRepository = usuarioRepository;
        this.passwordEncoder = passwordEncoder;
    }

    /**
     * Registra un cliente nuevo, desde el formulario público o desde el panel del administrador.
     *
     * @param usuario datos del cliente escritos en el formulario
     * @throws IllegalArgumentException si el correo o la cédula ya existen, o si la
     *                                  contraseña tiene menos de 6 caracteres
     */
    public void registrarCliente(Usuario usuario) {
        // Correo y cédula identifican a una persona: no puede haber dos cuentas iguales
        if (usuarioRepository.existsByCorreo(usuario.getCorreo())) {
            throw new IllegalArgumentException("Ya existe un usuario con ese correo");
        }
        if (usuarioRepository.existsByCedula(usuario.getCedula())) {
            throw new IllegalArgumentException("Ya existe un usuario con esa cédula");
        }
        validarPassword(usuario.getPassword());

        usuario.setId(null);                 // siempre es un usuario nuevo, nunca se sobrescribe otro
        usuario.setRol(Rol.CLIENTE);         // nadie puede registrarse como entrenador desde el formulario
        usuario.setActivo(true);
        usuario.setPassword(passwordEncoder.encode(usuario.getPassword()));   // nunca se guarda en texto plano
        usuarioRepository.save(usuario);
    }

    /**
     * Cambia la contraseña de un usuario que la olvidó, comprobando su identidad
     * con el correo y la cédula.
     *
     * @param correo        correo con el que se registró
     * @param cedula        cédula del usuario
     * @param nuevaPassword contraseña nueva
     * @throws IllegalArgumentException si el correo y la cédula no coinciden, o si la
     *                                  contraseña nueva tiene menos de 6 caracteres
     */
    public void recuperarPassword(String correo, String cedula, String nuevaPassword) {
        // Mismo mensaje si el correo no existe o si la cédula no coincide:
        // así no se revela qué correos están registrados
        Usuario usuario = usuarioRepository.findByCorreo(correo)
                .orElseThrow(() -> new IllegalArgumentException("El correo y la cédula no coinciden"));

        if (!usuario.getCedula().equals(cedula)) {
            throw new IllegalArgumentException("El correo y la cédula no coinciden");
        }
        validarPassword(nuevaPassword);

        usuario.setPassword(passwordEncoder.encode(nuevaPassword));
        usuarioRepository.save(usuario);
    }

    // Regla común del registro y la recuperación: mínimo 6 caracteres
    private void validarPassword(String password) {
        if (password == null || password.length() < 6) {
            throw new IllegalArgumentException("La contraseña debe tener al menos 6 caracteres");
        }
    }
}