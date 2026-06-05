package aquagest.controller;

import aquagest.model.Distribucion;
import aquagest.service.DistribucionService;
import aquagest.service.NivelTanqueService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalTime;

@Controller
@RequestMapping("/distribucion")
public class DistribucionController {
    private boolean sistemaSuspendido = false;

    @Autowired
    private DistribucionService distribucionService;

    @Autowired
    private NivelTanqueService nivelTanqueService;

    @GetMapping
    public String listar(Model model) {

        model.addAttribute("distribuciones",
                distribucionService.obtenerTodas());

        model.addAttribute("programadas",
                distribucionService.programadas());

        model.addAttribute("activas",
                distribucionService.activas());

        model.addAttribute("finalizadas",
                distribucionService.finalizadas());

        if (nivelTanqueService.obtenerUltimoNivel() != null) {

            model.addAttribute("nivelTanque",
                    nivelTanqueService.obtenerUltimoNivel().getNivel());

        } else {

            model.addAttribute("nivelTanque", 0);

        }

        model.addAttribute("sistemaSuspendido",
                sistemaSuspendido);

        return "distribucion";
    }

    @PostMapping("/guardar")
    public String guardar(
            @RequestParam String sector,
            @RequestParam String horaInicio,
            @RequestParam String horaFin) {

        Distribucion distribucion = new Distribucion();

        distribucion.setSector(sector);
        distribucion.setHoraInicio(LocalTime.parse(horaInicio));
        distribucion.setHoraFin(LocalTime.parse(horaFin));
        distribucion.setEstado("PROGRAMADA");
        distribucion.setFecha(java.time.LocalDate.now());

        distribucionService.guardar(distribucion);

        return "redirect:/distribucion";
    }

    @PostMapping("/estado/{id}")
    public String cambiarEstado(
            @PathVariable Long id,
            @RequestParam String estado) {

        Distribucion distribucion =
                distribucionService.obtenerTodas()
                        .stream()
                        .filter(d -> d.getId().equals(id))
                        .findFirst()
                        .orElse(null);

        if (distribucion != null) {

            distribucion.setEstado(estado);

            distribucionService.guardar(distribucion);
        }

        return "redirect:/distribucion";
    }

    @PostMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Long id) {

        distribucionService.eliminar(id);

        return "redirect:/distribucion";
    }

    @PostMapping("/suspender")
    public String suspenderSistema() {

        sistemaSuspendido = true;

        return "redirect:/distribucion";
    }

    @PostMapping("/reactivar")
    public String reactivarSistema() {

        sistemaSuspendido = false;

        return "redirect:/distribucion";
    }
}