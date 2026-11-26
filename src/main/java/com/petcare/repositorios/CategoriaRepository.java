package com.petcare.repositorios;

import com.petcare.interfaces.CategoriaDAO;
import com.petcare.modelos.Categoria;
import org.springframework.dao.support.DataAccessUtils;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

@Repository
public class CategoriaRepository implements CategoriaDAO {
    private static final String CONSULTA = "SELECT id, nombre FROM categorias";
    private final JdbcTemplate jdbc;

    public CategoriaRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<Categoria> listar() {
        return jdbc.query(CONSULTA + " ORDER BY id", this::mapear);
    }

    public Categoria buscar(long id) {
        return DataAccessUtils.singleResult(jdbc.query(CONSULTA + " WHERE id = ?", this::mapear, id));
    }

    public void guardar(Categoria categoria) {
        if (categoria.id() == null) {
            jdbc.update("INSERT INTO categorias (nombre) VALUES (?)", categoria.nombre());
        } else if (jdbc.update("UPDATE categorias SET nombre = ? WHERE id = ?", categoria.nombre(), categoria.id()) == 0) {
            throw new IllegalArgumentException("La categoría ya no existe.");
        }
    }

    public void eliminar(long id) {
        if (jdbc.update("DELETE FROM categorias WHERE id = ?", id) == 0) {
            throw new IllegalArgumentException("La categoría ya no existe.");
        }
    }

    private Categoria mapear(ResultSet rs, int fila) throws SQLException {
        return new Categoria(rs.getLong("id"), rs.getString("nombre"));
    }
}
