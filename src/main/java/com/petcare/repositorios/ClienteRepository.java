package com.petcare.repositorios;

import com.petcare.interfaces.ClienteDAO;
import com.petcare.modelos.Cliente;
import org.springframework.dao.support.DataAccessUtils;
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

    public List<Cliente> listar() {
        return jdbc.query(CONSULTA + " ORDER BY id", this::mapear);
    }

    public Cliente buscar(long id) {
        return DataAccessUtils.singleResult(jdbc.query(CONSULTA + " WHERE id = ?", this::mapear, id));
    }

    public void guardar(Cliente cliente) {
        if (cliente.id() == null) {
            jdbc.update("INSERT INTO clientes (nombre, vip) VALUES (?, ?)", cliente.nombre(), cliente.vip());
        } else if (jdbc.update("UPDATE clientes SET nombre = ?, vip = ? WHERE id = ?",
                cliente.nombre(), cliente.vip(), cliente.id()) == 0) {
            throw new IllegalArgumentException("El cliente ya no existe.");
        }
    }

    public void eliminar(long id) {
        if (jdbc.update("DELETE FROM clientes WHERE id = ?", id) == 0) {
            throw new IllegalArgumentException("El cliente ya no existe.");
        }
    }

    private Cliente mapear(ResultSet rs, int fila) throws SQLException {
        return new Cliente(rs.getLong("id"), rs.getString("nombre"), rs.getBoolean("vip"));
    }
}
