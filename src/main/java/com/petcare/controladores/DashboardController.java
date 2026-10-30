package com.petcare.controladores;

import com.petcare.interfaces.CitaService;
import com.petcare.interfaces.ClienteService;
import com.petcare.modelos.Cita;
import com.petcare.modelos.Cliente;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.MissingServletRequestParameterException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Controller
public class DashboardController {
    private final ClienteService clientes;
    private final CitaService citas;

    @Value("${petcare.datos-ejemplo.enabled:true}")
    private boolean modoPruebas;

    public DashboardController(ClienteService clientes, CitaService citas) {
        this.clientes = clientes;
        this.citas = citas;
    }

    public String dashboard(Model model) {
        return dashboard(7, model);
    }

    @GetMapping("/dashboard")
    public String dashboard(@RequestParam(defaultValue = "7") int dias, Model model) {
        model.addAttribute("paginaActiva", "/dashboard");
        if (dias != 7 && dias != 14 && dias != 30)
            throw new IllegalArgumentException("Selecciona 7, 14 o 30 días.");
        LocalDate hoy = LocalDate.now(ZoneId.of("America/Lima"));
        List<Cita> lista = citas.listar();
        List<Cliente> propietarios = clientes.listar();
        model.addAttribute("ahora", java.time.LocalDateTime.now(ZoneId.of("America/Lima")));
        model.addAttribute("hoy", hoy);
        model.addAttribute("dias", dias);
        model.addAttribute("desde", hoy.minusDays(dias - 1));
        model.addAttribute("modoPruebas", modoPruebas);
        model.addAttribute("programadasHoy", programadasHoy(lista, hoy));
        model.addAttribute("atendidasHoy", contar(lista, hoy, "ATENDIDA"));
        model.addAttribute("canceladasHoy", contar(lista, hoy, "CANCELADA"));
        model.addAttribute("ingresosHoy", ingresos(lista, hoy));
        model.addAttribute("clientesActivos", clientes.contarActivos());
        model.addAttribute("clientesInactivos", propietarios.size() - clientes.contarActivos());
        List<Cita> pendientes = new ArrayList<>();
        for (Cita cita : lista) {
            if ("PROGRAMADA".equals(cita.getEstado())) pendientes.add(cita);
        }
        pendientes.sort(Comparator.comparing(Cita::getFechaHora));
        if (pendientes.size() > 5) pendientes = pendientes.subList(0, 5);
        model.addAttribute("proximas", pendientes);
        long totalRegistradas = 0, totalAtendidas = 0, totalCanceladas = 0, totalClientes = 0;
        BigDecimal totalIngresos = BigDecimal.ZERO;
        List<Map<String, Object>> serie = new ArrayList<>();
        for (int i = dias - 1; i >= 0; i--) {
            LocalDate dia = hoy.minusDays(i);
            Map<String, Object> fila = new LinkedHashMap<>();
            fila.put("fecha", dia);
            fila.put("registradas", registradas(lista, dia));
            fila.put("atendidas", contar(lista, dia, "ATENDIDA"));
            fila.put("canceladas", contar(lista, dia, "CANCELADA"));
            fila.put("ingresos", ingresos(lista, dia));
            fila.put("clientes", nuevosClientes(propietarios, dia));
            serie.add(fila);
            totalRegistradas += (Long) fila.get("registradas");
            totalAtendidas += (Long) fila.get("atendidas");
            totalCanceladas += (Long) fila.get("canceladas");
            totalClientes += (Long) fila.get("clientes");
            totalIngresos = totalIngresos.add((BigDecimal) fila.get("ingresos"));
        }
        model.addAttribute("serie", serie);
        model.addAttribute("totalRegistradas", totalRegistradas);
        model.addAttribute("totalAtendidas", totalAtendidas);
        model.addAttribute("totalCanceladas", totalCanceladas);
        model.addAttribute("totalClientes", totalClientes);
        model.addAttribute("totalIngresos", totalIngresos);
        return "dashboard";
    }

    private boolean eventoEn(Cita cita, LocalDate dia, String estado) {
        var momento =
                "ATENDIDA".equals(estado) ? cita.getFechaAtencion() : cita.getFechaCancelacion();
        return estado.equals(cita.getEstado())
                && momento != null
                && dia.equals(momento.toLocalDate());
    }

    private long contar(List<Cita> lista, LocalDate dia, String estado) {
        long total = 0;
        for (Cita cita : lista) {
            if (eventoEn(cita, dia, estado)) total++;
        }
        return total;
    }

    private BigDecimal ingresos(List<Cita> lista, LocalDate dia) {
        BigDecimal total = new BigDecimal("0.00");
        for (Cita cita : lista) {
            if (eventoEn(cita, dia, "ATENDIDA")) total = total.add(cita.getMontoFinal());
        }
        return total;
    }

    private long programadasHoy(List<Cita> lista, LocalDate hoy) {
        long total = 0;
        for (Cita cita : lista) {
            if (hoy.equals(cita.getFecha()) && "PROGRAMADA".equals(cita.getEstado())) total++;
        }
        return total;
    }

    private long registradas(List<Cita> lista, LocalDate dia) {
        long total = 0;
        for (Cita cita : lista) {
            if (dia.equals(cita.getFechaRegistro())) total++;
        }
        return total;
    }

    private long nuevosClientes(List<Cliente> lista, LocalDate dia) {
        long total = 0;
        for (Cliente cliente : lista) {
            if (dia.equals(cliente.getFechaRegistro())) total++;
        }
        return total;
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
        return "redirect:/dashboard";
    }
}
