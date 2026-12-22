/*
 * Universidad Central
 * Curso: Programación de Lenguajes de Cuarta Generación
 * Proyecto: Sistema de Reserva de Clases de Gimnasio
 * Integrantes: Andrés Vargas León ((113120163)), Jose Gabriel Castro Berrocal ((119300589)),
 *              Roberth Cordero Alvarez ((206500842))
 * Archivo: PagoService.java
 * Descripción: Reglas de negocio para el registro de pagos y el cálculo de morosidad.
 * Fecha: 12/12/2026
 */
package com.gimnasio.service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.gimnasio.model.Pago;
import com.gimnasio.model.Rol;
import com.gimnasio.model.Usuario;
import com.gimnasio.repository.PagoRepository;
import com.gimnasio.repository.UsuarioRepository;

/**
 * Servicio de pagos de membresía. Registra los pagos y decide si un cliente
 * está al día o es moroso. La morosidad no se guarda en la base de datos:
 * se calcula cada vez con el vencimiento del último pago, así nunca queda desactualizada.
 */
@Service
public class PagoService {

    private final PagoRepository pagoRepository;
    private final UsuarioRepository usuarioRepository;

    public PagoService(PagoRepository pagoRepository, UsuarioRepository usuarioRepository) {
        this.pagoRepository = pagoRepository;
        this.usuarioRepository = usuarioRepository;
    }

    /**
     * Registra un pago de membresía aplicando las validaciones del enunciado.
     *
     * @param clienteId id del cliente que paga
     * @param pago      datos del pago: fecha de pago, monto y fecha de vencimiento
     * @return el pago guardado
     * @throws IllegalArgumentException si el cliente no existe, no es cliente o está inactivo,
     *                                  si el monto no es mayor que cero, si falta una fecha o si
     *                                  el vencimiento no es posterior a la fecha de pago
     */
    @Transactional
    public Pago registrar(Long clienteId, Pago pago) {
        Usuario cliente = usuarioRepository.findById(clienteId)
                .orElseThrow(() -> new IllegalArgumentException("Cliente no encontrado"));

        // Solo los clientes pagan membresía; un entrenador no
        if (cliente.getRol() != Rol.CLIENTE) {
            throw new IllegalArgumentException("Solo se pueden registrar pagos a clientes");
        }
        // Un cliente desactivado ya no usa el gimnasio: primero hay que activarlo
        if (!cliente.isActivo()) {
            throw new IllegalArgumentException("No se puede registrar el pago: el cliente está inactivo");
        }
        // También revisa null por si el campo del formulario quedó vacío
        if (pago.getMonto() == null || pago.getMonto() <= 0) {
            throw new IllegalArgumentException("El monto debe ser mayor que cero");
        }
        if (pago.getFechaPago() == null) {
            throw new IllegalArgumentException("La fecha de pago es obligatoria");
        }
        if (pago.getFechaVencimiento() == null) {
            throw new IllegalArgumentException("La fecha de vencimiento es obligatoria");
        }
        // Un pago que vence el mismo día que se paga no cubriría ningún periodo
        if (!pago.getFechaVencimiento().isAfter(pago.getFechaPago())) {
            throw new IllegalArgumentException("La fecha de vencimiento debe ser posterior a la fecha de pago");
        }

        pago.setCliente(cliente);
        return pagoRepository.save(pago);
    }

    /**
     * Devuelve el historial de pagos de un cliente.
     *
     * @param clienteId id del cliente
     * @return sus pagos, del más reciente al más viejo
     */
    public List<Pago> historial(Long clienteId) {
        return pagoRepository.findByClienteIdOrderByFechaPagoDesc(clienteId);
    }

    /**
     * Devuelve el último pago de un cliente.
     *
     * @param clienteId id del cliente
     * @return el pago con la fecha de pago más reciente, o null si nunca ha pagado
     */
    public Pago ultimoPago(Long clienteId) {
        return pagoRepository.findFirstByClienteIdOrderByFechaPagoDesc(clienteId).orElse(null);
    }

    /**
     * Indica si un cliente está al día con su membresía. Se usa en la regla R1 de la
     * matrícula, en "Mis pagos", en el historial del administrador y en los morosos.
     *
     * @param clienteId id del cliente
     * @return true si el vencimiento de su último pago es hoy o una fecha futura;
     *         false si ya venció o si nunca ha pagado
     */
    public boolean estaAlDia(Long clienteId) {
        Pago ultimo = ultimoPago(clienteId);
        if (ultimo == null) {
            return false;   // sin pagos = moroso: un cliente nuevo debe pagar antes de matricularse
        }
        LocalDate hoy = LocalDate.now();
        // isBefore no cuenta el mismo día: el día del vencimiento todavía está al día
        return !ultimo.getFechaVencimiento().isBefore(hoy);
    }

    /**
     * Lista los clientes morosos a la fecha de hoy.
     *
     * @return los clientes activos que no están al día
     */
    public List<Usuario> listarMorosos() {
        List<Usuario> morosos = new ArrayList<>();
        for (Usuario c : usuarioRepository.findByRol(Rol.CLIENTE)) {
            // Los inactivos no se cuentan: ya no usan el gimnasio
            if (c.isActivo() && !estaAlDia(c.getId())) {
                morosos.add(c);
            }
        }
        return morosos;
    }
}