package com.petcare.controller;

import com.petcare.model.Cita;
import com.petcare.service.ICitaService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDateTime;

@Controller
@RequestMapping("/citas")
public class CitaController {

    private final ICitaService citaService;

    public CitaController(ICitaService citaService) {
        this.citaService = citaService;
    }

    @PostMapping("/guardar")
    public String guardarCita(@ModelAttribute Cita cita, @RequestParam("fechaInput") String fechaInput, Model model) {
        try {
            cita.setFechaHora(LocalDateTime.parse(fechaInput));
            citaService.agendarCita(cita);
            return "redirect:/read";
        } catch (Exception e) {
            model.addAttribute("error", e.getMessage());
            return "create";
        }
    }
}
