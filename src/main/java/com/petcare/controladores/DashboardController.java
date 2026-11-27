package com.petcare.controladores;

import com.petcare.interfaces.CitaService;
import com.petcare.interfaces.ClienteService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.time.LocalDate;
import java.time.ZoneId;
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
    public String dashboard(Model model) {
        LocalDate hoy = LocalDate.now(ZoneId.of("America/Lima"));
        LocalDate desde = hoy.minusDays(6);

        Map<String, String> graficos = new LinkedHashMap<>();
        graficos.put("citas", "Citas");
        graficos.put("clientes", "Clientes distintos con cita");
        graficos.put("mascotas", "Mascotas distintas atendidas");
        graficos.put("servicios", "Servicios distintos en citas");
        graficos.put("categorias", "Categorías distintas en citas");
        graficos.put("atendidas", "Citas atendidas");
        graficos.put("canceladas", "Citas canceladas");
        graficos.put("monto", "Monto de citas atendidas (S/)");

        Map<String, Map<String, Object>> porFecha = new HashMap<>();
        for (var fila : citas.resumenDiario(desde, hoy)) {
            porFecha.put(fila.get("fecha").toString(), fila);
        }

        List<Map<String, Object>> dias = new ArrayList<>();
        for (LocalDate dia = desde; !dia.isAfter(hoy); dia = dia.plusDays(1)) {
            var fila = new LinkedHashMap<String, Object>();
            fila.put("fecha", dia);
            fila.put("programadas", 0);
            for (String campo : graficos.keySet()) fila.put(campo, 0);
            fila.putAll(porFecha.getOrDefault(dia.toString(), Map.of()));
            dias.add(fila);
        }

        model.addAttribute("graficos", graficos);
        model.addAttribute("dias", dias);
        model.addAttribute("hoy", dias.get(dias.size() - 1));
        model.addAttribute("totalClientes", clientes.listar().size());
        return "dashboard";
    }
}
