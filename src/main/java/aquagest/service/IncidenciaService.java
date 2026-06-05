package aquagest.service;

import aquagest.model.Incidencia;
import aquagest.repository.IncidenciaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class IncidenciaService {

    @Autowired
    private IncidenciaRepository incidenciaRepository;

    public List<Incidencia> obtenerTodas() {
        return incidenciaRepository.findAll();
    }

    public Incidencia guardar(Incidencia incidencia) {
        return incidenciaRepository.save(incidencia);
    }

    public void eliminar(Long id) {
        incidenciaRepository.deleteById(id);
    }

    public Incidencia buscarPorId(Long id) {
        return incidenciaRepository.findById(id).orElse(null);
    }

    public long pendientes() {
        return incidenciaRepository.countByEstado("PENDIENTE");
    }

    public long enProceso() {
        return incidenciaRepository.countByEstado("EN_PROCESO");
    }

    public long resueltas() {
        return incidenciaRepository.countByEstado("RESUELTA");
    }

}