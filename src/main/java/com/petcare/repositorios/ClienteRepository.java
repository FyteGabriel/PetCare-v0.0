package com.petcare.repositorios;

import com.petcare.interfaces.ClienteDAO;
import com.petcare.modelos.Cliente;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.stereotype.Repository;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.List;

@Repository
public class ClienteRepository implements ClienteDAO {
    private final JdbcTemplate jdbc;
    private static final String CONSULTA =
            """
            SELECT t.* FROM clientes t
            """;

    public ClienteRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    @Override
    public List<Cliente> listar() {
        return jdbc.query(CONSULTA + " ORDER BY t.id", this::mapear);
    }

    @Override
    public Cliente buscar(Long id) {
        if (id == null) return null;
        List<Cliente> registros = jdbc.query(CONSULTA + " WHERE t.id = ?", this::mapear, id);
        if (registros.isEmpty()) return null;
        return registros.get(0);
    }

    @Override
    public Cliente guardar(Cliente objeto) {
        if (objeto.getId() == null) {
            String sql =
                    "INSERT INTO clientes (nombres, telefono, correo, vip, activo, apellidos,"
                            + " fecha_registro) VALUES (?, ?, ?, ?, ?, ?, ?)";
            GeneratedKeyHolder clave = new GeneratedKeyHolder();
            jdbc.update(
                    conexion -> {
                        PreparedStatement sentencia =
                                conexion.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
                        sentencia.setObject(1, objeto.getNombre());
                        sentencia.setObject(2, objeto.getTelefono());
                        sentencia.setObject(3, objeto.getCorreo());
                        sentencia.setObject(4, objeto.isVip());
                        sentencia.setObject(5, objeto.isActivo());
                        sentencia.setObject(6, objeto.getApellidos());
                        sentencia.setObject(7, objeto.getFechaRegistro());
                        return sentencia;
                    },
                    clave);
            objeto.setId(clave.getKey().longValue());
        } else {
            jdbc.update(
                    "UPDATE clientes SET nombres = ?, telefono = ?, correo = ?, vip = ?, activo ="
                            + " ?, apellidos = ?, fecha_registro = ? WHERE id = ?",
                    objeto.getNombre(),
                    objeto.getTelefono(),
                    objeto.getCorreo(),
                    objeto.isVip(),
                    objeto.isActivo(),
                    objeto.getApellidos(),
                    objeto.getFechaRegistro(),
                    objeto.getId());
        }
        return objeto;
    }

    @Override
    public long contar() {
        return jdbc.queryForObject("SELECT COUNT(*) FROM clientes", Long.class);
    }

    @Override
    public long contarActivos() {
        return jdbc.queryForObject("SELECT COUNT(*) FROM clientes WHERE activo = true", Long.class);
    }

    @Override
    public boolean existeCorreo(String correo, Long otroId) {
        return jdbc.queryForObject(
                        "SELECT COUNT(*) FROM clientes WHERE LOWER(correo) = LOWER(?) AND id <> ?",
                        Long.class,
                        correo,
                        otroId)
                > 0;
    }

    private Cliente mapear(ResultSet rs, int fila) throws SQLException {
        return new Cliente(
                rs.getLong("id"),
                rs.getString("nombres"),
                rs.getString("telefono"),
                rs.getString("correo"),
                rs.getBoolean("vip"),
                rs.getBoolean("activo"),
                rs.getString("apellidos"),
                rs.getDate("fecha_registro").toLocalDate());
    }
}
