package com.petcare.controller;

import com.petcare.model.Servicio;
import com.petcare.service.IServicioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Controller                       // esta clase recibe peticiones web
@RequestMapping("/servicios")     // todas las rutas empiezan con /servicios
public class ServicioController {

    @Autowired                    // Spring conecta el service solo
    private IServicioService service;

    @PostMapping("/guardar")      // recibe el formulario de crear o editar
    public String guardar(Servicio servicio) {
        service.guardar(servicio);        // guarda en la base de datos
        return "redirect:/read";          // vuelve a la lista
    }

    @PostMapping("/desactivar")   // recibe el botón desactivar
    public String desactivar(Long id) {
        service.desactivar(id);           // pone activo = false
        return "redirect:/read";
    }
}