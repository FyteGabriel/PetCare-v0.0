package com.petcare.repositorios;

import com.petcare.interfaces.MascotaDAO;
import com.petcare.modelos.Cliente;
import com.petcare.modelos.Mascota;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

@Repository
public class MascotaRepository implements MascotaDAO {
    private static final String CONSULTA = """
            SELECT m.id, m.nombre, m.activo, c.id AS cliente_id, c.nombre AS cliente, c.vip
            FROM mascotas m JOIN clientes c ON c.id = m.cliente_id
            """;
    private final JdbcTemplate jdbc;

    public MascotaRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    @Override
    public List<Mascota> listar() {
        return jdbc.query(CONSULTA + " ORDER BY m.id", this::mapear);
    }

    @Override
    public Mascota buscar(long id) {
        var filas = jdbc.query(CONSULTA + " WHERE m.id = ?", this::mapear, id);
        return filas.isEmpty() ? null : filas.get(0);
    }

    @Override
    public void guardar(Mascota r) {
        if (r.getId() == null) {
            jdbc.update("INSERT INTO mascotas (nombre, activo, cliente_id) VALUES (?, true, ?)", r.getNombre(), r.getCliente().getId());
        } else if (jdbc.update("UPDATE mascotas SET nombre = ? WHERE id = ?",
                r.getNombre(), r.getId()) == 0) {
            throw new IllegalArgumentException("El registro ya no existe.");
        }
    }

    @Override
    public void desactivar(long id) {
        if (jdbc.update("UPDATE mascotas SET activo = false WHERE id = ?", id) == 0) {
            throw new IllegalArgumentException("El registro ya no existe.");
        }
    }

    @Override
    public boolean bloquear(long id) {
        return !jdbc.queryForList("SELECT id FROM mascotas WHERE id = ? FOR UPDATE", Long.class, id).isEmpty();
    }

    @Override
    public long contarActivas(long clienteId) {
        return jdbc.queryForObject("SELECT COUNT(*) FROM mascotas WHERE cliente_id = ? AND activo = true",
                Long.class, clienteId);
    }

    private Mascota mapear(ResultSet rs, int fila) throws SQLException {
        Cliente cliente = new Cliente(rs.getLong("cliente_id"), rs.getString("cliente"), rs.getBoolean("vip"));
        return new Mascota(rs.getLong("id"), rs.getString("nombre"), rs.getBoolean("activo"), cliente);
    }
}
