package com.petcare.repositorios;

import com.petcare.interfaces.CitaDAO;
import com.petcare.modelos.Categoria;
import com.petcare.modelos.Cita;
import com.petcare.modelos.Cliente;
import com.petcare.modelos.Mascota;
import com.petcare.modelos.Servicio;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.stereotype.Repository;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.List;

@Repository
public class CitaRepository implements CitaDAO {
    private final JdbcTemplate jdbc;
    private static final String CONSULTA =
            """
SELECT t.*,
       m.id AS m_id,
       m.nombre AS m_nombre,
       m.especie AS m_especie,
       m.activo AS m_activo,
       c.id AS c_id,
       c.nombre AS c_nombre,
       c.telefono AS c_telefono,
       c.correo AS c_correo,
       c.vip AS c_vip,
       c.activo AS c_activo,
       s.id AS s_id,
       s.nombre AS s_nombre,
       s.precio AS s_precio,
       s.activo AS s_activo,
       k.id AS k_id,
       k.nombre AS k_nombre,
       k.activo AS k_activo
FROM citas t
JOIN mascotas m ON m.id = t.mascota_id
JOIN clientes c ON c.id = m.cliente_id
JOIN servicios s ON s.id = t.servicio_id
JOIN categorias k ON k.id = s.categoria_id
""";

    public CitaRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    @Override
    public List<Cita> listar() {
        return jdbc.query(CONSULTA + " ORDER BY t.id", this::mapear);
    }

    @Override
    public Cita buscar(Long id) {
        if (id == null) return null;
        List<Cita> lista = jdbc.query(CONSULTA + " WHERE t.id = ?", this::mapear, id);
        return lista.isEmpty() ? null : lista.get(0);
    }

    @Override
    public Cita guardar(Cita objeto) {
        if (objeto.getId() == null) {
            GeneratedKeyHolder clave = new GeneratedKeyHolder();
            jdbc.update(
                    conexion -> {
                        var sentencia =
                                conexion.prepareStatement(
                                        "INSERT INTO citas (fecha_hora, motivo, estado, mascota_id,"
                                            + " servicio_id, diagnostico, monto_final) VALUES (?,"
                                            + " ?, ?, ?, ?, ?, ?)",
                                        Statement.RETURN_GENERATED_KEYS);
                        sentencia.setObject(1, objeto.getFechaHora());
                        sentencia.setObject(2, objeto.getMotivo());
                        sentencia.setObject(3, objeto.getEstado());
                        sentencia.setObject(4, objeto.getMascota().getId());
                        sentencia.setObject(5, objeto.getServicio().getId());
                        sentencia.setObject(6, objeto.getDiagnostico());
                        sentencia.setObject(7, objeto.getMontoFinal());
                        return sentencia;
                    },
                    clave);
            objeto.setId(clave.getKey().longValue());
        } else {
            jdbc.update(
                    "UPDATE citas SET fecha_hora = ?, motivo = ?, estado = ?, mascota_id = ?,"
                        + " servicio_id = ?, diagnostico = ?, monto_final = ? WHERE id = ?",
                    objeto.getFechaHora(),
                    objeto.getMotivo(),
                    objeto.getEstado(),
                    objeto.getMascota().getId(),
                    objeto.getServicio().getId(),
                    objeto.getDiagnostico(),
                    objeto.getMontoFinal(),
                    objeto.getId());
        }
        return objeto;
    }

    @Override
    public long contar() {
        return jdbc.queryForObject("SELECT COUNT(*) FROM citas", Long.class);
    }

    @Override
    public long contarEstado(String estado) {
        return jdbc.queryForObject(
                "SELECT COUNT(*) FROM citas WHERE estado = ?", Long.class, estado);
    }

    @Override
    public boolean horarioOcupado(java.time.LocalDate fecha, String hora) {
        return jdbc.queryForObject(
                        "SELECT COUNT(*) FROM citas WHERE fecha_hora = ? AND estado = 'PROGRAMADA'",
                        Long.class,
                        fecha.atTime(java.time.LocalTime.parse(hora)))
                > 0;
    }

    @Override
    public int atender(Long id, String diagnostico, java.time.LocalDateTime ahora) {
        return jdbc.update(
                "UPDATE citas SET estado = 'ATENDIDA', diagnostico = ? WHERE id = ? AND estado ="
                    + " 'PROGRAMADA' AND fecha_hora <= ?",
                diagnostico,
                id,
                ahora);
    }

    @Override
    public int cancelar(Long id) {
        return jdbc.update(
                "UPDATE citas SET estado = 'CANCELADA' WHERE id = ? AND estado = 'PROGRAMADA'", id);
    }

    private Cita mapear(ResultSet rs, int fila) throws SQLException {
        Categoria categoria =
                new Categoria(
                        rs.getLong("k_id"), rs.getString("k_nombre"), rs.getBoolean("k_activo"));
        Servicio servicio =
                new Servicio(
                        rs.getLong("s_id"),
                        rs.getString("s_nombre"),
                        rs.getBigDecimal("s_precio"),
                        rs.getBoolean("s_activo"),
                        categoria);
        Cliente cliente =
                new Cliente(
                        rs.getLong("c_id"),
                        rs.getString("c_nombre"),
                        rs.getString("c_telefono"),
                        rs.getString("c_correo"),
                        rs.getBoolean("c_vip"),
                        rs.getBoolean("c_activo"));
        Mascota mascota =
                new Mascota(
                        rs.getLong("m_id"),
                        rs.getString("m_nombre"),
                        rs.getString("m_especie"),
                        rs.getBoolean("m_activo"),
                        cliente);
        var momento = rs.getTimestamp("fecha_hora").toLocalDateTime();
        return new Cita(
                rs.getLong("id"),
                momento.toLocalDate(),
                momento.toLocalTime().toString(),
                rs.getString("motivo"),
                rs.getString("estado"),
                mascota,
                servicio,
                rs.getString("diagnostico"),
                rs.getBigDecimal("monto_final"));
    }
}
