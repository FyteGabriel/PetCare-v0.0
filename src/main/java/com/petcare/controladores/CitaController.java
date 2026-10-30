package com.petcare.controladores;

import com.petcare.interfaces.CatalogoService;
import com.petcare.interfaces.CitaService;
import com.petcare.interfaces.MascotaService;
import com.petcare.modelos.Cita;
import com.petcare.modelos.Mascota;
import com.petcare.modelos.Servicio;

import org.springframework.dao.DataAccessException;
import org.springframework.format.annotation.DateTimeFormat;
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

import java.time.LocalDate;

@Controller
@RequestMapping("/citas")
public class CitaController {

    private final CitaService citaService;
    private final MascotaService mascotaService;
    private final CatalogoService catalogoService;

    public CitaController(
            CitaService citaService,
            MascotaService mascotaService,
            CatalogoService catalogoService) {
        this.citaService = citaService;
        this.mascotaService = mascotaService;
        this.catalogoService = catalogoService;
    }

    @GetMapping
    public String pantalla(
            @RequestParam(required = false) Long editar,
            @RequestParam(required = false) Long desactivar,
            Model model) {
        model.addAttribute("paginaActiva", "/citas");
        model.addAttribute("registros", citaService.listar());
        model.addAttribute("registro", citaService.buscar(editar));
        model.addAttribute("confirmar", citaService.buscar(desactivar));
        model.addAttribute("mascotas", mascotaService.listar());
        model.addAttribute("servicios", catalogoService.listar());
        return "citas";
    }

    @PostMapping("/guardar")
    public String guardar(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fecha,
            @RequestParam String hora,
            @RequestParam String motivo,
            @RequestParam Long mascotaId,
            @RequestParam Long servicioId,
            RedirectAttributes redirect) {
        Mascota mascota = mascotaService.buscar(mascotaId);
        Servicio servicio = catalogoService.buscar(servicioId);

        Cita cita = new Cita();
        cita.setFecha(fecha);
        cita.setHora(hora);
        cita.setMotivo(motivo);
        cita.setMascota(mascota);
        cita.setServicio(servicio);
        citaService.guardar(cita);
        redirect.addFlashAttribute("mensaje", "Cita agendada.");
        return "redirect:/citas";
    }

    @PostMapping("/atender")
    public String atender(
            @RequestParam Long id, @RequestParam String diagnostico, RedirectAttributes redirect) {
        citaService.atender(id, diagnostico);
        redirect.addFlashAttribute("mensaje", "Cita marcada como atendida.");
        return "redirect:/citas";
    }

    @PostMapping("/cancelar")
    public String cancelar(@RequestParam Long id, RedirectAttributes redirect) {
        citaService.cancelar(id);
        redirect.addFlashAttribute("mensaje", "Cita cancelada.");
        return "redirect:/citas";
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
        return "redirect:/citas";
    }
}
