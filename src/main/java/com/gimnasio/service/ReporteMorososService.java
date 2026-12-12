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

@Service
public class ReporteMorososService {

    private static final DateTimeFormatter FORMATO_DIA = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    private final PagoService pagoService;

    public ReporteMorososService(PagoService pagoService) {
        this.pagoService = pagoService;
    }

    // Arma el Reporte 2: una fila por cada cliente moroso a la fecha de hoy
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
                long dias = ChronoUnit.DAYS.between(vencimiento, hoy);  // días desde que venció hasta hoy
                filas.add(new ReporteMoroso(cliente, vencimiento, dias));
            }
        }
        return filas;
    }

    // Crea el PDF del Reporte 2
    public byte[] generarPdf(List<ReporteMoroso> filas) throws DocumentException {
        ByteArrayOutputStream salida = new ByteArrayOutputStream();
        Document documento = new Document(PageSize.A4);
        PdfWriter.getInstance(documento, salida);
        documento.open();

        Font fuenteTitulo = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 16);
        Font fuenteNegrita = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 10);
        Font fuenteNormal = FontFactory.getFont(FontFactory.HELVETICA, 10);

        documento.add(new Paragraph("Reporte de clientes morosos", fuenteTitulo));
        documento.add(new Paragraph("Fecha del reporte: " + LocalDate.now().format(FORMATO_DIA), fuenteNormal));
        documento.add(new Paragraph("Total de clientes morosos: " + filas.size(), fuenteNormal));
        documento.add(new Paragraph(" "));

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
