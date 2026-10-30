package com.petcare.controladores;

import com.petcare.interfaces.ClienteService;
import com.petcare.modelos.Cliente;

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
@RequestMapping("/clientes")
public class ClienteController {

    private final ClienteService clienteService;

    public ClienteController(ClienteService clienteService) {
        this.clienteService = clienteService;
    }

    @GetMapping
    public String pantalla(
            @RequestParam(required = false) Long editar,
            @RequestParam(required = false) Long desactivar,
            Model model) {
        model.addAttribute("paginaActiva", "/clientes");
        model.addAttribute("registros", clienteService.listar());
        model.addAttribute("registro", clienteService.buscar(editar));
        model.addAttribute("confirmar", clienteService.buscar(desactivar));

        return "clientes";
    }

    @PostMapping("/guardar")
    public String guardar(
            @RequestParam String nombre,
            @RequestParam String apellidos,
            @RequestParam String telefono,
            @RequestParam String correo,
            @RequestParam(defaultValue = "false") boolean vip,
            RedirectAttributes redirect) {

        Cliente cliente = new Cliente();
        cliente.setNombre(nombre);
        cliente.setApellidos(apellidos);
        cliente.setTelefono(telefono);
        cliente.setCorreo(correo);
        cliente.setVip(vip);
        clienteService.guardar(cliente);
        redirect.addFlashAttribute("mensaje", "Cliente registrado.");
        return "redirect:/clientes";
    }

    @PostMapping("/actualizar")
    public String actualizar(
            @RequestParam Long id,
            @RequestParam String nombre,
            @RequestParam String apellidos,
            @RequestParam String telefono,
            @RequestParam String correo,
            @RequestParam(defaultValue = "false") boolean vip,
            RedirectAttributes redirect) {
        Cliente cliente = clienteService.buscar(id);
        if (cliente == null) throw new IllegalArgumentException("El registro ya no existe.");

        cliente.setNombre(nombre);
        cliente.setApellidos(apellidos);
        cliente.setTelefono(telefono);
        cliente.setCorreo(correo);
        cliente.setVip(vip);
        clienteService.guardar(cliente);
        redirect.addFlashAttribute("mensaje", "Cliente actualizado.");
        return "redirect:/clientes";
    }

    @PostMapping("/desactivar")
    public String desactivar(@RequestParam Long id, RedirectAttributes redirect) {
        clienteService.desactivar(id);
        redirect.addFlashAttribute("mensaje", "Cliente desactivado.");
        return "redirect:/clientes";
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
        return "redirect:/clientes";
    }
}
