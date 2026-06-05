package aquagest.service;

import aquagest.model.Distribucion;
import aquagest.repository.DistribucionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DistribucionService {

    @Autowired
    private DistribucionRepository distribucionRepository;

    public List<Distribucion> obtenerTodas() {
        return distribucionRepository.findAll();
    }

    public Distribucion guardar(Distribucion distribucion) {
        return distribucionRepository.save(distribucion);
    }

    public void eliminar(Long id) {
        distribucionRepository.deleteById(id);
    }

    public long programadas() {
        return distribucionRepository.countByEstado("PROGRAMADA");
    }

    public long activas() {
        return distribucionRepository.countByEstado("ACTIVA");
    }

    public long finalizadas() {
        return distribucionRepository.countByEstado("FINALIZADA");
    }
}