package com.petcare.controladores;

import com.petcare.servicios.ClienteService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/clientes")
public class ClienteController extends ControladorCatalogo {
    private final ClienteService clienteService;

    public ClienteController(ClienteService clienteService) {
        super("clientes", clienteService);
        this.clienteService = clienteService;
    }

    @PostMapping("/guardar")
    public String guardar(@RequestParam String nombre, @RequestParam(defaultValue = "false") boolean vip,
                          RedirectAttributes redirect) {
        clienteService.registrar(nombre, vip);
        return confirmar(redirect, "Cliente registrado.");
    }

    @PostMapping("/actualizar")
    public String actualizar(@RequestParam long id, @RequestParam String nombre, @RequestParam(defaultValue = "false") boolean vip,
                             RedirectAttributes redirect) {
        clienteService.actualizar(id, nombre, vip);
        return confirmar(redirect, "Cliente actualizado.");
    }

    @PostMapping("/eliminar")
    public String eliminar(@RequestParam long id, RedirectAttributes redirect) {
        clienteService.eliminar(id);
        return confirmar(redirect, "Cliente eliminado.");
    }
}
