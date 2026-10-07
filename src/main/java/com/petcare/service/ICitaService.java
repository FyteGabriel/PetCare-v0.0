package com.petcare.service;

import com.petcare.model.Cita;
import java.util.List;

public interface ICitaService {
    Cita agendarCita(Cita cita) throws Exception;
    List<Cita> listarCitas();
}
