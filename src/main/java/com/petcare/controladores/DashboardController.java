package com.petcare.controladores;

import com.petcare.interfaces.CitaService;
import com.petcare.interfaces.ClienteService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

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
    private final CitaService citas;
    private final ClienteService clientes;

    public DashboardController(CitaService citas, ClienteService clientes) {
        this.citas = citas;
        this.clientes = clientes;
    }

    @GetMapping("/dashboard")
    public String dashboard(@RequestParam(defaultValue = "false") boolean tablas, Model model) {
        LocalDate hoy = LocalDate.now(ZoneId.of("America/Lima"));
        LocalDate desde = hoy.minusDays(6);

        Map<String, String> metricas = new LinkedHashMap<>();
        metricas.put("citas", "Citas");
        metricas.put("clientes", "Clientes distintos con cita");
        metricas.put("mascotas", "Mascotas distintas atendidas");
        metricas.put("servicios", "Servicios distintos en citas");
        metricas.put("categorias", "Categorías distintas en citas");
        metricas.put("atendidas", "Citas atendidas");
        metricas.put("canceladas", "Citas canceladas");
        metricas.put("monto", "Monto de citas atendidas (S/)");

        Map<String, Map<String, Object>> porFecha = new HashMap<>();
        for (var fila : citas.resumenDiario(desde, hoy)) {
            porFecha.put(fila.get("fecha").toString(), fila);
        }

        var formato = DateTimeFormatter.ofPattern("dd/MM");
        Map<String, Double> maximos = new HashMap<>();
        List<Map<String, Object>> dias = new ArrayList<>();
        for (LocalDate dia = desde; !dia.isAfter(hoy); dia = dia.plusDays(1)) {
            var fila = new LinkedHashMap<String, Object>();
            fila.put("fecha", dia);
            fila.put("programadas", 0);
            for (String campo : metricas.keySet()) fila.put(campo, 0);
            fila.putAll(porFecha.getOrDefault(dia.toString(), Map.of()));
            fila.put("etiqueta", dia.format(formato));
            for (String campo : metricas.keySet()) {
                double valor = ((Number) fila.get(campo)).doubleValue();
                maximos.merge(campo, Math.max(1, valor), Math::max);
            }
            dias.add(fila);
        }

        model.addAttribute("maximos", maximos);
        model.addAttribute("metricas", metricas);
        model.addAttribute("dias", dias);
        model.addAttribute("hoy", dias.get(dias.size() - 1));
        model.addAttribute("totalClientes", clientes.listar().size());
        return tablas ? "componentes/estadisticas" : "dashboard";
    }
}
