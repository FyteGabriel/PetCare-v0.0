package com.petcare.controladores;

import com.petcare.interfaces.CitaService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class AtencionController {
    private final CitaService citas;

    public AtencionController(CitaService citas) {
        this.citas = citas;
    }

    @GetMapping("/atencion")
    public String pantalla(@RequestParam(required = false) Long editar, Model model) {
        model.addAttribute("registros", citas.listar());
        if (editar != null) model.addAttribute("registro", citas.buscar(editar));
        return "atencion";
    }

    @PostMapping({"/atencion/atender", "/citas/atender"})
    public String atender(@RequestParam long id, @RequestParam String diagnostico, RedirectAttributes redirect) {
        citas.atender(id, diagnostico);
        redirect.addFlashAttribute("mensaje", "Cita atendida.");
        return "redirect:/atencion";
    }

    @PostMapping({"/atencion/cancelar", "/citas/cancelar"})
    public String cancelar(@RequestParam long id, RedirectAttributes redirect) {
        var fecha = citas.cancelar(id);
        redirect.addFlashAttribute("mensaje", "Cita cancelada. Se actualizaron los horarios.");
        return "redirect:/citas?fecha=" + fecha;
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public String error(IllegalArgumentException error, RedirectAttributes redirect) {
        redirect.addFlashAttribute("error", error.getMessage());
        return "redirect:/atencion";
    }
}
