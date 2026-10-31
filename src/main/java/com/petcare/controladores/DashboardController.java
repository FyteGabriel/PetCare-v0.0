package com.petcare.controladores;

import com.petcare.interfaces.CitaService;
import com.petcare.interfaces.ClienteService;
import com.petcare.modelos.Cita;

import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Controller
public class DashboardController {
    private final ClienteService clientes;
    private final CitaService citas;

    public DashboardController(ClienteService clientes, CitaService citas) {
        this.clientes = clientes;
        this.citas = citas;
    }

    @GetMapping("/dashboard")
    public String dashboard(@RequestParam(defaultValue = "7") int dias, Model model) {
        if (dias != 7 && dias != 14 && dias != 30) {
            throw new IllegalArgumentException("Selecciona 7, 14 o 30 días.");
        }
        LocalDate hoy = LocalDate.now(ZoneId.of("America/Lima"));
        List<Cita> lista = citas.listar();
        List<Map<String, Object>> serie = new ArrayList<>();

        for (int i = dias - 1; i >= 0; i--) {
            LocalDate fecha = hoy.minusDays(i);
            long total = 0, atendidas = 0, canceladas = 0, pendientes = 0;
            BigDecimal monto = new BigDecimal("0.00");
            for (Cita cita : lista) {
                if (!fecha.equals(cita.getFecha())) continue;
                total++;
                if ("PROGRAMADA".equals(cita.getEstado())) {
                    pendientes++;
                } else if ("CANCELADA".equals(cita.getEstado())) {
                    canceladas++;
                } else if ("ATENDIDA".equals(cita.getEstado())) {
                    atendidas++;
                    monto = monto.add(cita.getMontoFinal());
                }
            }
            serie.add(
                    Map.of(
                            "fecha",
                            fecha,
                            "registradas",
                            total,
                            "atendidas",
                            atendidas,
                            "canceladas",
                            canceladas,
                            "programadas",
                            pendientes,
                            "ingresos",
                            monto));
        }

        Map<String, String> graficos = new LinkedHashMap<>();
        graficos.put("registradas", "Citas por fecha");
        graficos.put("atendidas", "Citas atendidas");
        graficos.put("canceladas", "Citas canceladas");
        graficos.put("ingresos", "Monto atendido S/");
        graficos.put("programadas", "Citas pendientes");

        Map<String, Object> datosHoy = serie.get(serie.size() - 1);
        model.addAttribute("paginaActiva", "/dashboard");
        model.addAttribute("hoy", hoy);
        model.addAttribute("desde", hoy.minusDays(dias - 1));
        model.addAttribute("dias", dias);
        model.addAttribute("serie", serie);
        model.addAttribute("graficos", graficos);
        model.addAttribute("programadasHoy", datosHoy.get("programadas"));
        model.addAttribute("atendidasHoy", datosHoy.get("atendidas"));
        model.addAttribute("canceladasHoy", datosHoy.get("canceladas"));
        model.addAttribute("ingresosHoy", datosHoy.get("ingresos"));
        model.addAttribute("clientesActivos", clientes.contarActivos());
        return "dashboard";
    }

    @ExceptionHandler({
        IllegalArgumentException.class,
        DataAccessException.class,
        MethodArgumentTypeMismatchException.class
    })
    public String errorFormulario(Exception error, RedirectAttributes redirect) {
        String mensaje =
                error instanceof DataAccessException
                        ? "No se pudieron consultar los datos. Intenta nuevamente."
                        : "Selecciona un periodo de 7, 14 o 30 días.";
        redirect.addFlashAttribute("error", mensaje);
        return "redirect:/dashboard";
    }
}
