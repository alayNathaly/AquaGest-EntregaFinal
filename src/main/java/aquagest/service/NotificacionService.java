package aquagest.service;

import aquagest.model.Notificacion;
import aquagest.repository.NotificacionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class NotificacionService {

    @Autowired
    private NotificacionRepository notificacionRepository;

    public List<Notificacion> obtenerPorUsuario(Long idUsuario) {

        return notificacionRepository.findByIdUsuario(idUsuario);

    }

    public Notificacion obtenerPorId(Long id) {

        return notificacionRepository.findById(id)
                .orElse(null);

    }

    public void eliminar(Long id) {

        notificacionRepository.deleteById(id);

    }

    public void marcarLeida(Long id) {

        Notificacion n = obtenerPorId(id);

        if (n != null) {

            n.setEstado("LEIDA");

            notificacionRepository.save(n);

        }
    }

    public void marcarTodasLeidas(Long idUsuario) {

        List<Notificacion> lista =
                obtenerPorUsuario(idUsuario);

        for (Notificacion n : lista) {

            n.setEstado("LEIDA");

            notificacionRepository.save(n);

        }
    }

}