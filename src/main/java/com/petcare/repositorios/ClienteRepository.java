package com.petcare.repositorios;

import com.petcare.interfaces.ClienteDAO;
import com.petcare.modelos.Cliente;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

@Repository
public class ClienteRepository implements ClienteDAO {
    private static final String CONSULTA = "SELECT id, nombre, vip FROM clientes";
    private final JdbcTemplate jdbc;

    public ClienteRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    @Override
    public List<Cliente> listar() {
        return jdbc.query(CONSULTA + " ORDER BY id", this::mapear);
    }

    @Override
    public Cliente buscar(long id) {
        var filas = jdbc.query(CONSULTA + " WHERE id = ?", this::mapear, id);
        return filas.isEmpty() ? null : filas.get(0);
    }

    @Override
    public void guardar(Cliente r) {
        if (r.getId() == null) {
            jdbc.update("INSERT INTO clientes (nombre, vip) VALUES (?, ?)", r.getNombre(), r.isVip());
        } else if (jdbc.update("UPDATE clientes SET nombre = ?, vip = ? WHERE id = ?",
                r.getNombre(), r.isVip(), r.getId()) == 0) {
            throw new IllegalArgumentException("El registro ya no existe.");
        }
    }

    @Override
    public void eliminar(long id) {
        if (jdbc.update("DELETE FROM clientes WHERE id = ?", id) == 0) {
            throw new IllegalArgumentException("El registro ya no existe.");
        }
    }

    @Override
    public boolean bloquear(long id) {
        return !jdbc.queryForList("SELECT id FROM clientes WHERE id = ? FOR UPDATE", Long.class, id).isEmpty();
    }

    private Cliente mapear(ResultSet rs, int fila) throws SQLException {
        return new Cliente(rs.getLong("id"), rs.getString("nombre"), rs.getBoolean("vip"));
    }
}
