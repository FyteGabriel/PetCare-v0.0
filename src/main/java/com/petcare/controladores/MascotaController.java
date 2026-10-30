package com.petcare.controladores;

import com.petcare.interfaces.ClienteService;
import com.petcare.interfaces.MascotaService;
import com.petcare.modelos.Cliente;
import com.petcare.modelos.Mascota;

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
@RequestMapping("/mascotas")
public class MascotaController {

    private final MascotaService mascotaService;
    private final ClienteService clienteService;

    public MascotaController(MascotaService mascotaService, ClienteService clienteService) {
        this.mascotaService = mascotaService;
        this.clienteService = clienteService;
    }

    @GetMapping
    public String pantalla(
            @RequestParam(required = false) Long editar,
            @RequestParam(required = false) Long desactivar,
            Model model) {
        model.addAttribute("paginaActiva", "/mascotas");
        model.addAttribute("registros", mascotaService.listar());
        model.addAttribute("registro", mascotaService.buscar(editar));
        model.addAttribute("confirmar", mascotaService.buscar(desactivar));
        model.addAttribute("clientes", clienteService.listar());
        return "mascotas";
    }

    @PostMapping("/guardar")
    public String guardar(
            @RequestParam String nombre,
            @RequestParam
                    @org.springframework.format.annotation.DateTimeFormat(
                            iso = org.springframework.format.annotation.DateTimeFormat.ISO.DATE)
                    java.time.LocalDate fechaNacimiento,
            @RequestParam String especie,
            @RequestParam String raza,
            @RequestParam Long clienteId,
            RedirectAttributes redirect) {
        Cliente cliente = clienteService.buscar(clienteId);

        Mascota mascota = new Mascota();
        mascota.setNombre(nombre);
        mascota.setFechaNacimiento(fechaNacimiento);
        mascota.setEspecie(especie);
        mascota.setRaza(raza);
        mascota.setCliente(cliente);
        mascotaService.guardar(mascota);
        redirect.addFlashAttribute("mensaje", "Mascota registrada.");
        return "redirect:/mascotas";
    }

    @PostMapping("/actualizar")
    public String actualizar(
            @RequestParam Long id,
            @RequestParam String nombre,
            @RequestParam
                    @org.springframework.format.annotation.DateTimeFormat(
                            iso = org.springframework.format.annotation.DateTimeFormat.ISO.DATE)
                    java.time.LocalDate fechaNacimiento,
            @RequestParam String especie,
            @RequestParam String raza,
            @RequestParam Long clienteId,
            RedirectAttributes redirect) {
        Mascota mascota = mascotaService.buscar(id);
        if (mascota == null) throw new IllegalArgumentException("El registro ya no existe.");
        Cliente cliente = clienteService.buscar(clienteId);

        mascota.setNombre(nombre);
        mascota.setFechaNacimiento(fechaNacimiento);
        mascota.setEspecie(especie);
        mascota.setRaza(raza);
        mascota.setCliente(cliente);
        mascotaService.guardar(mascota);
        redirect.addFlashAttribute("mensaje", "Mascota actualizada.");
        return "redirect:/mascotas";
    }

    @PostMapping("/desactivar")
    public String desactivar(@RequestParam Long id, RedirectAttributes redirect) {
        mascotaService.desactivar(id);
        redirect.addFlashAttribute("mensaje", "Mascota desactivada.");
        return "redirect:/mascotas";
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
        return "redirect:/mascotas";
    }
}
