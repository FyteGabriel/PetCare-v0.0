package com.petcare.controladores;

import com.petcare.servicios.CitaService;
import com.petcare.servicios.MascotaService;
import com.petcare.servicios.ServicioService;
import com.petcare.modelos.Mascota;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import jakarta.servlet.http.HttpSession;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;

@Controller
@RequestMapping("/citas")
public class CitaController {
    private final CitaService citaService;
    private final MascotaService mascotaService;
    private final ServicioService servicioService;

    public CitaController(CitaService citaService, MascotaService mascotaService, ServicioService servicioService) {
        this.citaService = citaService;
        this.mascotaService = mascotaService;
        this.servicioService = servicioService;
    }

    @GetMapping
    public String pantalla(@RequestParam(required = false) Long editar,
                           @RequestParam(required = false) LocalDate fecha, HttpSession sesion, Model model) {
        if (editar != null) return "redirect:/atencion?editar=" + editar;
        var ahora = LocalDateTime.now(ZoneId.of("America/Lima"));
        if (fecha == null) fecha = (LocalDate) sesion.getAttribute("fechaAgenda");
        if (fecha == null) fecha = ahora.toLocalDate().plusDays(1);
        sesion.setAttribute("fechaAgenda", fecha);
        model.addAttribute("fecha", fecha);
        model.addAttribute("horarios", citaService.horariosDisponibles(fecha, ahora));
        model.addAttribute("mascotasActivas", mascotaService.listar().stream().filter(Mascota::activo).toList());
        model.addAttribute("serviciosActivos", servicioService.listar().stream().filter(s -> s.activo() && s.categoria().activa()).toList());
        return "citas";
    }

    @PostMapping("/guardar")
    public String guardar(@RequestParam long mascotaId, @RequestParam long servicioId,
                          @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime turno,
                          RedirectAttributes redirect) {
        try {
            var monto = citaService.agendar(mascotaId, servicioId, turno);
            redirect.addFlashAttribute("mensaje", "Cita programada. Monto final: S/ " + monto);
        } catch (IllegalArgumentException error) {
            redirect.addFlashAttribute("error", error.getMessage());
        }
        return "redirect:/citas?fecha=" + turno.toLocalDate();
    }
}
