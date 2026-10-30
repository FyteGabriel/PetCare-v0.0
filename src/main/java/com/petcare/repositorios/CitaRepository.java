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

import java.sql.PreparedStatement;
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
                   m.id AS mascota_id,
                   m.nombre AS mascota_nombre,
                   m.especie AS mascota_especie,
                   m.raza AS mascota_raza,
                   m.activo AS mascota_activo,
                   m.fecha_nacimiento AS mascota_fecha_nacimiento,
                   c.id AS cliente_id,
                   c.nombres AS cliente_nombres,
                   c.telefono AS cliente_telefono,
                   c.correo AS cliente_correo,
                   c.vip AS cliente_vip,
                   c.activo AS cliente_activo,
                   c.apellidos AS cliente_apellidos,
                   c.fecha_registro AS cliente_fecha_registro,
                   s.id AS servicio_id,
                   s.nombre AS servicio_nombre,
                   s.precio AS servicio_precio,
                   s.activo AS servicio_activo,
                   s.descripcion AS servicio_descripcion,
                   k.id AS categoria_id,
                   k.nombre AS categoria_nombre,
                   k.descripcion AS categoria_descripcion,
                   k.activo AS categoria_activo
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
        List<Cita> registros = jdbc.query(CONSULTA + " WHERE t.id = ?", this::mapear, id);
        if (registros.isEmpty()) return null;
        return registros.get(0);
    }

    @Override
    public Cita guardar(Cita objeto) {
        if (objeto.getId() == null) {
            String sql =
                    "INSERT INTO citas (fecha_hora, motivo, estado, mascota_id, servicio_id,"
                        + " diagnostico, descuento_pct, monto_final, fecha_registro,"
                        + " fecha_atencion, fecha_cancelacion, horario_reservado) VALUES (?, ?, ?,"
                        + " ?, ?, ?, ?, ?, ?, ?, ?, ?)";
            GeneratedKeyHolder clave = new GeneratedKeyHolder();
            jdbc.update(
                    conexion -> {
                        PreparedStatement sentencia =
                                conexion.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
                        sentencia.setObject(1, objeto.getFechaHora());
                        sentencia.setObject(2, objeto.getMotivo());
                        sentencia.setObject(3, objeto.getEstado());
                        sentencia.setObject(4, objeto.getMascota().getId());
                        sentencia.setObject(5, objeto.getServicio().getId());
                        sentencia.setObject(6, objeto.getDiagnostico());
                        sentencia.setObject(7, objeto.getDescuentoPct());
                        sentencia.setObject(8, objeto.getMontoFinal());
                        sentencia.setObject(9, objeto.getFechaRegistro());
                        sentencia.setObject(10, objeto.getFechaAtencion());
                        sentencia.setObject(11, objeto.getFechaCancelacion());
                        sentencia.setObject(
                                12,
                                "PROGRAMADA".equals(objeto.getEstado())
                                        ? objeto.getFechaHora().toString()
                                        : null);
                        return sentencia;
                    },
                    clave);
            objeto.setId(clave.getKey().longValue());
        } else {
            jdbc.update(
                    "UPDATE citas SET fecha_hora = ?, motivo = ?, estado = ?, mascota_id = ?,"
                        + " servicio_id = ?, diagnostico = ?, descuento_pct = ?, monto_final = ?,"
                        + " fecha_registro = ?, fecha_atencion = ?, fecha_cancelacion = ?,"
                        + " horario_reservado = ? WHERE id = ?",
                    objeto.getFechaHora(),
                    objeto.getMotivo(),
                    objeto.getEstado(),
                    objeto.getMascota().getId(),
                    objeto.getServicio().getId(),
                    objeto.getDiagnostico(),
                    objeto.getDescuentoPct(),
                    objeto.getMontoFinal(),
                    objeto.getFechaRegistro(),
                    objeto.getFechaAtencion(),
                    objeto.getFechaCancelacion(),
                    "PROGRAMADA".equals(objeto.getEstado())
                            ? objeto.getFechaHora().toString()
                            : null,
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
        java.time.LocalDateTime momento = fecha.atTime(java.time.LocalTime.parse(hora));
        return jdbc.queryForObject(
                        "SELECT COUNT(*) FROM citas WHERE fecha_hora = ? AND estado = 'PROGRAMADA'",
                        Long.class,
                        momento)
                > 0;
    }

    @Override
    public int atender(Long id, String diagnostico, java.time.LocalDateTime momento) {
        return jdbc.update(
                "UPDATE citas SET estado = 'ATENDIDA', diagnostico = ?, fecha_atencion = ?,"
                        + " horario_reservado = NULL WHERE id = ? AND estado = 'PROGRAMADA' AND"
                        + " fecha_hora <= ?",
                diagnostico,
                momento,
                id,
                momento);
    }

    @Override
    public int cancelar(Long id, java.time.LocalDateTime momento) {
        return jdbc.update(
                "UPDATE citas SET estado = 'CANCELADA', fecha_cancelacion = ?, horario_reservado ="
                        + " NULL WHERE id = ? AND estado = 'PROGRAMADA'",
                momento,
                id);
    }

    private Cita mapear(ResultSet rs, int fila) throws SQLException {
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
        Mascota mascota =
                new Mascota(
                        rs.getLong("mascota_id"),
                        rs.getString("mascota_nombre"),
                        rs.getString("mascota_especie"),
                        rs.getString("mascota_raza"),
                        rs.getBoolean("mascota_activo"),
                        cliente,
                        rs.getDate("mascota_fecha_nacimiento").toLocalDate());
        Categoria categoria =
                new Categoria(
                        rs.getLong("categoria_id"),
                        rs.getString("categoria_nombre"),
                        rs.getString("categoria_descripcion"),
                        rs.getBoolean("categoria_activo"));
        Servicio servicio =
                new Servicio(
                        rs.getLong("servicio_id"),
                        rs.getString("servicio_nombre"),
                        rs.getBigDecimal("servicio_precio"),
                        rs.getBoolean("servicio_activo"),
                        categoria,
                        rs.getString("servicio_descripcion"));
        java.time.LocalDateTime fechaHora = rs.getTimestamp("fecha_hora").toLocalDateTime();
        java.sql.Timestamp atencion = rs.getTimestamp("fecha_atencion");
        java.sql.Timestamp cancelacion = rs.getTimestamp("fecha_cancelacion");
        return new Cita(
                rs.getLong("id"),
                fechaHora.toLocalDate(),
                fechaHora
                        .toLocalTime()
                        .format(java.time.format.DateTimeFormatter.ofPattern("HH:mm")),
                rs.getString("motivo"),
                rs.getString("estado"),
                mascota,
                servicio,
                rs.getString("diagnostico"),
                rs.getBigDecimal("descuento_pct"),
                rs.getBigDecimal("monto_final"),
                rs.getDate("fecha_registro").toLocalDate(),
                atencion == null ? null : atencion.toLocalDateTime(),
                cancelacion == null ? null : cancelacion.toLocalDateTime());
    }
}
