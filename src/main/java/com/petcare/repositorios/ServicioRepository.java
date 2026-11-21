package com.petcare.repositorios;

import com.petcare.interfaces.ServicioDAO;
import com.petcare.modelos.Categoria;
import com.petcare.modelos.Servicio;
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

    @Override
    public List<Servicio> listar() {
        return jdbc.query(CONSULTA + " ORDER BY s.id", this::mapear);
    }

    @Override
    public Servicio buscar(long id) {
        var filas = jdbc.query(CONSULTA + " WHERE s.id = ?", this::mapear, id);
        return filas.isEmpty() ? null : filas.get(0);
    }

    @Override
    public void guardar(Servicio r) {
        if (r.getId() == null) {
            jdbc.update("INSERT INTO servicios (nombre, precio, activo, categoria_id) VALUES (?, ?, true, ?)", r.getNombre(), r.getPrecio(), r.getCategoria().getId());
        } else if (jdbc.update("UPDATE servicios SET nombre = ?, precio = ?, categoria_id = ? WHERE id = ?",
                r.getNombre(), r.getPrecio(), r.getCategoria().getId(), r.getId()) == 0) {
            throw new IllegalArgumentException("El registro ya no existe.");
        }
    }

    @Override
    public void desactivar(long id) {
        if (jdbc.update("UPDATE servicios SET activo = false WHERE id = ?", id) == 0) {
            throw new IllegalArgumentException("El registro ya no existe.");
        }
    }

    @Override
    public boolean bloquear(long id) {
        return !jdbc.queryForList("SELECT id FROM servicios WHERE id = ? FOR UPDATE", Long.class, id).isEmpty();
    }

    @Override
    public boolean nombreOcupado(String nombre, long categoriaId, Long excluirId) {
        return jdbc.queryForObject("""
                SELECT COUNT(*) FROM servicios
                WHERE categoria_id = ? AND LOWER(TRIM(nombre)) = LOWER(TRIM(?))
                  AND (? IS NULL OR id <> ?)
                """, Long.class, categoriaId, nombre, excluirId, excluirId) > 0;
    }

    private Servicio mapear(ResultSet rs, int fila) throws SQLException {
        Categoria categoria = new Categoria(rs.getLong("categoria_id"), rs.getString("categoria"));
        return new Servicio(rs.getLong("id"), rs.getString("nombre"), rs.getBigDecimal("precio"),
                rs.getBoolean("activo"), categoria);
    }
}
