package com.petcare.service;

import com.petcare.model.Servicio;
import com.petcare.repository.ServicioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ServicioService implements IServicioService {

    @Autowired
    private ServicioRepository servicioRepository;

    @Override
    public List<Servicio> listar() {
        return servicioRepository.findByActivoTrue();
    }

    @Override
    public Servicio buscarPorId(Long id) {
        return servicioRepository.findById(id).orElse(null);
    }

    @Override
    public Servicio guardar(Servicio servicio) {
        return servicioRepository.save(servicio);
    }

    @Override
    public void desactivar(Long id) {
        Servicio s = buscarPorId(id);
        if (s != null) {
            s.setActivo(false);
            servicioRepository.save(s);
        }
    }
}
