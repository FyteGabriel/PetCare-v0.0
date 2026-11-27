package com.petcare.configuracion;

import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.core.io.ClassPathResource;
import org.springframework.jdbc.core.ConnectionCallback;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.datasource.init.ResourceDatabasePopulator;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
@ConditionalOnProperty(name = "petcare.datos-ejemplo.enabled", havingValue = "true")
public class DatosEjemplo implements ApplicationRunner {
    private final JdbcTemplate jdbc;

    public DatosEjemplo(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    @Override
    @Transactional
    public void run(ApplicationArguments args) {
        long registros = jdbc.queryForObject("""
                SELECT (SELECT COUNT(*) FROM clientes) + (SELECT COUNT(*) FROM categorias)
                     + (SELECT COUNT(*) FROM mascotas) + (SELECT COUNT(*) FROM servicios)
                     + (SELECT COUNT(*) FROM citas)
                """, Long.class);
        if (registros != 0) return;

        var datos = new ResourceDatabasePopulator(new ClassPathResource("ejemplos.sql"));
        datos.setSqlScriptEncoding("UTF-8");
        jdbc.execute((ConnectionCallback<Void>) conexion -> {
            datos.populate(conexion);
            return null;
        });
    }
}
