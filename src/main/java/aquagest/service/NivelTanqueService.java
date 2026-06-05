package aquagest.service;

import aquagest.model.NivelTanque;
import aquagest.repository.NivelTanqueRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class NivelTanqueService {

    @Autowired
    private NivelTanqueRepository nivelTanqueRepository;

    public List<NivelTanque> obtenerTodos() {
        return nivelTanqueRepository.findAll();
    }

    public NivelTanque guardar(NivelTanque nivelTanque) {
        return nivelTanqueRepository.save(nivelTanque);
    }

    public NivelTanque obtenerUltimoNivel() {

        List<NivelTanque> niveles =
                nivelTanqueRepository.findAll();

        if (niveles.isEmpty()) {
            return null;
        }

        return niveles.get(niveles.size() - 1);
    }
}