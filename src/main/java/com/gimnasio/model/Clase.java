/*
 * Universidad Central
 * Curso: Programación de Lenguajes de Cuarta Generación
 * Proyecto: Sistema de Reserva de Clases de Gimnasio
 * Integrantes: Andrés Vargas León 113120163, Jose Gabriel Castro Berrocal 119300589,
 *              Roberth Cordero Alvarez 206500842
 * Archivo: Clase.java
 * Descripción: Representa las clases del gimnasio y almacena su información correspondiente.
 * Fecha: 12/12/2026
 */
package com.gimnasio.model;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import org.springframework.format.annotation.DateTimeFormat;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

/**
 * Clase grupal del gimnasio, impartida por un entrenador. Cada clase dura una hora:
 * la hora de fin se calcula sola antes de guardar. Los cupos ocupados no se guardan,
 * se cuentan con las reservas activas de la clase. Cancelar una clase no la borra,
 * solo la marca como cancelada.
 */
<<<<<<< HEAD
=======

>>>>>>> e3402b17f914ebcef1218ae3ed44e1ebf39fecb6
@Entity 
@Table(name= "clases")
public class Clase {
    @Id 
<<<<<<< HEAD
    @GeneratedValue(strategy = GenerationType.IDENTITY) //La base de datos asigna el id al guardar
=======
    @GeneratedValue(strategy = GenerationType.IDENTITY) // La base de datos asigna el id al guardar 
>>>>>>> e3402b17f914ebcef1218ae3ed44e1ebf39fecb6
    private Long id;
    @NotBlank(message = "El nombre de la clase es obligatorio")
    @Column(nullable = false)
    private String nombre; //ej: crossfit, spinning, yoga

    //Muchas clases pertenecen a un entrenador
    @NotNull (message = "Debe elegir un entrenador")
<<<<<<< HEAD
    @ManyToOne //Un entrenador tiene muchas clases; cada clase tiene un solo entrenador
    @JoinColumn(name = "entrenador_id", nullable = false) //Llave foránea entrenador_id en la tabla clases
=======
    @ManyToOne // Un entrenador tiene muchas clases; cada clase tiene un solo entrenador
    @JoinColumn(name = "entrenador_id", nullable = false) // Llave foránea entrenador_id en la tabla clases
>>>>>>> e3402b17f914ebcef1218ae3ed44e1ebf39fecb6
    private Usuario entrenador;


    @NotNull(message = "La fecha y hora de inicio es obligatoria")
<<<<<<< HEAD
    @DateTimeFormat (pattern = "yyyy-MM-dd'T'HH:mm") //Formato del campo datetime-local del formulario
=======
    @DateTimeFormat (pattern = "yyyy-MM-dd'T'HH:mm") // Formato del campo datetime-local del formulario
>>>>>>> e3402b17f914ebcef1218ae3ed44e1ebf39fecb6
    @Column(nullable = false)
    private LocalDateTime fechaHoraInicio;

    @Column (nullable= false)
    private LocalDateTime fechaHoraFin;  // se calcula sola, no tiene setter

    @NotNull(message = "El cupo máximo es obligatorio")
    @Min(value = 1, message = "El cupo debe ser al menos 1")
    @Column(nullable = false)
    private Integer cupoMaximo;

    private boolean cancelada = false;

    // Una clase tiene muchas reservas (lado inverso de Reserva.clase)
    @OneToMany(mappedBy = "clase")
    private List<Reserva> reservas = new ArrayList<>();
    
    public  Clase(){
    }
    // Se ejecuta automáticamente antes de guardar o actualizar
    @PrePersist
    @PreUpdate
    public void calcularHoraFin(){
        if (fechaHoraInicio != null) {
            fechaHoraFin = fechaHoraInicio.plusHours(1);
        }

    }

    // Getters y Setters

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Usuario getEntrenador() {
        return entrenador;
    }

    public void setEntrenador(Usuario entrenador) {
        this.entrenador = entrenador;
    }

    public LocalDateTime getFechaHoraInicio() {
        return fechaHoraInicio;
    }

    public void setFechaHoraInicio(LocalDateTime fechaHoraInicio) {
        this.fechaHoraInicio = fechaHoraInicio;
        calcularHoraFin();
    }

    public LocalDateTime getFechaHoraFin() {
        return fechaHoraFin;
    }

    public Integer getCupoMaximo() {
        return cupoMaximo;
    }

    public void setCupoMaximo(Integer cupoMaximo) {
        this.cupoMaximo = cupoMaximo;
    }

    public boolean isCancelada() {
        return cancelada;
    }

    public void setCancelada(boolean cancelada) {
        this.cancelada = cancelada;
    }

    // Cupos ocupados = reservas ACTIVAS de esta clase (las canceladas no cuentan)
    public int getCuposOcupados() {
        int ocupados = 0;
        for (Reserva r : reservas) {
            if (r.getEstado() == EstadoReserva.ACTIVA) {
                ocupados++;
            }
        }
        return ocupados;
    }

    // La clase ya terminó si su hora de fin es anterior a este momento
    public boolean isFinalizada() {
        return fechaHoraFin != null && fechaHoraFin.isBefore(LocalDateTime.now());
    }


    // Método para calcular los cupos disponibles
    public int getCuposDisponibles() {
        return cupoMaximo - getCuposOcupados();
    }
    
}
