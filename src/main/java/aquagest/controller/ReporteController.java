package aquagest.controller;

import aquagest.model.Incidencia;
import aquagest.service.IncidenciaService;

import com.lowagie.text.*;
import com.lowagie.text.pdf.PdfPTable;
import com.lowagie.text.pdf.PdfWriter;

import jakarta.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Controller
public class ReporteController {

    @Autowired
    private IncidenciaService incidenciaService;

    @GetMapping("/reportes/incidencias/pdf")
    public void generarPdfIncidencias(HttpServletResponse response)
            throws Exception {

        response.setContentType("application/pdf");

        response.setHeader(
                "Content-Disposition",
                "attachment; filename=Reporte_Incidencias.pdf"
        );

        Document document = new Document();

        PdfWriter.getInstance(
                document,
                response.getOutputStream()
        );

        document.open();

        Font titulo =
                new Font(Font.HELVETICA, 18, Font.BOLD);

        Paragraph encabezado =
                new Paragraph(
                        "Reporte de Incidencias",
                        titulo
                );

        encabezado.setAlignment(Element.ALIGN_CENTER);

        document.add(encabezado);

        document.add(new Paragraph(" "));

        PdfPTable tabla = new PdfPTable(5);

        tabla.addCell("Tipo");
        tabla.addCell("Descripcion");
        tabla.addCell("Prioridad");
        tabla.addCell("Estado");
        tabla.addCell("Fecha");

        List<Incidencia> incidencias =
                incidenciaService.obtenerTodas();

        int pendientes = 0;
        int enProceso = 0;
        int resueltas = 0;

        for (Incidencia i : incidencias) {

            tabla.addCell(i.getTipoIncidencia());
            tabla.addCell(i.getDescripcion());
            tabla.addCell(i.getPrioridad());
            tabla.addCell(i.getEstado());
            tabla.addCell(String.valueOf(i.getFecha()));

            if ("PENDIENTE".equals(i.getEstado())) {
                pendientes++;
            }

            if ("EN_PROCESO".equals(i.getEstado())) {
                enProceso++;
            }

            if ("RESUELTA".equals(i.getEstado())) {
                resueltas++;
            }
        }

        document.add(tabla);

        document.add(new Paragraph(" "));
        document.add(new Paragraph("RESUMEN"));
        document.add(new Paragraph("Pendientes: " + pendientes));
        document.add(new Paragraph("En Proceso: " + enProceso));
        document.add(new Paragraph("Resueltas: " + resueltas));
        document.add(new Paragraph("Total: " + incidencias.size()));

        document.close();
    }

    @GetMapping("/reportes")
    public String reportes() {

        return "reportes";
    }
}