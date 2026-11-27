package com.petcare.controladores;

import com.petcare.interfaces.CitaService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.time.LocalDate;

@Controller
@RequestMapping("/atencion")
public class AtencionController {
    private final CitaService citas;

    public AtencionController(CitaService citas) {
        this.citas = citas;
    }

    @GetMapping
    public String pantalla(@RequestParam(required = false) Long editar, Model model) {
        model.addAttribute("registros", citas.listar());
        if (editar != null) model.addAttribute("registro", citas.buscar(editar));
        return "atencion";
    }

    @PostMapping("/atender")
    public String atender(@RequestParam long id, @RequestParam String diagnostico, RedirectAttributes redirect) {
        citas.atender(id, diagnostico);
        redirect.addFlashAttribute("mensaje", "Cita atendida.");
        return "redirect:/atencion";
    }

    @PostMapping("/cancelar")
    public String cancelar(@RequestParam long id, RedirectAttributes redirect) {
        LocalDate fecha = citas.cancelar(id);
        redirect.addFlashAttribute("mensaje", "Cita cancelada. Se actualizaron los horarios.");
        return "redirect:/citas?fecha=" + fecha;
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public String error(IllegalArgumentException e, RedirectAttributes redirect) {
        redirect.addFlashAttribute("error", e.getMessage());
        return "redirect:/atencion";
    }
}
