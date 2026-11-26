package com.petcare.repositorios;

import com.petcare.interfaces.MascotaDAO;
import com.petcare.modelos.Cliente;
import com.petcare.modelos.Mascota;
import org.springframework.dao.support.DataAccessUtils;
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

    public List<Mascota> listar() {
        return jdbc.query(CONSULTA + " ORDER BY m.id", this::mapear);
    }

    public Mascota buscar(long id) {
        return DataAccessUtils.singleResult(jdbc.query(CONSULTA + " WHERE m.id = ?", this::mapear, id));
    }

    public void guardar(Mascota mascota) {
        if (mascota.id() == null) {
            jdbc.update("INSERT INTO mascotas (nombre, activo, cliente_id) VALUES (?, true, ?)",
                    mascota.nombre(), mascota.cliente().id());
        } else if (jdbc.update("UPDATE mascotas SET nombre = ? WHERE id = ?", mascota.nombre(), mascota.id()) == 0) {
            throw new IllegalArgumentException("La mascota ya no existe.");
        }
    }

    public void desactivar(long id) {
        if (jdbc.update("UPDATE mascotas SET activo = false WHERE id = ?", id) == 0) {
            throw new IllegalArgumentException("La mascota ya no existe.");
        }
    }

    public boolean bloquear(long id) {
        return !jdbc.queryForList("SELECT id FROM mascotas WHERE id = ? FOR UPDATE", Long.class, id).isEmpty();
    }

    private Mascota mapear(ResultSet rs, int fila) throws SQLException {
        Cliente cliente = new Cliente(rs.getLong("cliente_id"), rs.getString("cliente"), rs.getBoolean("vip"));
        return new Mascota(rs.getLong("id"), rs.getString("nombre"), rs.getBoolean("activo"), cliente);
    }
}
