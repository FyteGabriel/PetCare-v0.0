package com.petcare.repositorios;

import com.petcare.interfaces.ServicioDAO;
import com.petcare.modelos.Categoria;
import com.petcare.modelos.Servicio;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.stereotype.Repository;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.List;

@Repository
public class ServicioRepository implements ServicioDAO {
    private final JdbcTemplate jdbc;
    private static final String CONSULTA =
            """
SELECT t.*,
       c.id AS categoria_id, c.nombre AS categoria_nombre, c.descripcion AS categoria_descripcion, c.activo AS categoria_activo
FROM servicios t JOIN categorias c ON c.id = t.categoria_id
""";

    public ServicioRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    @Override
    public List<Servicio> listar() {
        return jdbc.query(CONSULTA + " ORDER BY t.id", this::mapear);
    }

    @Override
    public Servicio buscar(Long id) {
        if (id == null) return null;
        List<Servicio> registros = jdbc.query(CONSULTA + " WHERE t.id = ?", this::mapear, id);
        if (registros.isEmpty()) return null;
        return registros.get(0);
    }

    @Override
    public Servicio guardar(Servicio objeto) {
        if (objeto.getId() == null) {
            String sql =
                    "INSERT INTO servicios (nombre, precio, activo, categoria_id, descripcion)"
                            + " VALUES (?, ?, ?, ?, ?)";
            GeneratedKeyHolder clave = new GeneratedKeyHolder();
            jdbc.update(
                    conexion -> {
                        PreparedStatement sentencia =
                                conexion.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
                        sentencia.setObject(1, objeto.getNombre());
                        sentencia.setObject(2, objeto.getPrecio());
                        sentencia.setObject(3, objeto.isActivo());
                        sentencia.setObject(4, objeto.getCategoria().getId());
                        sentencia.setObject(5, objeto.getDescripcion());
                        return sentencia;
                    },
                    clave);
            objeto.setId(clave.getKey().longValue());
        } else {
            jdbc.update(
                    "UPDATE servicios SET nombre = ?, precio = ?, activo = ?, categoria_id = ?,"
                            + " descripcion = ? WHERE id = ?",
                    objeto.getNombre(),
                    objeto.getPrecio(),
                    objeto.isActivo(),
                    objeto.getCategoria().getId(),
                    objeto.getDescripcion(),
                    objeto.getId());
        }
        return objeto;
    }

    @Override
    public long contar() {
        return jdbc.queryForObject("SELECT COUNT(*) FROM servicios", Long.class);
    }

    @Override
    public long contarActivos() {
        return jdbc.queryForObject(
                "SELECT COUNT(*) FROM servicios WHERE activo = true", Long.class);
    }

    private Servicio mapear(ResultSet rs, int fila) throws SQLException {
        Categoria categoria =
                new Categoria(
                        rs.getLong("categoria_id"),
                        rs.getString("categoria_nombre"),
                        rs.getString("categoria_descripcion"),
                        rs.getBoolean("categoria_activo"));
        return new Servicio(
                rs.getLong("id"),
                rs.getString("nombre"),
                rs.getBigDecimal("precio"),
                rs.getBoolean("activo"),
                categoria,
                rs.getString("descripcion"));
    }
}
