package com.petcare.repositorios;

import com.petcare.modelos.Categoria;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.sql.ResultSet;
import java.sql.SQLException;

@Repository
public class CategoriaRepository extends RepositorioJdbc<Categoria> {
    private static final String CONSULTA = "SELECT id, nombre, activa FROM categorias";

    public CategoriaRepository(JdbcTemplate jdbc) {
        super(jdbc, CONSULTA, "id", "id", CategoriaRepository::mapear);
    }

    public void guardar(Categoria r) {
        if (r.id() == null) {
            jdbc.update("INSERT INTO categorias (nombre) VALUES (?)", r.nombre());
        } else {
            actualizar("UPDATE categorias SET nombre = ? WHERE id = ?",
                r.nombre(), r.id());
        }
    }

    public void eliminar(long id) {
        actualizar("UPDATE categorias SET activa = false WHERE id = ?", id);
    }

    public boolean bloquearActiva(long id) {
        return !jdbc.queryForList("SELECT id FROM categorias WHERE id = ? AND activa = true FOR UPDATE",
                Long.class, id).isEmpty();
    }

    private static Categoria mapear(ResultSet rs, int fila) throws SQLException {
        return new Categoria(rs.getLong("id"), rs.getString("nombre"), rs.getBoolean("activa"));
    }
}
