package aquagest.controller;

import aquagest.model.Usuario;
import aquagest.service.UsuarioService;
import aquagest.service.ViviendaService;
import aquagest.service.NotificacionService;

import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.List;

@Controller
public class UsuarioController {

    private static Usuario usuarioLogueado;

    // Service de usuarios
    @Autowired
    private UsuarioService usuarioService;

    // Service de viviendas
    @Autowired
    private ViviendaService viviendaService;

    @Autowired
    private NotificacionService notificacionService;

    @GetMapping("/login")
    public String mostrarLogin() {

        return "login";
    }


    @GetMapping("/residente")
    public String residente() {

        return "residente";

    }

    @GetMapping("/logout")
    public String logout() {

        return "redirect:/login";

    }

    @GetMapping("/notificaciones")
    public String notificaciones(Model model) {

        var lista = notificacionService.obtenerPorUsuario(2L);

        long noLeidas = lista.stream()
                .filter(n -> "ENVIADA".equals(n.getEstado()))
                .count();

        model.addAttribute("notificaciones", lista);
        model.addAttribute("noLeidas", noLeidas);
        model.addAttribute(
                "usuario",
                usuarioLogueado
        );

        return "notificaciones";
    }

    @PostMapping("/notificaciones/eliminar/{id}")
    public String eliminarNotificacion(
            @org.springframework.web.bind.annotation.PathVariable Long id) {

        notificacionService.eliminar(id);

        return "redirect:/notificaciones";
    }

    @PostMapping("/notificaciones/leer")
    public String marcarTodasLeidas() {

        notificacionService.marcarTodasLeidas(2L);

        return "redirect:/notificaciones";
    }

    @PostMapping("/notificaciones/leer/{id}")
    public String marcarLeida(
            @org.springframework.web.bind.annotation.PathVariable Long id) {

        notificacionService.marcarLeida(id);

        return "redirect:/notificaciones";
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

        model.addAttribute(
                "noLeidas",
                notificacionService.obtenerPorUsuario(2L)
                        .stream()
                        .filter(n -> "ENVIADA".equals(n.getEstado()))
                        .count()
        );

        // Valor temporal
        model.addAttribute("nivelTanque", 62);

        return "index";
    }

    // Guardar usuario
    @PostMapping("/guardar")
    public String guardarUsuario(Usuario usuario) {

        // Guardar usuario
        usuarioService.guardarUsuario(usuario);

        return "redirect:/";
    }

    @PostMapping("/login")
    public String iniciarSesion(
            @RequestParam String telefono,
            @RequestParam String password) {

        System.out.println("Telefono: " + telefono);

        Usuario usuario =
                usuarioService.buscarPorTelefono(telefono);
        usuarioLogueado = usuario;

        System.out.println("Usuario encontrado: " + usuario);

        if (usuario == null) {

            System.out.println("NO EXISTE");

            return "redirect:/login";
        }

        System.out.println("Rol: " + usuario.getRol());

        if (!usuario.getPassword().equals(password)) {

            System.out.println("PASSWORD INCORRECTO");

            return "redirect:/login";
        }

        if ("COMITE".equals(usuario.getRol())) {

            System.out.println("ENTRA COMITE");

            return "redirect:/";
        }

        if ("OPERADOR".equals(usuario.getRol())) {

            System.out.println("ENTRA OPERADOR");

            return "redirect:/operador";
        }

        if ("RESIDENTE".equals(usuario.getRol())) {

            System.out.println("ENTRA RESIDENTE");

            return "redirect:/residente";
        }

        System.out.println("ROL DESCONOCIDO");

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
                "Solicitud enviada correctamente. Espera aprobación del Comité.");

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
