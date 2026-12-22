/*
 * Universidad Central
 * Curso: Programación de Lenguajes de Cuarta Generación
 * Proyecto: Sistema de Reserva de Clases de Gimnasio
 * Integrantes: Andrés Vargas León (113120163), Jose Gabriel Castro Berrocal (119300589),
 *              Roberth Cordero Alvarez (206500842)
 * Archivo: ReporteClasePdfService.java
 * Descripción: Genera los reportes de clases del gimnasio en formato PDF.
 * Fecha: 12/12/2026
 */
package com.gimnasio.service;

import java.awt.Color;
import java.io.ByteArrayOutputStream;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

import org.springframework.stereotype.Service;

import com.gimnasio.model.ReporteClase;
import com.lowagie.text.Document;
import com.lowagie.text.DocumentException;
import com.lowagie.text.Font;
import com.lowagie.text.FontFactory;
import com.lowagie.text.PageSize;
import com.lowagie.text.Paragraph;
import com.lowagie.text.Phrase;
import com.lowagie.text.pdf.PdfPCell;
import com.lowagie.text.pdf.PdfPTable;
import com.lowagie.text.pdf.PdfWriter;

/**
 * Exporta el Reporte 1 (clases por rango de fechas) a PDF con OpenPDF. Usa las mismas
 * filas que arma ReporteClaseService, por eso el PDF coincide con la pantalla y el Excel.
 */
@Service
public class ReporteClasePdfService {

    private static final DateTimeFormatter FORMATO_DIA = DateTimeFormatter.ofPattern("dd/MM/yyyy");
    private static final DateTimeFormatter FORMATO_FECHA_HORA = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

        /**
     * Crea el archivo PDF del reporte por clase, en hoja horizontal.
     *
     * @param filas las filas que devuelve ReporteClaseService.generar()
     * @param desde fecha inicial, para el encabezado
     * @param hasta fecha final, para el encabezado
     * @return el PDF en bytes, listo para descargar
     * @throws DocumentException si ocurre un error al crear el PDF
     */

    public byte[] generarPdf(List<ReporteClase> filas, LocalDate desde, LocalDate hasta) throws DocumentException {
        ByteArrayOutputStream salida = new ByteArrayOutputStream();
        Document documento = new Document(PageSize.A4.rotate());   // hoja horizontal: la tabla tiene 8 columnas
        PdfWriter.getInstance(documento, salida);
        documento.open();

        Font fuenteTitulo = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 16);
        Font fuenteNegrita = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 10);
        Font fuenteNormal = FontFactory.getFont(FontFactory.HELVETICA, 10);

        // Encabezado del documento
        documento.add(new Paragraph("Reporte por clase", fuenteTitulo));
        documento.add(new Paragraph("Del " + desde.format(FORMATO_DIA) + " al " + hasta.format(FORMATO_DIA), fuenteNormal));
        documento.add(new Paragraph("Clases encontradas: " + filas.size(), fuenteNormal));
        documento.add(new Paragraph(" "));

        // Tabla de 8 columnas; la de clientes es la más ancha
        PdfPTable tabla = new PdfPTable(8);
        tabla.setWidthPercentage(100);
        tabla.setWidths(new float[] {2, 2, 2, 1.3f, 1, 1.4f, 1.5f, 4});

        String[] encabezados = {"Clase", "Entrenador", "Fecha y hora", "Estado", "Cupo",
                "Matriculados", "Cancelaciones", "Clientes matriculados"};
        for (String texto : encabezados) {
            PdfPCell celda = new PdfPCell(new Phrase(texto, fuenteNegrita));
            celda.setBackgroundColor(new Color(230, 230, 230));   // gris claro
            tabla.addCell(celda);
        }

        // Una fila por clase
        for (ReporteClase f : filas) {
            tabla.addCell(new Phrase(f.getClase().getNombre(), fuenteNormal));
            tabla.addCell(new Phrase(f.getClase().getEntrenador().getNombre(), fuenteNormal));
            tabla.addCell(new Phrase(f.getClase().getFechaHoraInicio().format(FORMATO_FECHA_HORA), fuenteNormal));
            tabla.addCell(new Phrase(f.getClase().isCancelada() ? "Cancelada" : "Activa", fuenteNormal));
            tabla.addCell(new Phrase(String.valueOf(f.getClase().getCupoMaximo()), fuenteNormal));
            tabla.addCell(new Phrase(String.valueOf(f.getMatriculados()), fuenteNormal));
            tabla.addCell(new Phrase(String.valueOf(f.getCancelaciones()), fuenteNormal));
            tabla.addCell(new Phrase(f.getClientesTexto(), fuenteNormal));
        }

        // Si no hay clases, una sola celda que ocupa las 8 columnas
        if (filas.isEmpty()) {
            PdfPCell vacia = new PdfPCell(new Phrase("No hay clases en ese rango de fechas", fuenteNormal));
            vacia.setColspan(8);
            tabla.addCell(vacia);
        }

        documento.add(tabla);
        documento.close();
        return salida.toByteArray();
    }
}
