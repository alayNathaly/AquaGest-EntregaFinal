package aquagest.controller;

import aquagest.model.Vivienda;
import aquagest.service.ViviendaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class ViviendaController {

    @Autowired
    private ViviendaService viviendaService;

    // Mostrar todas las viviendas
    @GetMapping("/viviendas")
    public String listarViviendas(Model model) {

        model.addAttribute(
                "viviendas",
                viviendaService.obtenerTodas()
        );

        model.addAttribute(
                "nuevaVivienda",
                new Vivienda()
        );

        return "viviendas";
    }

    // Guardar vivienda
    @PostMapping("/viviendas/guardar")
    public String guardarVivienda(
            @ModelAttribute Vivienda vivienda) {

        viviendaService.guardar(vivienda);

        return "redirect:/viviendas";
    }

    // Eliminar vivienda
    @GetMapping("/viviendas/eliminar/{id}")
    public String eliminarVivienda(
            @PathVariable Long id) {

        viviendaService.eliminar(id);

        return "redirect:/viviendas";
    }

}