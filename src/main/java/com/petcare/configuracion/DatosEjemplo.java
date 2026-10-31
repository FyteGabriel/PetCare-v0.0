package com.petcare.configuracion;

import com.petcare.interfaces.*;
import com.petcare.modelos.*;

import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.ZoneId;

@Component
@ConditionalOnProperty(
        name = "petcare.datos-ejemplo.enabled",
        havingValue = "true",
        matchIfMissing = true)
public class DatosEjemplo implements ApplicationRunner {
    private final ClienteDAO clientes;
    private final CategoriaDAO categorias;
    private final MascotaDAO mascotas;
    private final ServicioDAO servicios;
    private final CitaDAO citas;
    private boolean cargados;

    public DatosEjemplo(
            ClienteDAO clientes,
            CategoriaDAO categorias,
            MascotaDAO mascotas,
            ServicioDAO servicios,
            CitaDAO citas) {
        this.clientes = clientes;
        this.categorias = categorias;
        this.mascotas = mascotas;
        this.servicios = servicios;
        this.citas = citas;
    }

    public boolean isCargados() {
        return cargados;
    }

    @Override
    @Transactional
    public void run(ApplicationArguments args) {
        if (clientes.contar()
                        + categorias.contar()
                        + mascotas.contar()
                        + servicios.contar()
                        + citas.contar()
                > 0) return;
        LocalDate hoy = LocalDate.now(ZoneId.of("America/Lima"));
        String[] nombre = {
            "Ana Pérez", "Bruno Rojas", "Carla Torres", "Diego López", "Elena Mendoza"
        };
        String[] correos = {
            "ana@example.test",
            "bruno@example.test",
            "carla@example.test",
            "diego@example.test",
            "elena@example.test"
        };
        String[] animales = {"Luna", "Max", "Nala", "Kira", "Coco"};
        String[] categoriasNombres = {
            "Consulta", "Vacunas", "Higiene", "Prevención", "Odontología"
        };
        String[] serviciosNombres = {
            "Consulta general",
            "Vacuna anual",
            "Baño y limpieza",
            "Desparasitación",
            "Revisión dental"
        };
        String[] precios = {"100.00", "80.00", "60.00", "50.00", "120.00"};
        String[] estados = {"PROGRAMADA", "ATENDIDA", "ATENDIDA", "CANCELADA", "PROGRAMADA"};
        int[] dias = {-1, 0, -2, -1, 2};
        for (int i = 0; i < 5; i++) {
            Cliente cliente =
                    clientes.guardar(
                            new Cliente(
                                    null,
                                    nombre[i],
                                    "99911122" + i,
                                    correos[i],
                                    i == 0 || i == 2,
                                    i != 3));
            Categoria categoria =
                    categorias.guardar(new Categoria(null, categoriasNombres[i], true));
            Servicio servicio =
                    servicios.guardar(
                            new Servicio(
                                    null,
                                    serviciosNombres[i],
                                    new BigDecimal(precios[i]),
                                    true,
                                    categoria));
            Mascota mascota =
                    mascotas.guardar(
                            new Mascota(
                                    null,
                                    animales[i],
                                    i % 2 == 0 ? "Gato" : "Perro",
                                    i != 3,
                                    cliente));
            BigDecimal monto = servicio.getPrecio();
            if (cliente.isVip()) monto = monto.multiply(new BigDecimal("0.85"));
            else if (hoy.plusDays(dias[i]).getDayOfWeek().getValue() >= 6)
                monto = monto.multiply(new BigDecimal("0.90"));
            citas.guardar(
                    new Cita(
                            null,
                            hoy.plusDays(dias[i]),
                            (10 + i) + ":00",
                            "Control de " + animales[i],
                            estados[i],
                            mascota,
                            servicio,
                            "ATENDIDA".equals(estados[i]) ? "Control general realizado." : "",
                            monto));
        }
        cargados = true;
    }
}
