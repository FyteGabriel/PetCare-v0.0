package com.cuidadodemascotas.controlador;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class DashboardController {

    @GetMapping("/dashboard")
    public String verDashboard(Model model) {
        // Indicadores simples para la vista
        model.addAttribute("totalCitas", 12);
        model.addAttribute("citasAtendidas", 8);
        model.addAttribute("citasPendientes", 4);
        return "dashboard";
    }

    @PostMapping("/citas/atender")
    public String atenderCita(@RequestParam("id") Long id) {
        // Lógica simple de atender cita
        return "redirect:/dashboard";
    }

    @PostMapping("/citas/cancelar")
    public String cancelarCita(@RequestParam("id") Long id) {
        // Lógica simple de cancelar cita
        return "redirect:/dashboard";
    }
}
