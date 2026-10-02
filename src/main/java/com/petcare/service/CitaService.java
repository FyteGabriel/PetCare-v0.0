package com.petcare.service;

import com.petcare.model.Cita;
import com.petcare.repository.CitaRepository;
import org.springframework.stereotype.Service;
import java.time.DayOfWeek;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class CitaService implements ICitaService {

    private final CitaRepository citaRepository;

    public CitaService(CitaRepository citaRepository) {
        this.citaRepository = citaRepository;}

    @Override
    public List<Cita> listarCitas() {
        return citaRepository.findAll();}

    @Override
    public Cita agendarCita(Cita cita) throws Exception {
        
        // REGLA 4: Validar fecha futura
        if (cita.getFechaHora().isBefore(LocalDateTime.now())) {
            throw new Exception("La fecha debe ser futura.");}

        // REGLA 3: Horario unico (Revisamos la lista con un bucle FOR basico)
        List<Cita> activas = citaRepository.findByEstado("PROGRAMADA");
        for (Cita c : activas) {
            if (c.getFechaHora().equals(cita.getFechaHora())) {
                throw new Exception("El horario ya esta ocupado.");}
        }

        // REGLAS 1 y 2: Calculo de Descuentos
        double precioBase = cita.getServicio().getPrecio();
        double porcentajeDesc = 0.0;

        if (cita.getMascota().getCliente().isVip()) {
            porcentajeDesc = 0.15; // 15% por ser Cliente VIP
        } else {
            DayOfWeek dia = cita.getFechaHora().getDayOfWeek();
            if (dia == DayOfWeek.SATURDAY || dia == DayOfWeek.SUNDAY) {
                porcentajeDesc = 0.10; // 10% si es fin de semana}
        }

        // Operaciones finales
        cita.setDescuentoPct(porcentajeDesc * 100);
        cita.setMontoFinal(precioBase * (1.0 - porcentajeDesc));
        cita.setEstado("PROGRAMADA");

        return citaRepository.save(cita);
    }
}
