package com.petcare.controller;

import com.petcare.model.Servicio;
import com.petcare.service.ICategoriaService;
import com.petcare.service.IServicioService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Controller                                   // recibe peticiones web
@RequestMapping("/servicios")                 // rutas que empiezan con /servicios
public class ServicioController {

    private final IServicioService service;               // lógica de servicios
    private final ICategoriaService categoriaService;     // para buscar la categoría

    public ServicioController(IServicioService service, ICategoriaService categoriaService) {
        this.service = service;
        this.categoriaService = categoriaService;
    }

    @PostMapping("/guardar")                              // CREAR
    public String guardar(@RequestParam String nombre,
                          @RequestParam Double precio,
                          @RequestParam Long categoriaId) {
        Servicio s = new Servicio();                      // servicio nuevo
        s.setNombre(nombre);                              // le pone los datos
        s.setPrecio(precio);
        s.setCategoria(categoriaService.buscar(categoriaId));
        service.guardar(s);                               // lo guarda en la base de datos
        return "redirect:/create#registrar-servicio";     // vuelve al formulario
    }

    @PostMapping("/actualizar")                           // EDITAR
    public String actualizar(@RequestParam Long id,
                             @RequestParam String nombre,
                             @RequestParam Double precio,
                             @RequestParam Long categoriaId) {
        Servicio s = service.buscar(id);                  // trae el servicio existente
        s.setNombre(nombre);                              // cambia los datos
        s.setPrecio(precio);
        s.setCategoria(categoriaService.buscar(categoriaId));
        service.guardar(s);                               // guarda los cambios
        return "redirect:/read";                          // vuelve a la lista
    }

    @PostMapping("/desactivar")                           // DESACTIVAR
    public String desactivar(@RequestParam Long id) {
        service.desactivar(id);                           // pone activo = false
        return "redirect:/read";
    }
}