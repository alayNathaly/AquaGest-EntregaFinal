package aquagest.repository;

import aquagest.model.Distribucion;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DistribucionRepository
        extends JpaRepository<Distribucion, Long> {

    long countByEstado(String estado);

}