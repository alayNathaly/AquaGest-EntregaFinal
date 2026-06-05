package aquagest.controller;

import aquagest.model.NivelTanque;
import aquagest.service.NivelTanqueService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@Controller
@RequestMapping("/tanque")
public class TanqueController {

    @Autowired
    private NivelTanqueService nivelTanqueService;

    @GetMapping
    public String verTanque(Model model) {

        List<NivelTanque> historial =
                nivelTanqueService.obtenerTodos();

        int nivelActual = 0;

        if (!historial.isEmpty()) {
            nivelActual =
                    historial.get(historial.size() - 1).getNivel();
        }

        model.addAttribute("nivelActual", nivelActual);
        model.addAttribute("historial", historial);

        String tendencia = "Sin datos";

        if (historial.size() >= 2) {

            int ultimo = historial.get(historial.size() - 1).getNivel();

            int anterior = historial.get(historial.size() - 2).getNivel();

            if (ultimo > anterior) {
                tendencia = "Subiendo";
            }
            else if (ultimo < anterior) {
                tendencia = "Bajando";
            }
            else {
                tendencia = "Estable";
            }
        }

        model.addAttribute("tendencia", tendencia);

        return "tanque";
    }

    @PostMapping("/guardar")
    public String guardarNivel(
            @RequestParam Integer nivel) {

        NivelTanque registro =
                new NivelTanque();

        registro.setNivel(nivel);
        registro.setFechaRegistro(LocalDate.now());

        nivelTanqueService.guardar(registro);

        return "redirect:/tanque";
    }
}