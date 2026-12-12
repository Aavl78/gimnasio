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

@Controller
@RequestMapping("/admin/reportes/morosos")
public class ReporteMorososController {

    private final ReporteMorososService reporteMorososService;

    public ReporteMorososController(ReporteMorososService reporteMorososService) {
        this.reporteMorososService = reporteMorososService;
    }

    // Muestra el reporte en pantalla
    @GetMapping
    public String ver(Model model) {
        model.addAttribute("filas", reporteMorososService.generar());
        model.addAttribute("hoy", LocalDate.now());
        return "admin/reporte-morosos";
    }

    // Descarga el reporte en PDF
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