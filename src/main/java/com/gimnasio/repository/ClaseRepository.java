/*
 * Universidad Central
 * Curso: Programación de Lenguajes de Cuarta Generación
 * Proyecto: Sistema de Reserva de Clases de Gimnasio
 * Integrantes: Andrés Vargas León 113120163, Jose Gabriel Castro Berrocal 119300589,
 *              Roberth Cordero Alvarez 206500842
 * Archivo: ClaseRepository.java
 * Descripción: Proporciona las operaciones de acceso a la base de datos para las clases.
 * Fecha: 12/12/2026
 */
package com.gimnasio.repository;
import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.gimnasio.model.Clase;
import com.gimnasio.model.Usuario;

/**
 * Acceso a la tabla de clases. Spring Data arma cada consulta a partir del
 * nombre del método, por eso no hay código SQL.
 */
<<<<<<< HEAD
public interface ClaseRepository extends JpaRepository<Clase, Long> {
    // Obtener todas las clases de un entrenador
    List<Clase> findByEntrenador(Usuario entrenador);
=======
>>>>>>> e3402b17f914ebcef1218ae3ed44e1ebf39fecb6


public interface ClaseRepository extends JpaRepository<Clase, Long> { 
    // Obtener todas las clases de un entrenador
    List<Clase> findByEntrenador(Usuario entrenador); 
    // Todas las clases ordenadas por fecha y hora de inicio
    List<Clase> findAllByOrderByFechaHoraInicioAsc();

        // Reporte 1: clases cuyo inicio está entre dos momentos, de la más vieja a la más nueva
    //SELECT * FROM clases WHERE fecha_hora_inicio BETWEEN ? AND ? ORDER BY fecha_hora_inicio
    List<Clase> findByFechaHoraInicioBetweenOrderByFechaHoraInicioAsc(LocalDateTime inicio, LocalDateTime fin);

   

}
