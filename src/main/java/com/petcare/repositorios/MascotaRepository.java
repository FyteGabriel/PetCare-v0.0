package com.petcare.repositorios;

import com.petcare.interfaces.MascotaDAO;
import com.petcare.modelos.Cliente;
import com.petcare.modelos.Mascota;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.stereotype.Repository;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.List;

@Repository
public class MascotaRepository implements MascotaDAO {
    private final JdbcTemplate jdbc;
    private static final String CONSULTA =
            """
SELECT t.*,
       c.id AS c_id,
       c.nombre AS c_nombre,
       c.telefono AS c_telefono,
       c.correo AS c_correo,
       c.vip AS c_vip,
       c.activo AS c_activo
FROM mascotas t
JOIN clientes c ON c.id = t.cliente_id
""";

    public MascotaRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    @Override
    public List<Mascota> listar() {
        return jdbc.query(CONSULTA + " ORDER BY t.id", this::mapear);
    }

    @Override
    public Mascota buscar(Long id) {
        if (id == null) return null;
        List<Mascota> lista = jdbc.query(CONSULTA + " WHERE t.id = ?", this::mapear, id);
        return lista.isEmpty() ? null : lista.get(0);
    }

    @Override
    public Mascota guardar(Mascota objeto) {
        if (objeto.getId() == null) {
            GeneratedKeyHolder clave = new GeneratedKeyHolder();
            jdbc.update(
                    conexion -> {
                        var sentencia =
                                conexion.prepareStatement(
                                        "INSERT INTO mascotas (nombre, especie, activo, cliente_id)"
                                            + " VALUES (?, ?, ?, ?)",
                                        Statement.RETURN_GENERATED_KEYS);
                        sentencia.setObject(1, objeto.getNombre());
                        sentencia.setObject(2, objeto.getEspecie());
                        sentencia.setObject(3, objeto.isActivo());
                        sentencia.setObject(4, objeto.getCliente().getId());
                        return sentencia;
                    },
                    clave);
            objeto.setId(clave.getKey().longValue());
        } else {
            jdbc.update(
                    "UPDATE mascotas SET nombre = ?, especie = ?, activo = ?, cliente_id = ? WHERE"
                        + " id = ?",
                    objeto.getNombre(),
                    objeto.getEspecie(),
                    objeto.isActivo(),
                    objeto.getCliente().getId(),
                    objeto.getId());
        }
        return objeto;
    }

    @Override
    public long contar() {
        return jdbc.queryForObject("SELECT COUNT(*) FROM mascotas", Long.class);
    }

    @Override
    public long contarActivos() {
        return jdbc.queryForObject("SELECT COUNT(*) FROM mascotas WHERE activo = true", Long.class);
    }

    private Mascota mapear(ResultSet rs, int fila) throws SQLException {
        Cliente cliente =
                new Cliente(
                        rs.getLong("c_id"),
                        rs.getString("c_nombre"),
                        rs.getString("c_telefono"),
                        rs.getString("c_correo"),
                        rs.getBoolean("c_vip"),
                        rs.getBoolean("c_activo"));
        return new Mascota(
                rs.getLong("id"),
                rs.getString("nombre"),
                rs.getString("especie"),
                rs.getBoolean("activo"),
                cliente);
    }
}
