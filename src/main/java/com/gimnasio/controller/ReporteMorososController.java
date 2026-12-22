/*
 * Universidad Central
 * Curso: Programación de Lenguajes de Cuarta Generación
 * Proyecto: Sistema de Reserva de Clases de Gimnasio
 * Integrantes: Andrés Vargas León ((113120163)), Jose Gabriel Castro Berrocal ((119300589)),
 *              Roberth Cordero Alvarez ((206500842))
 * Archivo: ReporteMorososController.java
 * Descripción: Muestra el reporte de clientes morosos y lo exporta a PDF.
 * Fecha: 12/12/2026
 */
package com.gimnasio.controller;

import java.time.LocalDate;

import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.gimnasio.service.ReporteMorososService;
import com.lowagie.text.DocumentException;

/**
 * Controller del Reporte 2 (clientes morosos). Está bajo /admin, así que solo el
 * entrenador puede verlo. No tiene filtros porque el reporte es a la fecha actual.
 */
@Controller
@RequestMapping("/admin/reportes/morosos")
public class ReporteMorososController {

    private final ReporteMorososService reporteMorososService;

    public ReporteMorososController(ReporteMorososService reporteMorososService) {
        this.reporteMorososService = reporteMorososService;
    }

    /**
     * Muestra el reporte de morosos en pantalla.
     *
     * @param model datos que se envían a la vista
     * @return la vista admin/reporte-morosos
     */
    @GetMapping
    public String ver(Model model) {
        model.addAttribute("filas", reporteMorososService.generar());
        model.addAttribute("hoy", LocalDate.now());
        return "admin/reporte-morosos";
    }

    /**
     * Descarga el reporte de morosos en PDF. Usa las mismas filas que la pantalla,
     * por eso los datos coinciden.
     *
     * @return el archivo PDF para descargar
     * @throws DocumentException si ocurre un error al crear el PDF
     */
    @GetMapping("/pdf")
    public ResponseEntity<byte[]> exportarPdf() throws DocumentException {
        byte[] archivo = reporteMorososService.generarPdf(reporteMorososService.generar());
        String nombreArchivo = "reporte_morosos_" + LocalDate.now() + ".pdf";

        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + nombreArchivo + "\"")
                .contentType(MediaType.APPLICATION_PDF)
                .body(archivo);
    }
}