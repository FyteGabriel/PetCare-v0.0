package com.petcare.repositorios;

import com.petcare.modelos.Cliente;
import com.petcare.modelos.Mascota;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.sql.ResultSet;
import java.sql.SQLException;

@Repository
public class MascotaRepository extends RepositorioJdbc<Mascota> {
    private static final String CONSULTA = """
            SELECT m.id, m.nombre, m.activo, c.id AS cliente_id, c.nombre AS cliente, c.vip
            FROM mascotas m JOIN clientes c ON c.id = m.cliente_id
            """;
    public MascotaRepository(JdbcTemplate jdbc) {
        super(jdbc, CONSULTA, "m.id", "m.id", MascotaRepository::mapear);
    }

    public void guardar(Mascota r) {
        if (r.id() == null) {
            jdbc.update("INSERT INTO mascotas (nombre, activo, cliente_id) VALUES (?, true, ?)", r.nombre(), r.cliente().id());
        } else {
            actualizar("UPDATE mascotas SET nombre = ? WHERE id = ?",
                r.nombre(), r.id());
        }
    }

    public void desactivar(long id) {
        actualizar("UPDATE mascotas SET activo = false WHERE id = ?", id);
    }

    public boolean bloquear(long id) {
        return !jdbc.queryForList("SELECT id FROM mascotas WHERE id = ? FOR UPDATE", Long.class, id).isEmpty();
    }

    private static Mascota mapear(ResultSet rs, int fila) throws SQLException {
        Cliente cliente = new Cliente(rs.getLong("cliente_id"), rs.getString("cliente"), rs.getBoolean("vip"));
        return new Mascota(rs.getLong("id"), rs.getString("nombre"), rs.getBoolean("activo"), cliente);
    }
}
