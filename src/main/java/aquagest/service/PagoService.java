package aquagest.service;

import aquagest.model.Pago;
import aquagest.repository.PagoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PagoService {

    @Autowired
    private PagoRepository pagoRepository;

    public List<Pago> obtenerTodos() {
        return pagoRepository.findAll();
    }

    public Pago guardar(Pago pago) {
        return pagoRepository.save(pago);
    }

    public void eliminar(Long id) {
        pagoRepository.deleteById(id);
    }
    public Double totalRecaudado() {

        return pagoRepository.findAll()
                .stream()
                .mapToDouble(p -> p.getMonto().doubleValue())
                .sum();

    }
}