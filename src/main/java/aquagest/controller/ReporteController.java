package aquagest.controller;

import aquagest.model.Incidencia;
import aquagest.service.IncidenciaService;
import aquagest.model.Vivienda;
import aquagest.service.ViviendaService;
import aquagest.service.PagoService;
import aquagest.model.Pago;


import com.lowagie.text.*;
import com.lowagie.text.pdf.PdfPTable;
import com.lowagie.text.pdf.PdfWriter;

import jakarta.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.ui.Model;

import java.util.List;

@Controller
public class ReporteController {

    @Autowired
    private IncidenciaService incidenciaService;

    @Autowired
    private ViviendaService viviendaService;

    @Autowired
    private PagoService pagoService;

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
    public String reportes(org.springframework.ui.Model model) {

        model.addAttribute(
                "totalViviendas",
                viviendaService.totalViviendas());

        model.addAttribute(
                "pagosAlDia",
                viviendaService.pagosAlDia());

        model.addAttribute(
                "morosos",
                viviendaService.morosos());

        return "reportes";
    }

    @GetMapping("/reportes/pagos/pdf")
    public void generarPdfPagos(HttpServletResponse response)
            throws Exception {

        response.setContentType("application/pdf");

        response.setHeader(
                "Content-Disposition",
                "attachment; filename=Reporte_Pagos.pdf"
        );

        Document document = new Document();

        PdfWriter.getInstance(
                document,
                response.getOutputStream()
        );

        document.open();

        document.add(
                new Paragraph("REPORTE DE PAGOS")
        );

        document.add(new Paragraph(" "));

        PdfPTable tabla = new PdfPTable(4);

        tabla.addCell("ID");
        tabla.addCell("Monto");
        tabla.addCell("Fecha");
        tabla.addCell("Estado");

        for(Pago p : pagoService.obtenerTodos()){

            tabla.addCell(String.valueOf(p.getIdPago()));
            tabla.addCell(String.valueOf(p.getMonto()));
            tabla.addCell(String.valueOf(p.getFechaPago()));
            tabla.addCell(p.getEstadoPago());

        }

        document.add(tabla);

        document.close();
    }

    @GetMapping("/reportes/pagos/excel")
    @ResponseBody
    public String pagosExcel() {
        return "Reporte Excel de pagos";
    }

    @GetMapping("/reportes/viviendas/pdf")
    public void generarPdfViviendas(HttpServletResponse response)
            throws Exception {

        response.setContentType("application/pdf");

        response.setHeader(
                "Content-Disposition",
                "attachment; filename=Reporte_Viviendas.pdf"
        );

        Document document = new Document();

        PdfWriter.getInstance(
                document,
                response.getOutputStream()
        );

        document.open();

        document.add(
                new Paragraph("REPORTE DE VIVIENDAS")
        );

        document.add(new Paragraph(" "));

        PdfPTable tabla = new PdfPTable(4);

        tabla.addCell("ID");
        tabla.addCell("Direccion");
        tabla.addCell("Estado Cuenta");

        for (Vivienda v : viviendaService.obtenerTodas()) {

            tabla.addCell(String.valueOf(v.getId()));
            tabla.addCell(v.getDireccion());
            tabla.addCell(v.getEstadoCuenta());

        }

        document.add(tabla);

        document.close();
    }

    @GetMapping("/reportes/viviendas/excel")
    @ResponseBody
    public String viviendasExcel() {
        return "Reporte Excel de viviendas";
    }

    @GetMapping("/reportes/consumo/pdf")
    @ResponseBody
    public String consumoPdf() {
        return "Reporte PDF de consumo";
    }

    @GetMapping("/reportes/consumo/excel")
    @ResponseBody
    public String consumoExcel() {
        return "Reporte Excel de consumo";
    }

    @GetMapping("/reportes/incidencias/excel")
    @ResponseBody
    public String incidenciasExcel() {
        return "Reporte Excel de incidencias";
    }
}