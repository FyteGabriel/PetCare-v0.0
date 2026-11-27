package com.petcare.controladores;

import com.petcare.interfaces.CatalogoService;
import com.petcare.interfaces.CitaService;
import com.petcare.interfaces.MascotaService;
import com.petcare.modelos.Mascota;
import com.petcare.modelos.Servicio;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;

@Controller
@RequestMapping("/citas")
public class CitaController {
    private final CitaService citas;
    private final MascotaService mascotas;
    private final CatalogoService servicios;

    public CitaController(CitaService citas, MascotaService mascotas, CatalogoService servicios) {
        this.citas = citas;
        this.mascotas = mascotas;
        this.servicios = servicios;
    }

    @GetMapping
    public String pantalla(@RequestParam(required = false) LocalDate fecha, Model model) {
        LocalDateTime ahora = LocalDateTime.now(ZoneId.of("America/Lima"));
        if (fecha == null) fecha = ahora.toLocalDate().plusDays(1);
        model.addAttribute("fecha", fecha);
        model.addAttribute("horarios", citas.horariosDisponibles(fecha, ahora));
        model.addAttribute("mascotasActivas", mascotas.listar().stream().filter(Mascota::activo).toList());
        model.addAttribute("serviciosActivos", servicios.listar().stream().filter(Servicio::activo).toList());
        return "citas";
    }

    @PostMapping("/guardar")
    public String guardar(@RequestParam long mascotaId, @RequestParam long servicioId,
                          @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime turno,
                          RedirectAttributes redirect) {
        try {
            BigDecimal monto = citas.agendar(mascotaId, servicioId, turno);
            redirect.addFlashAttribute("mensaje", "Cita programada. Monto final: S/ " + monto);
        } catch (IllegalArgumentException e) {
            redirect.addFlashAttribute("error", e.getMessage());
        }
        return "redirect:/citas?fecha=" + turno.toLocalDate();
    }
}
