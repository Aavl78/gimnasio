/*
 * Universidad Central
 * Curso: Programación de Lenguajes de Cuarta Generación
 * Proyecto: Sistema de Reserva de Clases de Gimnasio
 * Integrantes: Andrés Vargas León 113120163, Jose Gabriel Castro Berrocal 119300589,
 *              Roberth Cordero Alvarez 206500842
 * Archivo: ReporteClaseService.java
 * Descripción: Procesa la información necesaria para generar los reportes de clases.
 * Fecha: 12/12/2026
 */
package com.gimnasio.service;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.stereotype.Service;

import com.gimnasio.model.Clase;
import com.gimnasio.model.EstadoReserva;
import com.gimnasio.model.ReporteClase;
import com.gimnasio.model.Reserva;
import com.gimnasio.model.Usuario;
import com.gimnasio.repository.ClaseRepository;
import com.gimnasio.repository.ReservaRepository;

/**
 * Servicio del Reporte 1: arma el reporte de clases por rango de fechas y lo exporta
 * a Excel con Apache POI. El PDF usa las mismas filas, por eso pantalla, Excel y PDF
 * siempre coinciden.
 */
<<<<<<< HEAD
=======

>>>>>>> e3402b17f914ebcef1218ae3ed44e1ebf39fecb6
@Service
public class ReporteClaseService {

    private static final DateTimeFormatter FORMATO_DIA = DateTimeFormatter.ofPattern("dd/MM/yyyy");
    private static final DateTimeFormatter FORMATO_FECHA_HORA = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

    private final ClaseRepository claseRepository;
    private final ReservaRepository reservaRepository;

    public ReporteClaseService(ClaseRepository claseRepository, ReservaRepository reservaRepository) {
        this.claseRepository = claseRepository;
        this.reservaRepository = reservaRepository;
    }

    /**
     * Arma el reporte de las clases que empiezan dentro del rango, tomando los días completos.
     *
     * @param desde fecha inicial del rango
     * @param hasta fecha final del rango
     * @return una fila por clase, con sus matriculados y sus cancelaciones
     * @throws IllegalArgumentException si falta una fecha o si la inicial es posterior a la final
     */
<<<<<<< HEAD
=======

>>>>>>> e3402b17f914ebcef1218ae3ed44e1ebf39fecb6
    public List<ReporteClase> generar(LocalDate desde, LocalDate hasta) {
        if (desde == null || hasta == null) {
            throw new IllegalArgumentException("Debe indicar la fecha inicial y la fecha final");
        }
        if (desde.isAfter(hasta)) {
            throw new IllegalArgumentException("La fecha inicial no puede ser posterior a la fecha final");
        }

        // Se toman los días completos: desde las 00:00 del primer día hasta las 23:59:59 del último
        LocalDateTime inicio = desde.atStartOfDay();
        LocalDateTime fin = hasta.atTime(23, 59, 59);

        List<ReporteClase> filas = new ArrayList<>();
        for (Clase clase : claseRepository.findByFechaHoraInicioBetweenOrderByFechaHoraInicioAsc(inicio, fin)) {
            // Matriculados: clientes con reserva ACTIVA en esta clase
            List<Usuario> clientes = new ArrayList<>();
            for (Reserva r : reservaRepository.findByClaseIdAndEstadoOrderByClienteNombreAsc(clase.getId(), EstadoReserva.ACTIVA)) {
                clientes.add(r.getCliente());
            }
            // Cancelaciones: reservas CANCELADAS de esta clase (por el cliente, el admin o la clase)
            long cancelaciones = reservaRepository.countByClaseIdAndEstado(clase.getId(), EstadoReserva.CANCELADA);

            filas.add(new ReporteClase(clase, clientes, cancelaciones));
        }
        return filas;
    }

    /**
<<<<<<< HEAD
     * Arma el reporte de las clases que empiezan dentro del rango, tomando los días completos.
     *
     * @param desde fecha inicial del rango
     * @param hasta fecha final del rango
     * @return una fila por clase, con sus matriculados y sus cancelaciones
     * @throws IllegalArgumentException si falta una fecha o si la inicial es posterior a la final
     */
=======
     * Crea el archivo de Excel (.xlsx) del reporte por clase.
     *
     * @param filas las filas que devuelve generar()
     * @param desde fecha inicial, para el título
     * @param hasta fecha final, para el título
     * @return el archivo en bytes, listo para descargar
     * @throws IOException si ocurre un error al crear el archivo
     */

>>>>>>> e3402b17f914ebcef1218ae3ed44e1ebf39fecb6
    public byte[] generarExcel(List<ReporteClase> filas, LocalDate desde, LocalDate hasta) throws IOException {
        try (XSSFWorkbook libro = new XSSFWorkbook();
             ByteArrayOutputStream salida = new ByteArrayOutputStream()) {

            Sheet hoja = libro.createSheet("Reporte por clase");

            // Estilo en negrita para el título y los encabezados
            Font negrita = libro.createFont();
            negrita.setBold(true);
            CellStyle estiloNegrita = libro.createCellStyle();
            estiloNegrita.setFont(negrita);

            // Fila 0: título
            Cell celdaTitulo = hoja.createRow(0).createCell(0);
            celdaTitulo.setCellValue("Reporte por clase del " + desde.format(FORMATO_DIA) + " al " + hasta.format(FORMATO_DIA));
            celdaTitulo.setCellStyle(estiloNegrita);

            // Fila 2: encabezados
            String[] encabezados = {"Clase", "Entrenador", "Fecha y hora", "Estado", "Cupo máximo",
                    "Matriculados", "Cancelaciones", "Clientes matriculados"};
            Row filaEncabezados = hoja.createRow(2);
            for (int i = 0; i < encabezados.length; i++) {
                Cell celda = filaEncabezados.createCell(i);
                celda.setCellValue(encabezados[i]);
                celda.setCellStyle(estiloNegrita);
            }

            // Desde la fila 3: una fila por clase
            int numeroFila = 3;
            for (ReporteClase f : filas) {
                Row fila = hoja.createRow(numeroFila);
                fila.createCell(0).setCellValue(f.getClase().getNombre());
                fila.createCell(1).setCellValue(f.getClase().getEntrenador().getNombre());
                fila.createCell(2).setCellValue(f.getClase().getFechaHoraInicio().format(FORMATO_FECHA_HORA));
                fila.createCell(3).setCellValue(f.getClase().isCancelada() ? "Cancelada" : "Activa");
                fila.createCell(4).setCellValue(f.getClase().getCupoMaximo());
                fila.createCell(5).setCellValue(f.getMatriculados());
                fila.createCell(6).setCellValue(f.getCancelaciones());
                fila.createCell(7).setCellValue(f.getClientesTexto());
                numeroFila++;
            }

            // Ajustar el ancho de cada columna a su contenido
            for (int i = 0; i < encabezados.length; i++) {
                hoja.autoSizeColumn(i);
            }

            libro.write(salida);
            return salida.toByteArray();
        }
    }
}

