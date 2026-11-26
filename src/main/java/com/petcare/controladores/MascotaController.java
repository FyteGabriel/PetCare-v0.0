package com.petcare.controladores;

import com.petcare.servicios.MascotaService;
import com.petcare.servicios.ClienteService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/mascotas")
public class MascotaController extends ControladorCatalogo {
    private final MascotaService mascotaService;
    private final ClienteService clientes;

    public MascotaController(MascotaService mascotaService, ClienteService clientes) {
        super("mascotas", mascotaService);
        this.mascotaService = mascotaService;
        this.clientes = clientes;
    }

    @Override
    protected void cargarOpciones(Model model) {
        model.addAttribute("clientes", clientes.listar());
    }

    @PostMapping("/guardar")
    public String guardar(@RequestParam String nombre, @RequestParam long clienteId,
                          RedirectAttributes redirect) {
        mascotaService.registrar(nombre, clienteId);
        return confirmar(redirect, "Mascota registrada.");
    }

    @PostMapping("/actualizar")
    public String actualizar(@RequestParam long id, @RequestParam String nombre,
                             RedirectAttributes redirect) {
        mascotaService.actualizar(id, nombre);
        return confirmar(redirect, "Mascota actualizada.");
    }

    @PostMapping("/desactivar")
    public String desactivar(@RequestParam long id, RedirectAttributes redirect) {
        mascotaService.desactivar(id);
        return confirmar(redirect, "Mascota desactivada.");
    }
}
