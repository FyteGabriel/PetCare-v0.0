package com.petcare.repositorios;

import com.petcare.interfaces.MascotaDAO;
import com.petcare.modelos.Cliente;
import com.petcare.modelos.Mascota;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.stereotype.Repository;

import java.sql.PreparedStatement;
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
       c.id AS cliente_id, c.nombres AS cliente_nombres, c.telefono AS cliente_telefono, c.correo AS cliente_correo, c.vip AS cliente_vip, c.activo AS cliente_activo, c.apellidos AS cliente_apellidos, c.fecha_registro AS cliente_fecha_registro
FROM mascotas t JOIN clientes c ON c.id = t.cliente_id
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
        List<Mascota> registros = jdbc.query(CONSULTA + " WHERE t.id = ?", this::mapear, id);
        if (registros.isEmpty()) return null;
        return registros.get(0);
    }

    @Override
    public Mascota guardar(Mascota objeto) {
        if (objeto.getId() == null) {
            String sql =
                    "INSERT INTO mascotas (nombre, especie, raza, activo, cliente_id,"
                            + " fecha_nacimiento) VALUES (?, ?, ?, ?, ?, ?)";
            GeneratedKeyHolder clave = new GeneratedKeyHolder();
            jdbc.update(
                    conexion -> {
                        PreparedStatement sentencia =
                                conexion.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
                        sentencia.setObject(1, objeto.getNombre());
                        sentencia.setObject(2, objeto.getEspecie());
                        sentencia.setObject(3, objeto.getRaza());
                        sentencia.setObject(4, objeto.isActivo());
                        sentencia.setObject(5, objeto.getCliente().getId());
                        sentencia.setObject(6, objeto.getFechaNacimiento());
                        return sentencia;
                    },
                    clave);
            objeto.setId(clave.getKey().longValue());
        } else {
            jdbc.update(
                    "UPDATE mascotas SET nombre = ?, especie = ?, raza = ?, activo = ?, cliente_id"
                            + " = ?, fecha_nacimiento = ? WHERE id = ?",
                    objeto.getNombre(),
                    objeto.getEspecie(),
                    objeto.getRaza(),
                    objeto.isActivo(),
                    objeto.getCliente().getId(),
                    objeto.getFechaNacimiento(),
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
                        rs.getLong("cliente_id"),
                        rs.getString("cliente_nombres"),
                        rs.getString("cliente_telefono"),
                        rs.getString("cliente_correo"),
                        rs.getBoolean("cliente_vip"),
                        rs.getBoolean("cliente_activo"),
                        rs.getString("cliente_apellidos"),
                        rs.getDate("cliente_fecha_registro").toLocalDate());
        return new Mascota(
                rs.getLong("id"),
                rs.getString("nombre"),
                rs.getString("especie"),
                rs.getString("raza"),
                rs.getBoolean("activo"),
                cliente,
                rs.getDate("fecha_nacimiento").toLocalDate());
    }
}
