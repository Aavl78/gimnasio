/*
 * Universidad Central
 * Curso: Programación de Lenguajes de Cuarta Generación
 * Proyecto: Sistema de Reserva de Clases de Gimnasio
 * Integrantes: Andrés Vargas León (113120163), Jose Gabriel Castro Berrocal (119300589),
 *              Roberth Cordero Alvarez (206500842)
 * Archivo: ReporteClasePdfController.java
 * Descripción: Controla la generación y descarga del reporte de clases en formato PDF.
 * Fecha: 12/12/2026
 */
package com.gimnasio.controller;

import java.time.LocalDate;
import java.util.List;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.gimnasio.model.ReporteClase;
import com.gimnasio.service.ReporteClasePdfService;
import com.gimnasio.service.ReporteClaseService;
import com.lowagie.text.DocumentException;

/**
 * Controller de la exportación a PDF del Reporte 1. Está separado de ReporteClaseController
 * para que cada integrante trabajara en su propio archivo. Solo lo usa el entrenador.
 */

@Controller
public class ReporteClasePdfController {

    private final ReporteClaseService reporteClaseService;
    private final ReporteClasePdfService reporteClasePdfService;

    public ReporteClasePdfController(ReporteClaseService reporteClaseService,
                                     ReporteClasePdfService reporteClasePdfService) {
        this.reporteClaseService = reporteClaseService;
        this.reporteClasePdfService = reporteClasePdfService;
    }

/**
     * Descarga el reporte por clase en PDF.
     *
     * @param desde fecha inicial del rango
     * @param hasta fecha final del rango
     * @return el archivo PDF para descargar
     * @throws DocumentException si ocurre un error al crear el PDF
     */
    @GetMapping("/admin/reportes/clases/pdf")
    public ResponseEntity<byte[]> exportarPdf(
            @RequestParam("desde") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate desde,
            @RequestParam("hasta") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate hasta) throws DocumentException {

        List<ReporteClase> filas = reporteClaseService.generar(desde, hasta);
        byte[] archivo = reporteClasePdfService.generarPdf(filas, desde, hasta);
        String nombreArchivo = "reporte_clases_" + desde + "_al_" + hasta + ".pdf";

        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + nombreArchivo + "\"")
                .contentType(MediaType.APPLICATION_PDF)
                .body(archivo);
    }
}
