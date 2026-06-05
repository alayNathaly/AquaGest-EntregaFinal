package aquagest.controller;

import aquagest.model.Usuario;
import aquagest.service.UsuarioService;
import aquagest.service.ViviendaService;

import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.List;

@Controller
public class UsuarioController {

    // Service de usuarios
    @Autowired
    private UsuarioService usuarioService;

    // Service de viviendas
    @Autowired
    private ViviendaService viviendaService;

    @GetMapping("/login")
    public String mostrarLogin() {

        return "login";
    }

    // Página principal
    @GetMapping("/")
    public String inicio(Model model) {

        // Obtener usuarios
        List<Usuario> usuarios =
                usuarioService.obtenerUsuarios();

        // Enviar usuarios al frontend
        model.addAttribute(
                "usuariosPendientes",
                usuarioService.obtenerUsuariosPendientes());
        // Dashboard
        model.addAttribute("totalViviendas",
                viviendaService.totalViviendas());

        model.addAttribute("pagosAlDia",
                viviendaService.pagosAlDia());

        model.addAttribute("morosos",
                viviendaService.morosos());

        // Valor temporal
        model.addAttribute("nivelTanque", 62);

        return "index";
    }

    // Guardar usuario
    @PostMapping("/guardar")
    public String guardarUsuario(Usuario usuario) {

        // Contraseña temporal
        usuario.setPassword("1234");

        // Guardar usuario
        usuarioService.guardarUsuario(usuario);

        return "redirect:/";
    }

    @PostMapping("/login")
    public String iniciarSesion(
            @RequestParam String telefono,
            @RequestParam String password) {

        Usuario usuario =
                usuarioService.buscarPorTelefono(telefono);

        if (usuario == null) {

            return "redirect:/login";
        }

        if (!usuario.getPassword().equals(password)) {

            return "redirect:/login";
        }

        if ("COMITE".equals(usuario.getRol())) {

            return "redirect:/";
        }

        if ("OPERADOR".equals(usuario.getRol())) {

            return "redirect:/operador";
        }

        if ("RESIDENTE".equals(usuario.getRol())) {

            return "redirect:/residente";
        }

        return "redirect:/login";
    }

    @GetMapping("/registro")
    public String mostrarRegistro() {

        return "registro";

    }

    @PostMapping("/registro")
    public String registrarUsuario(
            Usuario usuario,
            Model model) {

        usuario.setRol("PENDIENTE");

        usuarioService.guardarUsuario(usuario);

        model.addAttribute(
                "mensajeRegistro",
                "Tu solicitud como residente está pendiente de aprobación por el Comité Comunitario. Recibirás acceso una vez sea aprobada.");

        return "registro";
    }

    @PostMapping("/aprobar/{id}")
    public String aprobarUsuario(
            @org.springframework.web.bind.annotation.PathVariable Long id) {

        Usuario usuario = usuarioService.obtenerUsuarios()
                .stream()
                .filter(u -> u.getId().equals(id))
                .findFirst()
                .orElse(null);

        if (usuario != null) {

            usuario.setRol("RESIDENTE");

            usuarioService.guardarUsuario(usuario);

        }

        return "redirect:/";

    }
}
