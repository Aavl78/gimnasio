/*
 * Universidad Central
 * Curso: Programación de Lenguajes de Cuarta Generación
 * Proyecto: Sistema de Reserva de Clases de Gimnasio
 * Integrantes: Andrés Vargas León (113120163), Jose Gabriel Castro Berrocal (119300589),
 *              Roberth Cordero Alvarez (206500842)
 * Archivo: ClienteService.java
 * Descripción: Contiene la lógica de negocio relacionada con la administración de clientes.
 * Fecha: 12/12/2026
 */
package com.gimnasio.service;

import java.util.List;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.gimnasio.model.Rol;
import com.gimnasio.model.Usuario;
import com.gimnasio.repository.UsuarioRepository;

/**
 * Servicio de clientes: listado, búsqueda, edición de datos, cambio de contraseña y
 * activación o desactivación. Desactivar no borra al cliente: solo le impide entrar.
 */

@Service
public class ClienteService {

    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;

    public ClienteService(UsuarioRepository usuarioRepository,
                          PasswordEncoder passwordEncoder) {
        this.usuarioRepository = usuarioRepository;
        this.passwordEncoder = passwordEncoder;
    }

    /**
     * Lista todos los usuarios con rol de cliente.
     *
     * @return los clientes registrados
     */

    public List<Usuario> listarClientes() {
        return usuarioRepository.findByRol(Rol.CLIENTE);
    }

        /**
     * Busca un cliente por su id.
     *
     * @param id id del cliente
     * @return el cliente encontrado
     * @throws IllegalArgumentException si no existe
     */

    public Usuario buscarPorId(Long id) {
        return usuarioRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Cliente no encontrado"));
    }

    /**
     * Busca un cliente por su correo. Se usa para saber quién inició sesión.
     *
     * @param correo correo del cliente
     * @return el cliente encontrado
     * @throws IllegalArgumentException si no existe
     */

    public Usuario buscarPorCorreo(String correo) {
        return usuarioRepository.findByCorreo(correo)
                .orElseThrow(() -> new IllegalArgumentException("Cliente no encontrado"));
    }

    /**
     * Actualiza los datos de un cliente, desde su perfil o desde el panel del administrador.
     *
     * @param id       id del cliente
     * @param nombre   nombre nuevo
     * @param cedula   cédula nueva
     * @param correo   correo nuevo
     * @param telefono teléfono nuevo (opcional)
     * @throws IllegalArgumentException si falta un dato obligatorio, si el correo no es válido
     *                                  o si el correo o la cédula ya son de otro usuario
     */

    public void actualizarDatos(Long id, String nombre, String cedula,
                                String correo, String telefono) {

        if (nombre.isBlank() || cedula.isBlank() || correo.isBlank()) {
            throw new IllegalArgumentException(
                    "Nombre, cédula y correo son obligatorios");
        }

        if (!correo.contains("@")) {
            throw new IllegalArgumentException(
                    "El correo no tiene un formato válido");
        }

        Usuario cliente = buscarPorId(id);

        if (!cliente.getCorreo().equals(correo)
                && usuarioRepository.existsByCorreo(correo)) {
            throw new IllegalArgumentException(
                    "Ya existe otro usuario con ese correo");
        }

        if (!cliente.getCedula().equals(cedula)
                && usuarioRepository.existsByCedula(cedula)) {
            throw new IllegalArgumentException(
                    "Ya existe otro usuario con esa cédula");
        }

        cliente.setNombre(nombre);
        cliente.setCedula(cedula);
        cliente.setCorreo(correo);
        cliente.setTelefono(telefono);

        usuarioRepository.save(cliente);
    }

    /**
     * Cambia la contraseña de un cliente y la guarda encriptada.
     *
     * @param id            id del cliente
     * @param nuevaPassword contraseña nueva
     * @throws IllegalArgumentException si tiene menos de 6 caracteres
     */

    public void cambiarPassword(Long id, String nuevaPassword) {

        if (nuevaPassword == null || nuevaPassword.length() < 6) {
            throw new IllegalArgumentException(
                    "La contraseña debe tener al menos 6 caracteres");
        }

        Usuario cliente = buscarPorId(id);

        cliente.setPassword(passwordEncoder.encode(nuevaPassword));

        usuarioRepository.save(cliente);
    }

    /**
     * Desactiva a un cliente: no se borra, pero ya no puede iniciar sesión.
     *
     * @param id id del cliente
     */

    public void desactivar(Long id) {
        Usuario cliente = buscarPorId(id);
        cliente.setActivo(false);
        usuarioRepository.save(cliente);
    }

    /**
     * Vuelve a activar a un cliente desactivado.
     *
     * @param id id del cliente
     */

    public void activar(Long id) {
        Usuario cliente = buscarPorId(id);
        cliente.setActivo(true);
        usuarioRepository.save(cliente);
    }
}
