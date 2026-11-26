package com.petcare.repositorios;

import com.petcare.modelos.Categoria;
import com.petcare.modelos.Servicio;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.sql.ResultSet;
import java.sql.SQLException;

@Repository
public class ServicioRepository extends RepositorioJdbc<Servicio> {
    private static final String CONSULTA = """
            SELECT s.id, s.nombre, s.precio, s.activo, c.id AS categoria_id, c.nombre AS categoria, c.activa AS categoria_activa
            FROM servicios s JOIN categorias c ON c.id = s.categoria_id
            """;
    public ServicioRepository(JdbcTemplate jdbc) {
        super(jdbc, CONSULTA, "s.id", "s.id", ServicioRepository::mapear);
    }

    public void guardar(Servicio r) {
        if (r.id() == null) {
            jdbc.update("INSERT INTO servicios (nombre, precio, activo, categoria_id) VALUES (?, ?, true, ?)", r.nombre(), r.precio(), r.categoria().id());
        } else {
            actualizar("UPDATE servicios SET nombre = ?, precio = ?, categoria_id = ? WHERE id = ?",
                r.nombre(), r.precio(), r.categoria().id(), r.id());
        }
    }

    public void desactivar(long id) {
        actualizar("UPDATE servicios SET activo = false WHERE id = ?", id);
    }

    public boolean bloquear(long id) {
        return !jdbc.queryForList("SELECT id FROM servicios WHERE id = ? FOR UPDATE", Long.class, id).isEmpty();
    }

    private static Servicio mapear(ResultSet rs, int fila) throws SQLException {
        Categoria categoria = new Categoria(rs.getLong("categoria_id"), rs.getString("categoria"), rs.getBoolean("categoria_activa"));
        return new Servicio(rs.getLong("id"), rs.getString("nombre"), rs.getBigDecimal("precio"),
                rs.getBoolean("activo"), categoria);
    }
}
