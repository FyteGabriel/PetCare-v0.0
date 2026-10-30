package com.petcare.controladores;

import com.petcare.interfaces.CategoriaService;
import com.petcare.modelos.Categoria;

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

@Controller
@RequestMapping("/categorias")
public class CategoriaController {

    private final CategoriaService categoriaService;

    public CategoriaController(CategoriaService categoriaService) {
        this.categoriaService = categoriaService;
    }

    @GetMapping
    public String pantalla(
            @RequestParam(required = false) Long editar,
            @RequestParam(required = false) Long desactivar,
            Model model) {
        model.addAttribute("paginaActiva", "/categorias");
        model.addAttribute("registros", categoriaService.listar());
        model.addAttribute("registro", categoriaService.buscar(editar));
        model.addAttribute("confirmar", categoriaService.buscar(desactivar));

        return "categorias";
    }

    @PostMapping("/guardar")
    public String guardar(
            @RequestParam String nombre,
            @RequestParam String descripcion,
            RedirectAttributes redirect) {

        Categoria categoria = new Categoria();
        categoria.setNombre(nombre);
        categoria.setDescripcion(descripcion);
        categoriaService.guardar(categoria);
        redirect.addFlashAttribute("mensaje", "Categoría registrada.");
        return "redirect:/categorias";
    }

    @PostMapping("/actualizar")
    public String actualizar(
            @RequestParam Long id,
            @RequestParam String nombre,
            @RequestParam String descripcion,
            RedirectAttributes redirect) {
        Categoria categoria = categoriaService.buscar(id);
        if (categoria == null) throw new IllegalArgumentException("El registro ya no existe.");

        categoria.setNombre(nombre);
        categoria.setDescripcion(descripcion);
        categoriaService.guardar(categoria);
        redirect.addFlashAttribute("mensaje", "Categoría actualizada.");
        return "redirect:/categorias";
    }

    @PostMapping("/desactivar")
    public String desactivar(@RequestParam Long id, RedirectAttributes redirect) {
        categoriaService.desactivar(id);
        redirect.addFlashAttribute("mensaje", "Categoría desactivada.");
        return "redirect:/categorias";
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
        return "redirect:/categorias";
    }
}
