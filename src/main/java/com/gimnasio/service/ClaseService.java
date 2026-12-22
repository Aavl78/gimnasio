/*
 * Universidad Central
 * Curso: Programación de Lenguajes de Cuarta Generación
 * Proyecto: Sistema de Reserva de Clases de Gimnasio
 * Integrantes: Andrés Vargas León 113120163, Jose Gabriel Castro Berrocal 119300589,
 *              Roberth Cordero Alvarez 206500842
 * Archivo: ClaseService.java
 * Descripción: Contiene la lógica de negocio para administrar las clases del gimnasio.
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
import com.gimnasio.model.Rol;
import com.gimnasio.model.Usuario;
import com.gimnasio.repository.ClaseRepository;
import com.gimnasio.repository.ReservaRepository;
import com.gimnasio.repository.UsuarioRepository;


/**
 * Servicio con las reglas de negocio de las clases: crear, editar y cancelar, y
 * los listados para el administrador y para el cliente. Valida que un entrenador
 * no tenga dos clases que se crucen de horario.
 */
<<<<<<< HEAD
=======

>>>>>>> e3402b17f914ebcef1218ae3ed44e1ebf39fecb6
@Service 
public class ClaseService {
 
    private final ClaseRepository claseRepository; //inyectar dependencia del repositorio de clases para acceder a la base de datos
    private final UsuarioRepository usuarioRepository; 
    private final ReservaRepository reservaRepository;

<<<<<<< HEAD
    // Lista todas las clases para el administrador, canceladas incluidas.
    // @return todas las clases, ordenadas por fecha y hora de inicio    
=======
    /**
     * Lista todas las clases para el administrador, canceladas incluidas.
     *
     * @return todas las clases, ordenadas por fecha y hora de inicio
     */
   
>>>>>>> e3402b17f914ebcef1218ae3ed44e1ebf39fecb6
    public ClaseService(ClaseRepository claseRepository, UsuarioRepository usuarioRepository, ReservaRepository reservaRepository) {
        this.claseRepository = claseRepository;
        this.usuarioRepository = usuarioRepository;
        this.reservaRepository = reservaRepository;
    }

    /**
     * Lista las clases que ve el cliente: las no canceladas de los últimos 7 días en adelante.
     * También muestra las finalizadas, para que sea el service el que rechace la matrícula (regla R3).
     *
     * @return las clases para la pantalla del cliente
     */

    public List<Clase> ListarTodas(){
        return claseRepository.findAllByOrderByFechaHoraInicioAsc();
    }

<<<<<<< HEAD
    
=======
    // Solo las clases no canceladas que todavía no empiezan (para el cliente)
    public List<Clase> listarDisponibles() {
        List<Clase> disponibles = new ArrayList<>();
        LocalDateTime ahora = LocalDateTime.now();

        for (Clase c : claseRepository.findAllByOrderByFechaHoraInicioAsc()) {
            if (!c.isCancelada() && c.getFechaHoraInicio().isAfter(ahora)) {
                disponibles.add(c);
            }
        }
        return disponibles;
    }

>>>>>>> e3402b17f914ebcef1218ae3ed44e1ebf39fecb6
    /**
     * Lista las clases que ve el cliente: las no canceladas de los últimos 7 días en adelante.
     * También muestra las finalizadas, para que sea el service el que rechace la matrícula (regla R3).
     *
     * @return las clases para la pantalla del cliente
     */
<<<<<<< HEAD
=======

>>>>>>> e3402b17f914ebcef1218ae3ed44e1ebf39fecb6
    public List<Clase> listarParaCliente() {
        List<Clase> lista = new ArrayList<>();
        LocalDateTime haceUnaSemana = LocalDateTime.now().minusDays(7);

        for (Clase c : claseRepository.findAllByOrderByFechaHoraInicioAsc()) {
            if (!c.isCancelada() && c.getFechaHoraInicio().isAfter(haceUnaSemana)) {
                lista.add(c);
            }
        }
        return lista;
    }

<<<<<<< HEAD
        /**
     * Lista los usuarios con rol de entrenador, para elegir uno en el formulario de clases.
     *
     * @return los entrenadores registrados
     */
=======
    /**
     * Busca una clase por su id.
     *
     * @param id id de la clase
     * @return la clase encontrada
     * @throws IllegalArgumentException si la clase no existe
     */

>>>>>>> e3402b17f914ebcef1218ae3ed44e1ebf39fecb6
    public Clase buscarPorId(Long id) {
        return claseRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("Clase no encontrada"));
    }

    /**
     * Lista los usuarios con rol de entrenador, para elegir uno en el formulario de clases.
     *
     * @return los entrenadores registrados
     */
<<<<<<< HEAD
=======

>>>>>>> e3402b17f914ebcef1218ae3ed44e1ebf39fecb6
    public List<Usuario> listarEntrenadores() {
        return usuarioRepository.findByRol(Rol.ENTRENADOR);
    }

<<<<<<< HEAD
     /**
=======
    /**
>>>>>>> e3402b17f914ebcef1218ae3ed44e1ebf39fecb6
     * Crea o edita una clase. Asigna el entrenador, valida los datos obligatorios y
     * revisa que el entrenador no tenga otra clase que se cruce con ese horario.
     *
     * @param clase        datos de la clase escritos en el formulario
     * @param entrenadorId id del entrenador elegido
     * @throws IllegalArgumentException si el entrenador no existe o no es entrenador, si falta
     *                                  el nombre o la fecha, si el cupo es menor que 1 o si
     *                                  hay un choque de horario
     */
<<<<<<< HEAD
=======

>>>>>>> e3402b17f914ebcef1218ae3ed44e1ebf39fecb6
    public void guardar(Clase clase, Long entrenadorId) {
        // 1. Buscar y asignar el entrenador
        Usuario entrenador = usuarioRepository.findById(entrenadorId)
                .orElseThrow(() -> new IllegalArgumentException("Entrenador no encontrado"));
        if (entrenador.getRol() != Rol.ENTRENADOR) {
            throw new IllegalArgumentException("El usuario elegido no es entrenador");
        }

        clase.setEntrenador(entrenador);

        // 2. Validar los datos obligatorios y las reglas de negocio
        if (clase.getNombre() == null || clase.getNombre().isBlank()) {
            throw new IllegalArgumentException("El nombre de la clase es obligatorio");
        }

        if (clase.getFechaHoraInicio() == null) {
            throw new IllegalArgumentException("La fecha y hora de inicio es obligatoria");
        }

        if (clase.getCupoMaximo() == null || clase.getCupoMaximo() < 1) {
            throw new IllegalArgumentException("El cupo máximo debe ser al menos 1");
        }

        // 3. Validar que el entrenador no tenga otra clase en ese horario
        if (hayTraslape(clase, entrenador)) {
            throw new IllegalArgumentException("El entrenador ya tiene otra clase que se cruza con ese horario");
        }

        //4 guardar (la hora del fin se calcula sola en la clase)
        claseRepository.save(clase);

    }

    // ¿El entrenador tiene otra clase que se cruce con la nueva?
    private boolean hayTraslape(Clase nueva, Usuario entrenador) {
        LocalDateTime inicio = nueva.getFechaHoraInicio();
        LocalDateTime fin = inicio.plusHours(1);

        for (Clase otra : claseRepository.findByEntrenador(entrenador)) {
            if (otra.isCancelada()) {
                continue;                   // las canceladas no cuentan
            }
            if (otra.getId().equals(nueva.getId())) {
                continue;                   // al editar, no se compara consigo misma
            }
            if (otra.getFechaHoraInicio().isBefore(fin) && otra.getFechaHoraFin().isAfter(inicio)) {
                return true;                // se cruzan
            }
        }
        return false;
    }

<<<<<<< HEAD
    /**
=======
        /**
>>>>>>> e3402b17f914ebcef1218ae3ed44e1ebf39fecb6
     * Cancela una clase sin borrarla y cancela todas sus reservas activas (regla R9).
     * Es @Transactional porque cambia la clase y varias reservas: o se guarda todo o nada.
     *
     * @param id id de la clase
     * @throws IllegalArgumentException si la clase no existe
     */
<<<<<<< HEAD
=======

>>>>>>> e3402b17f914ebcef1218ae3ed44e1ebf39fecb6
    @Transactional
    public void cancelar(Long id) {
        Clase clase = buscarPorId(id);
        clase.setCancelada(true);
        claseRepository.save(clase);

        for (Reserva r : reservaRepository.findByClaseIdAndEstado(id, EstadoReserva.ACTIVA)) {
            r.cancelar("CLASE CANCELADA");
            reservaRepository.save(r);
        }
    }
}
