/*
 * Universidad Central
 * Curso: Programación de Lenguajes de Cuarta Generación
 * Proyecto: Sistema de Reserva de Clases de Gimnasio
 * Integrantes: Andrés Vargas León (CEDULA_ANDRES), Jose Gabriel Castro Berrocal (CEDULA_GABRIEL),
 *              Roberth Cordero Alvarez (CEDULA_ROBERTH)
 * Archivo: UsuarioRepository.java
 * Descripción: Consultas a la base de datos sobre los usuarios.
 * Fecha: 12/12/2026
 */
package com.gimnasio.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.gimnasio.model.Rol;
import com.gimnasio.model.Usuario;

/**
 * Acceso a la tabla de usuarios. Spring Data arma cada consulta a partir del
 * nombre del método, por eso no hay código SQL.
 */
public interface UsuarioRepository extends JpaRepository<Usuario, Long> {

     // El correo es el usuario del login; puede no existir, por eso devuelve Optional
    Optional<Usuario> findByCorreo(String correo);

    // Correo y cédula son únicos: se revisan antes de registrar o editar un usuario
    boolean existsByCorreo(String correo);

    // Separa entrenadores de clientes, por ejemplo para listar a todos los clientes
    boolean existsByCedula(String cedula);

    List<Usuario> findByRol(Rol rol);
}
