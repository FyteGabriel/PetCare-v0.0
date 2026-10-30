package com.petcare.controladores;

import com.petcare.interfaces.CatalogoService;
import com.petcare.interfaces.CategoriaService;
import com.petcare.modelos.Categoria;
import com.petcare.modelos.Servicio;

import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.MissingServletRequestParameterException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.math.BigDecimal;

@Controller
@RequestMapping("/servicios")
public class ServicioController {

    private final CatalogoService catalogoService;
    private final CategoriaService categoriaService;

    public ServicioController(CatalogoService catalogoService, CategoriaService categoriaService) {
        this.catalogoService = catalogoService;
        this.categoriaService = categoriaService;
    }

    @GetMapping
    public String pantalla(
            @RequestParam(required = false) Long editar,
            @RequestParam(required = false) Long desactivar,
            Model model) {
        model.addAttribute("paginaActiva", "/servicios");
        model.addAttribute("registros", catalogoService.listar());
        model.addAttribute("registro", catalogoService.buscar(editar));
        model.addAttribute("confirmar", catalogoService.buscar(desactivar));
        model.addAttribute("categorias", categoriaService.listar());
        return "servicios";
    }

    @PostMapping("/guardar")
    public String guardar(
            @RequestParam String nombre,
            @RequestParam String descripcion,
            @RequestParam BigDecimal precio,
            @RequestParam Long categoriaId,
            RedirectAttributes redirect) {
        Categoria categoria = categoriaService.buscar(categoriaId);

        Servicio servicio = new Servicio();
        servicio.setNombre(nombre);
        servicio.setDescripcion(descripcion);
        servicio.setPrecio(precio);
        servicio.setCategoria(categoria);
        catalogoService.guardar(servicio);
        redirect.addFlashAttribute("mensaje", "Servicio registrado.");
        return "redirect:/servicios";
    }

    @PostMapping("/actualizar")
    public String actualizar(
            @RequestParam Long id,
            @RequestParam String nombre,
            @RequestParam String descripcion,
            @RequestParam BigDecimal precio,
            @RequestParam Long categoriaId,
            RedirectAttributes redirect) {
        Servicio servicio = catalogoService.buscar(id);
        if (servicio == null) throw new IllegalArgumentException("El registro ya no existe.");
        Categoria categoria = categoriaService.buscar(categoriaId);

        servicio.setNombre(nombre);
        servicio.setDescripcion(descripcion);
        servicio.setPrecio(precio);
        servicio.setCategoria(categoria);
        catalogoService.guardar(servicio);
        redirect.addFlashAttribute("mensaje", "Servicio actualizado.");
        return "redirect:/servicios";
    }

    @PostMapping("/desactivar")
    public String desactivar(@RequestParam Long id, RedirectAttributes redirect) {
        catalogoService.desactivar(id);
        redirect.addFlashAttribute("mensaje", "Servicio desactivado.");
        return "redirect:/servicios";
    }

    @ExceptionHandler({
        IllegalArgumentException.class,
        DataAccessException.class,
        MissingServletRequestParameterException.class,
        MethodArgumentTypeMismatchException.class
    })
    public String errorFormulario(Exception error, RedirectAttributes redirect) {
        String mensaje = "Revisa los campos del formulario y vuelve a intentarlo.";
        if (error instanceof DataAccessException) {
            mensaje = "No se pudo guardar el registro. Revisa sus datos e intenta nuevamente.";
        } else if (error instanceof IllegalArgumentException
                && !(error instanceof MethodArgumentTypeMismatchException)) {
            mensaje = error.getMessage();
        }
        redirect.addFlashAttribute("error", mensaje);
        return "redirect:/servicios";
    }
}
