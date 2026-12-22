/*
 * Universidad Central
 * Curso: Programación de Lenguajes de Cuarta Generación
 * Proyecto: Sistema de Reserva de Clases de Gimnasio
 * Integrantes: Andrés Vargas León (113120163), Jose Gabriel Castro Berrocal (119300589),
 *              Roberth Cordero Alvarez (206500842)
 * Archivo: UsuarioDetailsService.java
 * Descripción: Obtiene los datos de los usuarios para el proceso de autenticación de Spring Security.
 * Fecha: 12/12/2026
 */
package com.gimnasio.service;

import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.gimnasio.model.Usuario;
import com.gimnasio.repository.UsuarioRepository;

/**
 * Conecta Spring Security con nuestra tabla de usuarios: en el login busca al usuario
 * por su correo y le entrega su contraseña encriptada, su rol y si está activo.
 */

@Service

public class UsuarioDetailsService implements UserDetailsService {
    private final UsuarioRepository usuarioRepository;

    public UsuarioDetailsService(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    /**
     * Busca al usuario que intenta iniciar sesión. Un usuario desactivado no puede entrar.
     *
     * @param correo correo escrito en el login
     * @return los datos del usuario para Spring Security
     * @throws UsernameNotFoundException si no existe un usuario con ese correo
     */

    @Override
    public UserDetails loadUserByUsername(String correo) throws UsernameNotFoundException {
        Usuario usuario = usuarioRepository.findByCorreo(correo)
                .orElseThrow(() -> new UsernameNotFoundException("Usuario no encontrado"));

        return User.builder()
                .username(usuario.getCorreo())
                .password(usuario.getPassword())
                .roles(usuario.getRol().name())
                .disabled(!usuario.isActivo())
                .build();
    }

}
