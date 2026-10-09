package com.petcare.controller;

import com.petcare.model.Categoria;
import com.petcare.model.Servicio;
import com.petcare.repository.CategoriaRepository;
import com.petcare.service.IServicioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ModelAttribute;
import java.util.List;

@ControllerAdvice                 // lo que defina aquí llega a TODAS las páginas
public class ServicioAdvice {

    @Autowired private IServicioService service;
    @Autowired private CategoriaRepository categoriaRepo;

    @ModelAttribute("servicios")          // la lista para la tabla
    public List<Servicio> servicios() {
        return service.listar();
    }

    @ModelAttribute("categorias")         // las categorías para el desplegable
    public List<Categoria> categorias() {
        return categoriaRepo.findAll();
    }

    @ModelAttribute("servicioEditar")     // un servicio, si la URL trae ?servicioId=
    public Servicio editar(Long servicioId) {
        return servicioId == null ? null : service.buscarPorId(servicioId);
    }
}
