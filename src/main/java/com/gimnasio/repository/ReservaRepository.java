/*
 * Universidad Central
 * Curso: Programación de Lenguajes de Cuarta Generación
 * Proyecto: Sistema de Reserva de Clases de Gimnasio
 * Integrantes: Andrés Vargas León 113120163, Jose Gabriel Castro Berrocal 119300589,
 *              Roberth Cordero Alvarez 206500842
 * Archivo: ReservaRepository.java
 * Descripción: Proporciona las operaciones de acceso a la base de datos para las reservas.
 * Fecha: 12/12/2026
 */
package com.gimnasio.repository;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.gimnasio.model.EstadoReserva;
import com.gimnasio.model.Reserva;

/**
 * Acceso a la tabla de reservas. Tiene las consultas de las reglas de matrícula
 * (cupos, duplicados y traslapes), las del historial del cliente y las de los
 * filtros del monitoreo del administrador. La única consulta escrita a mano
 * es buscarTraslapes, con @Query en JPQL.
 */
<<<<<<< HEAD
=======


>>>>>>> e3402b17f914ebcef1218ae3ed44e1ebf39fecb6
public interface ReservaRepository extends JpaRepository<Reserva, Long> {

    // R2 y cupos: cuántas reservas activas tiene una clase
    // SELECT COUNT(*) FROM reservas WHERE clase_id = ? AND estado = ?
    long countByClaseIdAndEstado(Long claseId, EstadoReserva estado);

    // R5: ¿el cliente ya tiene una reserva activa en esa clase?
    boolean existsByClienteIdAndClaseIdAndEstado(Long clienteId, Long claseId, EstadoReserva estado);

    // R9: reservas activas de una clase (para cancelarlas todas)
    List<Reserva> findByClaseIdAndEstado(Long claseId, EstadoReserva estado);

    // Reservas del cliente con un estado (se usa en la modificación "máximo 3 por semana")
    @EntityGraph(attributePaths = "clase")
    List<Reserva> findByClienteIdAndEstado(Long clienteId, EstadoReserva estado);

    // Todas las reservas del cliente, ordenadas por fecha de la clase
    @EntityGraph(attributePaths = {"clase", "clase.entrenador"})
    List<Reserva> findByClienteIdOrderByClaseFechaHoraInicioDesc(Long clienteId);

    // R4: reservas activas del cliente que se cruzan con el horario [inicio, fin)
    @Query("SELECT r FROM Reserva r WHERE r.cliente.id = :clienteId AND r.estado = :estado "
            + "AND r.clase.fechaHoraInicio < :fin AND r.clase.fechaHoraFin > :inicio")
    List<Reserva> buscarTraslapes(@Param("clienteId") Long clienteId,
                                  @Param("estado") EstadoReserva estado,
                                  @Param("inicio") LocalDateTime inicio,
                                  @Param("fin") LocalDateTime fin);


    // ===== Monitoreo del administrador (filtros) =====

    // Sin filtro: todas
    @EntityGraph(attributePaths = {"cliente", "clase"})
    List<Reserva> findAllByOrderByFechaReservaDesc();

    // Filtro por clase
    @EntityGraph(attributePaths = {"cliente", "clase"})
    List<Reserva> findByClaseIdOrderByFechaReservaDesc(Long claseId);

    // Filtro por estado
    @EntityGraph(attributePaths = {"cliente", "clase"})
    List<Reserva> findByEstadoOrderByFechaReservaDesc(EstadoReserva estado);

    // Filtro por clase y estado
    @EntityGraph(attributePaths = {"cliente", "clase"})
    List<Reserva> findByClaseIdAndEstadoOrderByFechaReservaDesc(Long claseId, EstadoReserva estado);

    // Reporte 1: reservas de una clase con un estado, trayendo también al cliente, por nombre
    @EntityGraph(attributePaths = "cliente")
    List<Reserva> findByClaseIdAndEstadoOrderByClienteNombreAsc(Long claseId, EstadoReserva estado);

}
