package com.petcare.repositorios;

import com.petcare.interfaces.ServicioDAO;
import com.petcare.modelos.Categoria;
import com.petcare.modelos.Servicio;
import org.springframework.dao.support.DataAccessUtils;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

@Repository
public class ServicioRepository implements ServicioDAO {
    private static final String CONSULTA = """
            SELECT s.id, s.nombre, s.precio, s.activo, c.id AS categoria_id, c.nombre AS categoria
            FROM servicios s JOIN categorias c ON c.id = s.categoria_id
            """;
    private final JdbcTemplate jdbc;

    public ServicioRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<Servicio> listar() {
        return jdbc.query(CONSULTA + " ORDER BY s.id", this::mapear);
    }

    public Servicio buscar(long id) {
        return DataAccessUtils.singleResult(jdbc.query(CONSULTA + " WHERE s.id = ?", this::mapear, id));
    }

    public void guardar(Servicio servicio) {
        if (servicio.id() == null) {
            jdbc.update("INSERT INTO servicios (nombre, precio, activo, categoria_id) VALUES (?, ?, true, ?)",
                    servicio.nombre(), servicio.precio(), servicio.categoria().id());
        } else if (jdbc.update("UPDATE servicios SET nombre = ?, precio = ?, categoria_id = ? WHERE id = ?",
                servicio.nombre(), servicio.precio(), servicio.categoria().id(), servicio.id()) == 0) {
            throw new IllegalArgumentException("El servicio ya no existe.");
        }
    }

    public void desactivar(long id) {
        if (jdbc.update("UPDATE servicios SET activo = false WHERE id = ?", id) == 0) {
            throw new IllegalArgumentException("El servicio ya no existe.");
        }
    }

    private Servicio mapear(ResultSet rs, int fila) throws SQLException {
        Categoria categoria = new Categoria(rs.getLong("categoria_id"), rs.getString("categoria"));
        return new Servicio(rs.getLong("id"), rs.getString("nombre"), rs.getBigDecimal("precio"),
                rs.getBoolean("activo"), categoria);
    }
}
