package com.petcare.repositorios;

import com.petcare.interfaces.CategoriaDAO;
import com.petcare.modelos.Categoria;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

@Repository
public class CategoriaRepository implements CategoriaDAO {
    private static final String CONSULTA = "SELECT id, nombre, activa FROM categorias";
    private final JdbcTemplate jdbc;

    public CategoriaRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    @Override
    public List<Categoria> listar() {
        return jdbc.query(CONSULTA + " ORDER BY id", this::mapear);
    }

    @Override
    public Categoria buscar(long id) {
        var filas = jdbc.query(CONSULTA + " WHERE id = ?", this::mapear, id);
        return filas.isEmpty() ? null : filas.get(0);
    }

    @Override
    public void guardar(Categoria r) {
        if (r.getId() == null) {
            jdbc.update("INSERT INTO categorias (nombre) VALUES (?)", r.getNombre());
        } else if (jdbc.update("UPDATE categorias SET nombre = ? WHERE id = ?",
                r.getNombre(), r.getId()) == 0) {
            throw new IllegalArgumentException("El registro ya no existe.");
        }
    }

    @Override
    public void eliminar(long id) {
        if (jdbc.update("UPDATE categorias SET activa = false WHERE id = ?", id) == 0) {
            throw new IllegalArgumentException("El registro ya no existe.");
        }
    }

    @Override
    public boolean bloquearActiva(long id) {
        return !jdbc.queryForList("SELECT id FROM categorias WHERE id = ? AND activa = true FOR UPDATE",
                Long.class, id).isEmpty();
    }

    private Categoria mapear(ResultSet rs, int fila) throws SQLException {
        return new Categoria(rs.getLong("id"), rs.getString("nombre"), rs.getBoolean("activa"));
    }
}
