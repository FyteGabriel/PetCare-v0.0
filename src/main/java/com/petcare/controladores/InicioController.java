package com.petcare.controladores;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class InicioController {
    @GetMapping("/")
    public String inicio() {
        return "redirect:/login";
    }

    @GetMapping("/login")
    public String login() {
        return "login";
    }

    @GetMapping("/publicidad")
    public String publicidad() {
        return "publicidad";
    }

    @GetMapping("/contacto")
    public String contacto() {
        return "contacto";
    }

    @PostMapping("/login")
    public String ingresar(@RequestParam String usuario, @RequestParam String clave,
                           HttpServletRequest request, RedirectAttributes redirect) {
        if (!"admin".equals(usuario.trim()) || !"admin".equals(clave)) {
            redirect.addFlashAttribute("error", "Usuario o contraseña incorrectos.");
            return "redirect:/login";
        }
        var session = request.getSession();
        request.changeSessionId();
        session.setAttribute("usuario", "admin");
        return "redirect:/dashboard";
    }

    @PostMapping("/logout")
    public String salir(HttpServletRequest request) {
        var session = request.getSession(false);
        if (session != null) session.invalidate();
        return "redirect:/login";
    }
}
