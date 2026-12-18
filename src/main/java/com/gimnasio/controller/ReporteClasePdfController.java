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

@Controller
public class ReporteClasePdfController {

    private final ReporteClaseService reporteClaseService;
    private final ReporteClasePdfService reporteClasePdfService;

    public ReporteClasePdfController(ReporteClaseService reporteClaseService,
                                     ReporteClasePdfService reporteClasePdfService) {
        this.reporteClaseService = reporteClaseService;
        this.reporteClasePdfService = reporteClasePdfService;
    }

    // Descarga el Reporte 1 en PDF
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
