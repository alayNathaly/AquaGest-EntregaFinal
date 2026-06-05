package aquagest.service;

import aquagest.model.Vivienda;
import aquagest.repository.ViviendaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/*
 * Service de Vivienda
 * Maneja lógica del dashboard y CRUD
 */

@Service
public class ViviendaService {

    @Autowired
    private ViviendaRepository viviendaRepository;

    // Total de viviendas
    public long totalViviendas() {

        return viviendaRepository.count();

    }

    // Viviendas al día
    public long pagosAlDia() {

        return viviendaRepository.countByEstadoCuenta("AL_DIA");

    }

    // Viviendas morosas
    public long morosos() {

        return viviendaRepository.countByEstadoCuenta("MOROSO");

    }

    // Obtener todas las viviendas
    public List<Vivienda> obtenerTodas() {

        return viviendaRepository.findAll();

    }

    // Guardar vivienda
    public void guardar(Vivienda vivienda) {

        viviendaRepository.save(vivienda);

    }

    // Eliminar vivienda
    public void eliminar(Long id) {

        viviendaRepository.deleteById(id);

    }

    public Vivienda buscarPorId(Long id) {

        return viviendaRepository.findById(id).orElse(null);

    }

}