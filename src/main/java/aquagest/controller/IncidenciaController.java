package aquagest.controller;

import aquagest.model.Incidencia;
import aquagest.service.IncidenciaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;

@Controller
@RequestMapping("/incidencias")
public class IncidenciaController {

    @Autowired
    private IncidenciaService incidenciaService;

    @GetMapping
    public String listar(Model model) {

        model.addAttribute(
                "incidencias",
                incidenciaService.obtenerTodas());

        model.addAttribute(
                "pendientes",
                incidenciaService.pendientes());

        model.addAttribute(
                "enProceso",
                incidenciaService.enProceso());

        model.addAttribute(
                "resueltas",
                incidenciaService.resueltas());

        return "incidencias";
    }

    @PostMapping("/guardar")
    public String guardar(
            @RequestParam String tipoIncidencia,
            @RequestParam String descripcion,
            @RequestParam String ubicacion,
            @RequestParam String prioridad) {

        Incidencia incidencia = new Incidencia();

        incidencia.setTipoIncidencia(tipoIncidencia);
        incidencia.setDescripcion(descripcion);
        incidencia.setUbicacion(ubicacion);
        incidencia.setPrioridad(prioridad);
        incidencia.setEstado("PENDIENTE");
        incidencia.setFecha(LocalDate.now());

        incidenciaService.guardar(incidencia);

        return "redirect:/incidencias";
    }

    @PostMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Long id) {

        incidenciaService.eliminar(id);

        return "redirect:/incidencias";
    }

    @PostMapping("/estado/{id}")
    public String cambiarEstado(
            @PathVariable Long id,
            @RequestParam String estado) {

        Incidencia incidencia =
                incidenciaService.buscarPorId(id);

        if (incidencia != null) {

            incidencia.setEstado(estado);

            incidenciaService.guardar(incidencia);
        }

        return "redirect:/incidencias";
    }

}