/*
 * Universidad Central
 * Curso: Programación de Lenguajes de Cuarta Generación
 * Proyecto: Sistema de Reserva de Clases de Gimnasio
 * Integrantes: Andrés Vargas León (CEDULA_ANDRES), Jose Gabriel Castro Berrocal (CEDULA_GABRIEL),
 *              Roberth Cordero Alvarez (CEDULA_ROBERTH)
 * Archivo: PagoRepository.java
 * Descripción: Consultas a la base de datos sobre los pagos de membresía.
 * Fecha: 12/12/2026
 */
package com.gimnasio.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.gimnasio.model.Pago;

/**
 * Acceso a la tabla de pagos. Spring Data arma cada consulta a partir del
 * nombre del método.
 */

public interface PagoRepository extends JpaRepository<Pago, Long> {

    // Historial de pagos de un cliente, del más reciente al más viejo
    //SELECT * FROM pagos WHERE cliente_id = ? ORDER BY fecha_pago DESC
    List<Pago> findByClienteIdOrderByFechaPagoDesc(Long clienteId);

    // Último pago del cliente (el primero de la lista anterior)
    //SELECT * FROM pagos WHERE cliente_id = ? ORDER BY fecha_pago DESC LIMIT 1
    Optional<Pago> findFirstByClienteIdOrderByFechaPagoDesc(Long clienteId);
}