package com.petcare.controladores;

import com.petcare.interfaces.CitaService;
import com.petcare.interfaces.MascotaService;
import com.petcare.interfaces.ServicioService;
import com.petcare.modelos.Mascota;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.HashSet;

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
                           @RequestParam(required = false) LocalDate fecha, Model model) {
        var registros = citaService.listar();
        model.addAttribute("registros", registros);
        var ahora = LocalDateTime.now(ZoneId.of("America/Lima"));
        if (fecha == null) fecha = ahora.toLocalDate().plusDays(1);
        var ocupados = new HashSet<LocalDateTime>();
        for (var cita : registros) {
            if (!"CANCELADA".equals(cita.getEstado())) ocupados.add(cita.getFechaHora());
        }
        var libres = new ArrayList<LocalDateTime>();
        for (var hora = fecha.atTime(8, 0); hora.isBefore(fecha.atTime(18, 0)); hora = hora.plusMinutes(30)) {
            if (hora.isAfter(ahora) && !ocupados.contains(hora)) libres.add(hora);
        }
        model.addAttribute("fecha", fecha);
        model.addAttribute("horarios", libres);
        if (editar != null) model.addAttribute("registro", citaService.buscar(editar));
        model.addAttribute("mascotasActivas", mascotaService.listar().stream().filter(Mascota::isActivo).toList());
        model.addAttribute("serviciosActivos", servicioService.listar().stream().filter(s -> s.isActivo() && s.getCategoria().isActiva()).toList());
        return "citas";
    }

    @PostMapping("/guardar")
    public String guardar(@RequestParam long mascotaId, @RequestParam long servicioId,
                          @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime turno,
                          RedirectAttributes redirect) {
        var monto = citaService.agendar(mascotaId, servicioId, turno);
        redirect.addFlashAttribute("mensaje", "Cita programada. Monto final: S/ " + monto);
        return "redirect:/citas?fecha=" + turno.toLocalDate();
    }

    @PostMapping("/atender")
    public String atender(@RequestParam long id, @RequestParam String diagnostico, RedirectAttributes redirect) {
        citaService.atender(id, diagnostico);
        redirect.addFlashAttribute("mensaje", "Cita atendida.");
        return "redirect:/citas";
    }

    @PostMapping("/cancelar")
    public String cancelar(@RequestParam long id, RedirectAttributes redirect) {
        citaService.cancelar(id);
        redirect.addFlashAttribute("mensaje", "Cita cancelada. El turno queda libre.");
        return "redirect:/citas";
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public String error(IllegalArgumentException error, RedirectAttributes redirect) {
        redirect.addFlashAttribute("error", error.getMessage());
        return "redirect:/citas";
    }
}
