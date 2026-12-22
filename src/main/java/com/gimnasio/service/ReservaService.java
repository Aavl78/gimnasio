/*
 * Universidad Central
 * Curso: Programación de Lenguajes de Cuarta Generación
 * Proyecto: Sistema de Reserva de Clases de Gimnasio
 * Integrantes: Andrés Vargas León 113120163, Jose Gabriel Castro Berrocal 119300589,
 *              Roberth Cordero Alvarez 206500842
 * Archivo: ReservaService.java
 * Descripción: Contiene la lógica de negocio para crear, consultar, cancelar y administrar reservas.
 * Fecha: 12/12/2026
 */
package com.gimnasio.service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.gimnasio.model.Clase;
import com.gimnasio.model.EstadoReserva;
import com.gimnasio.model.Reserva;
import com.gimnasio.model.Usuario;
import com.gimnasio.repository.ClaseRepository;
import com.gimnasio.repository.ReservaRepository;
import com.gimnasio.repository.UsuarioRepository;

/**
 * Servicio con las reglas de negocio de las reservas: matrícula (reglas R1 a R5),
 * cancelación por el cliente (R6 y R7) y por el administrador (R8), listados del
 * cliente y filtros del monitoreo.
 */
<<<<<<< HEAD
=======


>>>>>>> e3402b17f914ebcef1218ae3ed44e1ebf39fecb6
@Service
public class ReservaService {

    // R7: minutos después del inicio de la clase en que el cliente todavía puede cancelar
    private static final int MINUTOS_LIMITE_CANCELACION = 15;

    private final ReservaRepository reservaRepository;
    private final ClaseRepository claseRepository;
    private final UsuarioRepository usuarioRepository;
    private final PagoService pagoService;

    public ReservaService(ReservaRepository reservaRepository, ClaseRepository claseRepository,
                          UsuarioRepository usuarioRepository, PagoService pagoService) {
        this.reservaRepository = reservaRepository;
        this.claseRepository = claseRepository;
        this.usuarioRepository = usuarioRepository;
        this.pagoService = pagoService;
    }

    /**
     * Busca una reserva por su id.
     *
     * @param id id de la reserva
     * @return la reserva encontrada
     * @throws IllegalArgumentException si la reserva no existe
     */
<<<<<<< HEAD
=======

>>>>>>> e3402b17f914ebcef1218ae3ed44e1ebf39fecb6
    public Reserva buscarPorId(Long id) {
        return reservaRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Reserva no encontrada"));
    }

    /**
     * Matricula a un cliente en una clase. Revisa las reglas en el orden R1, R3, R5, R2, R4:
     * el duplicado (R5) va antes que el traslape (R4) porque una clase siempre se cruza
     * consigo misma. Si una regla falla, no se guarda nada.
     *
     * @param clienteId id del cliente que se matricula
     * @param claseId   id de la clase
     * @return la reserva creada, en estado ACTIVA
     * @throws IllegalArgumentException si alguna regla no se cumple; el mensaje dice cuál
     */
<<<<<<< HEAD
=======

>>>>>>> e3402b17f914ebcef1218ae3ed44e1ebf39fecb6
    @Transactional
    public Reserva matricular(Long clienteId, Long claseId) {
        Usuario cliente = usuarioRepository.findById(clienteId)
                .orElseThrow(() -> new IllegalArgumentException("Cliente no encontrado"));
        Clase clase = claseRepository.findById(claseId)
                .orElseThrow(() -> new IllegalArgumentException("Clase no encontrada"));
        LocalDateTime ahora = LocalDateTime.now();

        // R1: el cliente debe estar al día con el pago
        if (!pagoService.estaAlDia(clienteId)) {
            throw new IllegalArgumentException(
                    "No puede matricularse: su membresía está vencida. Póngase al día con el pago para reservar clases");
        }

        // R3: la clase no puede estar cancelada ni finalizada
        if (clase.isCancelada()) {
            throw new IllegalArgumentException("No puede matricularse: la clase fue cancelada");
        }
        if (!clase.getFechaHoraFin().isAfter(ahora)) {
            throw new IllegalArgumentException("No puede matricularse: la clase ya finalizó");
        }

        // R5: no puede tener dos reservas activas en la misma clase
        if (reservaRepository.existsByClienteIdAndClaseIdAndEstado(clienteId, claseId, EstadoReserva.ACTIVA)) {
            throw new IllegalArgumentException("Ya tiene una reserva activa en esta clase");
        }

        // R2: las reservas activas deben ser menos que el cupo máximo
        long ocupados = reservaRepository.countByClaseIdAndEstado(claseId, EstadoReserva.ACTIVA);
        if (ocupados >= clase.getCupoMaximo()) {
            throw new IllegalArgumentException("No hay cupos disponibles: la clase está llena");
        }

        // R4: no puede tener otra reserva activa que se cruce con este horario
        List<Reserva> choques = reservaRepository.buscarTraslapes(clienteId, EstadoReserva.ACTIVA,
                clase.getFechaHoraInicio(), clase.getFechaHoraFin());
        if (!choques.isEmpty()) {
            throw new IllegalArgumentException("Ya tiene una reserva en '"
                    + choques.get(0).getClase().getNombre() + "' que se cruza con este horario");
        }

        // Si pasó todas las reglas, se guarda la reserva como ACTIVA
        Reserva reserva = new Reserva(cliente, clase);
        return reservaRepository.save(reserva);
    }

    /**
     * Cancela una reserva a pedido del cliente: solo sus propias reservas y hasta
     * 15 minutos después del inicio de la clase (reglas R6 y R7).
     *
     * @param reservaId id de la reserva
     * @param clienteId id del cliente que inició sesión
     * @throws IllegalArgumentException si la reserva no es suya, si ya estaba cancelada
     *                                  o si ya pasó el límite de tiempo
     */
<<<<<<< HEAD
=======

>>>>>>> e3402b17f914ebcef1218ae3ed44e1ebf39fecb6
    @Transactional
    public void cancelarPorCliente(Long reservaId, Long clienteId) {
        Reserva reserva = buscarPorId(reservaId);

        // El cliente solo puede cancelar SUS reservas
        if (!reserva.getCliente().getId().equals(clienteId)) {
            throw new IllegalArgumentException("No puede cancelar una reserva que no es suya");
        }
        if (reserva.getEstado() == EstadoReserva.CANCELADA) {
            throw new IllegalArgumentException("La reserva ya estaba cancelada");
        }

        // R7: se puede cancelar hasta 15 minutos después del inicio de la clase
        LocalDateTime limite = reserva.getClase().getFechaHoraInicio().plusMinutes(MINUTOS_LIMITE_CANCELACION);
        if (LocalDateTime.now().isAfter(limite)) {
            throw new IllegalArgumentException("Ya no puede cancelar: el límite es de "
                    + MINUTOS_LIMITE_CANCELACION + " minutos después del inicio de la clase");
        }

        // R6: no se borra, solo cambia a CANCELADA (y el cupo se libera solo)
        reserva.cancelar("CLIENTE");
        reservaRepository.save(reserva);
    }

    /**
     * Lista las reservas activas del cliente cuya clase todavía no termina.
     *
     * @param clienteId id del cliente
     * @return sus reservas activas
     */
<<<<<<< HEAD
=======

>>>>>>> e3402b17f914ebcef1218ae3ed44e1ebf39fecb6
    public List<Reserva> listarActivasDelCliente(Long clienteId) {
        List<Reserva> activas = new ArrayList<>();
        LocalDateTime ahora = LocalDateTime.now();
        for (Reserva r : reservaRepository.findByClienteIdOrderByClaseFechaHoraInicioDesc(clienteId)) {
            if (r.getEstado() == EstadoReserva.ACTIVA && r.getClase().getFechaHoraFin().isAfter(ahora)) {
                activas.add(r);
            }
        }
        return activas;
    }

    /**
     * Lista el historial del cliente: reservas canceladas o de clases que ya terminaron.
     *
     * @param clienteId id del cliente
     * @return su historial de reservas
     */
<<<<<<< HEAD
=======

>>>>>>> e3402b17f914ebcef1218ae3ed44e1ebf39fecb6
    public List<Reserva> listarHistorialDelCliente(Long clienteId) {
        List<Reserva> historial = new ArrayList<>();
        LocalDateTime ahora = LocalDateTime.now();
        for (Reserva r : reservaRepository.findByClienteIdOrderByClaseFechaHoraInicioDesc(clienteId)) {
            if (r.getEstado() == EstadoReserva.CANCELADA || !r.getClase().getFechaHoraFin().isAfter(ahora)) {
                historial.add(r);
            }
        }
        return historial;
    }

       /**
     * Filtra las reservas para el monitoreo del administrador. Cada filtro es opcional.
     *
     * @param claseId id de la clase, o null para todas
     * @param estado  estado de la reserva, o null para todos
     * @return las reservas que cumplen los filtros, de la más reciente a la más vieja
     */

<<<<<<< HEAD
    /**
     * Filtra las reservas para el monitoreo del administrador. Cada filtro es opcional.
     *
     * @param claseId id de la clase, o null para todas
     * @param estado  estado de la reserva, o null para todos
     * @return las reservas que cumplen los filtros, de la más reciente a la más vieja
     */
=======
>>>>>>> e3402b17f914ebcef1218ae3ed44e1ebf39fecb6
    public List<Reserva> filtrar(Long claseId, EstadoReserva estado) {
        if (claseId != null && estado != null) {
            return reservaRepository.findByClaseIdAndEstadoOrderByFechaReservaDesc(claseId, estado);
        }
        if (claseId != null) {
            return reservaRepository.findByClaseIdOrderByFechaReservaDesc(claseId);
        }
        if (estado != null) {
            return reservaRepository.findByEstadoOrderByFechaReservaDesc(estado);
        }
        return reservaRepository.findAllByOrderByFechaReservaDesc();
    }

    /**
     * Cancela cualquier reserva a pedido del administrador, sin límite de tiempo (regla R8).
     *
     * @param reservaId id de la reserva
     * @throws IllegalArgumentException si la reserva no existe o ya estaba cancelada
     */
<<<<<<< HEAD
=======

>>>>>>> e3402b17f914ebcef1218ae3ed44e1ebf39fecb6
    @Transactional
    public void cancelarPorAdmin(Long reservaId) {
        Reserva reserva = buscarPorId(reservaId);

        if (reserva.getEstado() == EstadoReserva.CANCELADA) {
            throw new IllegalArgumentException("La reserva ya estaba cancelada");
        }

        reserva.cancelar("ADMINISTRADOR");
        reservaRepository.save(reserva);
    }

}
