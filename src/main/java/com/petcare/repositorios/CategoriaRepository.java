package com.petcare.repositorios;

import com.petcare.interfaces.CategoriaDAO;
import com.petcare.modelos.Categoria;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.stereotype.Repository;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.List;

@Repository
public class CategoriaRepository implements CategoriaDAO {
    private final JdbcTemplate jdbc;
    private static final String CONSULTA =
            """
SELECT t.*
FROM categorias t
""";

    public CategoriaRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    @Override
    public List<Categoria> listar() {
        return jdbc.query(CONSULTA + " ORDER BY t.id", this::mapear);
    }

    @Override
    public Categoria buscar(Long id) {
        if (id == null) return null;
        List<Categoria> lista = jdbc.query(CONSULTA + " WHERE t.id = ?", this::mapear, id);
        return lista.isEmpty() ? null : lista.get(0);
    }

    @Override
    public Categoria guardar(Categoria objeto) {
        if (objeto.getId() == null) {
            GeneratedKeyHolder clave = new GeneratedKeyHolder();
            jdbc.update(
                    conexion -> {
                        var sentencia =
                                conexion.prepareStatement(
                                        "INSERT INTO categorias (nombre, activo) VALUES (?, ?)",
                                        Statement.RETURN_GENERATED_KEYS);
                        sentencia.setObject(1, objeto.getNombre());
                        sentencia.setObject(2, objeto.isActivo());
                        return sentencia;
                    },
                    clave);
            objeto.setId(clave.getKey().longValue());
        } else {
            jdbc.update(
                    "UPDATE categorias SET nombre = ?, activo = ? WHERE id = ?",
                    objeto.getNombre(),
                    objeto.isActivo(),
                    objeto.getId());
        }
        return objeto;
    }

    @Override
    public long contar() {
        return jdbc.queryForObject("SELECT COUNT(*) FROM categorias", Long.class);
    }

    @Override
    public long contarActivos() {
        return jdbc.queryForObject(
                "SELECT COUNT(*) FROM categorias WHERE activo = true", Long.class);
    }

    private Categoria mapear(ResultSet rs, int fila) throws SQLException {
        return new Categoria(rs.getLong("id"), rs.getString("nombre"), rs.getBoolean("activo"));
    }
}
