package com.petcare.controladores;

import com.petcare.interfaces.CatalogoService;
import com.petcare.interfaces.CitaService;
import com.petcare.interfaces.ClienteService;
import com.petcare.interfaces.MascotaService;
import com.petcare.modelos.Cliente;
import com.petcare.modelos.Servicio;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Controller
public class PortalClienteController {
    private final ClienteService clientes;
    private final MascotaService mascotas;
    private final CitaService citas;
    private final CatalogoService servicios;

    public PortalClienteController(
            ClienteService clientes,
            MascotaService mascotas,
            CitaService citas,
            CatalogoService servicios) {
        this.clientes = clientes;
        this.mascotas = mascotas;
        this.citas = citas;
        this.servicios = servicios;
    }

    @GetMapping("/mi-cuenta")
    public String cuenta(Model model) {
        Cliente cliente =
                clientes.listar().stream()
                        .filter(
                                c ->
                                        c.isActivo()
                                                && "ana@example.test"
                                                        .equalsIgnoreCase(c.getCorreo()))
                        .findFirst()
                        .orElse(null);
        model.addAttribute("paginaActiva", "/mi-cuenta");
        model.addAttribute("cliente", cliente);
        model.addAttribute(
                "servicios", servicios.listar().stream().filter(Servicio::isActivo).toList());
        model.addAttribute(
                "mascotas",
                cliente == null
                        ? List.of()
                        : mascotas.listar().stream()
                                .filter(m -> cliente.getId().equals(m.getCliente().getId()))
                                .toList());
        model.addAttribute(
                "citas",
                cliente == null
                        ? List.of()
                        : citas.listar().stream()
                                .filter(
                                        c ->
                                                cliente.getId()
                                                        .equals(
                                                                c.getMascota()
                                                                        .getCliente()
                                                                        .getId()))
                                .toList());
        return "mi-cuenta";
    }
}
