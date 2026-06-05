package aquagest.model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "nivel_tanque")
public class NivelTanque {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Integer nivel;

    private LocalDate fechaRegistro;

    public NivelTanque() {
    }

    public Long getId() {
        return id;
    }

    public Integer getNivel() {
        return nivel;
    }

    public void setNivel(Integer nivel) {
        this.nivel = nivel;
    }

    public LocalDate getFechaRegistro() {
        return fechaRegistro;
    }

    public void setFechaRegistro(LocalDate fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }
}