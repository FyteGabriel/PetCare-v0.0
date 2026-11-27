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
import java.util.*;

@Controller
public class DashboardController {
    private static final List<Map.Entry<String, String>> METRICAS = List.of(
            Map.entry("citas", "Citas"),
            Map.entry("clientes", "Clientes con cita"),
            Map.entry("mascotas", "Mascotas atendidas"),
            Map.entry("servicios", "Servicios en citas"),
            Map.entry("categorias", "Categorías en citas"),
            Map.entry("atendidas", "Citas atendidas"),
            Map.entry("canceladas", "Citas canceladas"),
            Map.entry("monto", "Monto atendido (S/)")
    );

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

        Map<String, Map<String, Object>> porFecha = new HashMap<>();
        for (var fila : citas.resumenDiario(desde, hoy)) porFecha.put(fila.get("fecha").toString(), fila);

        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM");
        List<Map<String, Object>> dias = new ArrayList<>();
        for (LocalDate d = desde; !d.isAfter(hoy); d = d.plusDays(1)) {
            Map<String, Object> fila = new HashMap<>(Map.of("etiqueta", d.format(fmt), "programadas", 0));
            METRICAS.forEach(m -> fila.put(m.getKey(), 0));
            fila.putAll(porFecha.getOrDefault(d.toString(), Map.of()));
            dias.add(fila);
        }

        List<Map<String, Object>> graficos = new ArrayList<>();
        for (var e : METRICAS) {
            double max = dias.stream().mapToDouble(d -> ((Number) d.get(e.getKey())).doubleValue()).max().orElse(1);
            if (max < 1) max = 1;
            List<Map<String, Object>> puntos = new ArrayList<>();
            List<String> coords = new ArrayList<>();
            for (int i = 0; i < dias.size(); i++) {
                Number v = (Number) dias.get(i).get(e.getKey());
                double x = 28 + i * 50, y = 98 - 71 * v.doubleValue() / max;
                coords.add(String.format(Locale.US, "%.1f,%.1f", x, y));
                puntos.add(Map.of("x", x, "y", y, "valor", v, "etiqueta", dias.get(i).get("etiqueta")));
            }
            graficos.add(Map.of("titulo", e.getValue(), "linea", String.join(" ", coords), "puntos", puntos));
        }

        model.addAttribute("graficos", graficos);
        model.addAttribute("hoy", dias.get(dias.size() - 1));
        model.addAttribute("totalClientes", clientes.listar().size());
        return tablas ? "componentes/estadisticas" : "dashboard";
    }
}
