package aquagest.controller;

import aquagest.model.Pago;
import aquagest.model.Vivienda;
import aquagest.service.PagoService;
import aquagest.service.ViviendaService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import aquagest.model.Vivienda;

@Controller
@RequestMapping("/pagos")
public class PagoController {

    @Autowired
    private PagoService pagoService;

    @Autowired
    private ViviendaService viviendaService;

    @GetMapping
    public String listarPagos(Model model) {

        model.addAttribute("pagos", pagoService.obtenerTodos());
        model.addAttribute("totalRecaudado",
                pagoService.totalRecaudado());

        model.addAttribute("pagosRegistrados",
                pagoService.obtenerTodos().size());

        model.addAttribute("viviendasAlDia",
                viviendaService.pagosAlDia());

        model.addAttribute("morosos",
                viviendaService.morosos());

        return "pagos";
    }

    @PostMapping("/guardar")
    public String guardarPago(
            @RequestParam Long idVivienda,
            @RequestParam Double monto,
            @RequestParam String estadoPago)
    {

        System.out.println("===== GUARDAR PAGO =====");
        System.out.println("ID Vivienda: " + idVivienda);
        System.out.println("Monto: " + monto);

        Vivienda vivienda = viviendaService.buscarPorId(idVivienda);

        System.out.println("Vivienda encontrada: " + vivienda);

        if (vivienda != null) {

            Pago pago = new Pago();

            pago.setVivienda(vivienda);
            pago.setFechaPago(java.time.LocalDate.now());
            pago.setMonto(java.math.BigDecimal.valueOf(monto));
            pago.setEstadoPago(estadoPago);

            pagoService.guardar(pago);

        }

        return "redirect:/pagos";
    }

    @PostMapping("/eliminar/{id}")
    public String eliminarPago(@PathVariable Long id) {

        pagoService.eliminar(id);

        return "redirect:/pagos";
    }
}