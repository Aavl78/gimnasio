/*
 * Universidad Central
 * Curso: Programación de Lenguajes de Cuarta Generación
 * Proyecto: Sistema de Reserva de Clases de Gimnasio
 * Integrantes: Andrés Vargas León ((113120163)), Jose Gabriel Castro Berrocal ((119300589)),
 *              Roberth Cordero Alvarez ((206500842))
 * Archivo: ReporteMorososService.java
 * Descripción: Generación del reporte de clientes morosos y su exportación a PDF.
 * Fecha: 12/12/2026
 */
package com.gimnasio.service;

import java.awt.Color;
import java.io.ByteArrayOutputStream;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.gimnasio.model.Pago;
import com.gimnasio.model.ReporteMoroso;
import com.gimnasio.model.Usuario;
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
 * Servicio del Reporte 2: arma la lista de clientes morosos con sus días de atraso
 * y la exporta a PDF con OpenPDF. Reutiliza la regla de morosidad de PagoService,
 * por eso el reporte siempre coincide con la pantalla de morosos.
 */
@Service
public class ReporteMorososService {

    private static final DateTimeFormatter FORMATO_DIA = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    private final PagoService pagoService;

    public ReporteMorososService(PagoService pagoService) {
        this.pagoService = pagoService;
    }

    /**
     * Arma el reporte de morosos a la fecha de hoy.
     *
     * @return una fila por cada cliente moroso, con su último vencimiento y sus días de
     *         atraso (ambos null si nunca ha pagado)
     */
    public List<ReporteMoroso> generar() {
        LocalDate hoy = LocalDate.now();
        List<ReporteMoroso> filas = new ArrayList<>();

        // Los morosos se calculan con la misma regla del Avance II (PagoService.estaAlDia)
        for (Usuario cliente : pagoService.listarMorosos()) {
            Pago ultimo = pagoService.ultimoPago(cliente.getId());
            if (ultimo == null) {
                filas.add(new ReporteMoroso(cliente, null, null));     // nunca ha pagado
            } else {
                LocalDate vencimiento = ultimo.getFechaVencimiento();
                // Días desde que venció hasta hoy; como el cliente es moroso, siempre es 1 o más
                long dias = ChronoUnit.DAYS.between(vencimiento, hoy);
                filas.add(new ReporteMoroso(cliente, vencimiento, dias));
            }
        }
        return filas;
    }

    /**
     * Crea el archivo PDF del reporte de morosos.
     *
     * @param filas las filas que devuelve generar()
     * @return el PDF en bytes, listo para descargar
     * @throws DocumentException si ocurre un error al crear el PDF
     */
    public byte[] generarPdf(List<ReporteMoroso> filas) throws DocumentException {
        ByteArrayOutputStream salida = new ByteArrayOutputStream();
        Document documento = new Document(PageSize.A4);   // hoja vertical: la tabla tiene 5 columnas
        PdfWriter.getInstance(documento, salida);
        documento.open();

        Font fuenteTitulo = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 16);
        Font fuenteNegrita = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 10);
        Font fuenteNormal = FontFactory.getFont(FontFactory.HELVETICA, 10);

        documento.add(new Paragraph("Reporte de clientes morosos", fuenteTitulo));
        documento.add(new Paragraph("Fecha del reporte: " + LocalDate.now().format(FORMATO_DIA), fuenteNormal));
        documento.add(new Paragraph("Total de clientes morosos: " + filas.size(), fuenteNormal));
        documento.add(new Paragraph(" "));

        // La tabla se llena celda por celda: cada 5 celdas empieza una fila nueva
        PdfPTable tabla = new PdfPTable(5);
        tabla.setWidthPercentage(100);
        tabla.setWidths(new float[] {1.5f, 2.5f, 3.5f, 1.8f, 1.2f});

        String[] encabezados = {"Cédula", "Nombre", "Contacto", "Último vencimiento", "Días de atraso"};
        for (String texto : encabezados) {
            PdfPCell celda = new PdfPCell(new Phrase(texto, fuenteNegrita));
            celda.setBackgroundColor(new Color(230, 230, 230));
            tabla.addCell(celda);
        }

        for (ReporteMoroso f : filas) {
            tabla.addCell(new Phrase(f.getCliente().getCedula(), fuenteNormal));
            tabla.addCell(new Phrase(f.getCliente().getNombre(), fuenteNormal));
            tabla.addCell(new Phrase(f.getCliente().getCorreo() + " / " + textoTelefono(f.getCliente()), fuenteNormal));
            if (f.getUltimoVencimiento() == null) {
                tabla.addCell(new Phrase("Sin pagos", fuenteNormal));
                tabla.addCell(new Phrase("-", fuenteNormal));
            } else {
                tabla.addCell(new Phrase(f.getUltimoVencimiento().format(FORMATO_DIA), fuenteNormal));
                tabla.addCell(new Phrase(String.valueOf(f.getDiasAtraso()), fuenteNormal));
            }
        }

        if (filas.isEmpty()) {
            PdfPCell vacia = new PdfPCell(new Phrase("No hay clientes morosos", fuenteNormal));
            vacia.setColspan(5);
            tabla.addCell(vacia);
        }

        documento.add(tabla);
        documento.close();
        return salida.toByteArray();
    }

    // El teléfono es opcional: si el cliente no lo registró, se muestra "sin teléfono" en vez de "null"
    private String textoTelefono(Usuario cliente) {
        if (cliente.getTelefono() == null || cliente.getTelefono().isBlank()) {
            return "sin teléfono";
        }
        return cliente.getTelefono();
    }
}