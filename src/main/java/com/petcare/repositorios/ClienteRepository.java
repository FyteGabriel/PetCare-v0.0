package com.petcare.repositorios;

import com.petcare.modelos.Cliente;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.sql.ResultSet;
import java.sql.SQLException;

@Repository
public class ClienteRepository extends RepositorioJdbc<Cliente> {
    private static final String CONSULTA = "SELECT id, nombre, vip FROM clientes";

    public ClienteRepository(JdbcTemplate jdbc) {
        super(jdbc, CONSULTA, "id", "id", ClienteRepository::mapear);
    }

    public void guardar(Cliente r) {
        if (r.id() == null) {
            jdbc.update("INSERT INTO clientes (nombre, vip) VALUES (?, ?)", r.nombre(), r.vip());
        } else {
            actualizar("UPDATE clientes SET nombre = ?, vip = ? WHERE id = ?",
                r.nombre(), r.vip(), r.id());
        }
    }

    public void eliminar(long id) {
        actualizar("DELETE FROM clientes WHERE id = ?", id);
    }

    public boolean bloquear(long id) {
        return !jdbc.queryForList("SELECT id FROM clientes WHERE id = ? FOR UPDATE", Long.class, id).isEmpty();
    }

    private static Cliente mapear(ResultSet rs, int fila) throws SQLException {
        return new Cliente(rs.getLong("id"), rs.getString("nombre"), rs.getBoolean("vip"));
    }
}
