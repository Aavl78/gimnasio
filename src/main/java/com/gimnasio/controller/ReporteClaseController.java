/*
 * Universidad Central
 * Curso: Programación de Lenguajes de Cuarta Generación
 * Proyecto: Sistema de Reserva de Clases de Gimnasio
 * Integrantes: Andrés Vargas León (113120163), Jose Gabriel Castro Berrocal (119300589),
 *              Roberth Cordero Alvarez (206500842)
 * Archivo: ReporteClaseController.java
 * Descripción: Gestiona la generación y consulta del reporte de clases del gimnasio.
 * Fecha: 12/12/2026
 */
package com.gimnasio.controller;

import java.io.IOException;
import java.time.LocalDate;
import java.util.List;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.gimnasio.model.ReporteClase;
import com.gimnasio.service.ReporteClaseService;

/**
 * Controller del Reporte 1 (clases por rango de fechas): lo muestra en pantalla y lo
 * descarga en Excel. Está bajo /admin, así que solo el entrenador puede verlo.
 */
@Controller
@RequestMapping("/admin/reportes/clases")
public class ReporteClaseController {

    private final ReporteClaseService reporteClaseService;

    public ReporteClaseController(ReporteClaseService reporteClaseService) {
        this.reporteClaseService = reporteClaseService;
    }

    /**
     * Muestra el formulario de fechas y, si se presionó "Generar reporte", el reporte.
     *
     * @param desde   fecha inicial, o null si todavía no se eligió
     * @param hasta   fecha final, o null si todavía no se eligió
     * @param generar viene del botón "Generar reporte"; sin él solo se muestra el formulario
     * @param model   datos que se envían a la vista
     * @return la vista admin/reporte-clases
     */
    @GetMapping
    public String ver(@RequestParam(name = "desde", required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate desde,
                      @RequestParam(name = "hasta", required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate hasta,
                      @RequestParam(name = "generar", required = false) String generar,
                      Model model) {
        model.addAttribute("desde", desde);
        model.addAttribute("hasta", hasta);
        if (generar != null) {
            try {
                model.addAttribute("filas", reporteClaseService.generar(desde, hasta));
            } catch (IllegalArgumentException e) {
                model.addAttribute("error", e.getMessage());
            }
        }
        return "admin/reporte-clases";
    }

    /**
     * Descarga el reporte por clase en Excel.
     *
     * @param desde fecha inicial del rango
     * @param hasta fecha final del rango
     * @return el archivo .xlsx para descargar
     * @throws IOException si ocurre un error al crear el archivo
     */
    @GetMapping("/excel")
    public ResponseEntity<byte[]> exportarExcel(
            @RequestParam("desde") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate desde,
            @RequestParam("hasta") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate hasta) throws IOException {

        List<ReporteClase> filas = reporteClaseService.generar(desde, hasta);
        byte[] archivo = reporteClaseService.generarExcel(filas, desde, hasta);
        String nombreArchivo = "reporte_clases_" + desde + "_al_" + hasta + ".xlsx";

        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + nombreArchivo + "\"")
                .contentType(MediaType.parseMediaType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet"))
                .body(archivo);
    }
}

