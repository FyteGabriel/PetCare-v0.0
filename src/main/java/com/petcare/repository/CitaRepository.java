package com.petcare.repository;

import com.petcare.model.Cita;
import org.springframework.data.jpa.repository.JpaRepository;
import java.time.LocalDateTime;
import java.util.Optional;

public interface CitaRepository extends JpaRepository<Cita, Long> {
    Optional<Cita> findByFechaHoraAndEstado(LocalDateTime fechaHora, String estado);
}
