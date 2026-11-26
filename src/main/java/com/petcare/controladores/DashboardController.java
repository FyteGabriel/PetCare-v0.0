package com.petcare.controladores;

import com.petcare.interfaces.CitaService;
import com.petcare.interfaces.ClienteService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.time.LocalDate;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Controller
public class DashboardController {
    private static final Map<String, String> METRICAS = new LinkedHashMap<>();
    static {
        METRICAS.put("citas", "Citas");
        METRICAS.put("clientes", "Clientes con cita");
        METRICAS.put("mascotas", "Mascotas atendidas");
        METRICAS.put("servicios", "Servicios en citas");
        METRICAS.put("categorias", "Categorías en citas");
        METRICAS.put("atendidas", "Citas atendidas");
        METRICAS.put("canceladas", "Citas canceladas");
        METRICAS.put("monto", "Monto atendido (S/)");
    }

    private final CitaService citas;
    private final ClienteService clientes;

    public DashboardController(CitaService citas, ClienteService clientes) {
        this.citas = citas;
        this.clientes = clientes;
    }

    @GetMapping("/dashboard")
    public String dashboard(Model model) {
        LocalDate hoy = LocalDate.now(ZoneId.of("America/Lima"));
        LocalDate desde = hoy.minusDays(6);

        Map<String, Map<String, Object>> porFecha = new HashMap<>();
        for (var fila : citas.resumenDiario(desde, hoy)) {
            porFecha.put(fila.get("fecha").toString(), fila);
        }

        DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM");
        List<Map<String, Object>> dias = new ArrayList<>();
        for (LocalDate dia = desde; !dia.isAfter(hoy); dia = dia.plusDays(1)) {
            Map<String, Object> fila = new LinkedHashMap<>();
            fila.put("etiqueta", dia.format(formato));
            fila.put("programadas", 0);
            METRICAS.keySet().forEach(k -> fila.put(k, 0));
            fila.putAll(porFecha.getOrDefault(dia.toString(), Map.of()));
            dias.add(fila);
        }

        model.addAttribute("metricas", METRICAS);
        model.addAttribute("dias", dias);
        model.addAttribute("hoy", dias.get(dias.size() - 1));
        model.addAttribute("totalClientes", clientes.listar().size());
        return "dashboard";
    }
}
