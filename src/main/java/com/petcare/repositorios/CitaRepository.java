package com.petcare.repositorios;

import com.petcare.interfaces.CitaDAO;
import com.petcare.modelos.Categoria;
import com.petcare.modelos.Cita;
import com.petcare.modelos.Cliente;
import com.petcare.modelos.Mascota;
import com.petcare.modelos.Servicio;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@Repository
public class CitaRepository implements CitaDAO {
    private static final String CONSULTA = """
            SELECT a.id, a.fecha_hora, a.estado, a.diagnostico, a.monto_final,
                   m.id AS mascota_id, m.nombre AS mascota, m.activo AS mascota_activa,
                   c.id AS cliente_id, c.nombre AS cliente, c.vip,
                   s.id AS servicio_id, s.nombre AS servicio, s.precio, s.activo AS servicio_activo,
                   k.id AS categoria_id, k.nombre AS categoria
            FROM citas a
            JOIN mascotas m ON m.id = a.mascota_id
            JOIN clientes c ON c.id = m.cliente_id
            JOIN servicios s ON s.id = a.servicio_id
            JOIN categorias k ON k.id = s.categoria_id
            """;

    private final JdbcTemplate jdbc;

    public CitaRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    @Override
    public List<Cita> listar() {
        return jdbc.query(CONSULTA + " ORDER BY a.fecha_hora DESC, a.id DESC", this::mapear);
    }

    @Override
    public Cita buscar(long id) {
        var filas = jdbc.query(CONSULTA + " WHERE a.id = ?", this::mapear, id);
        return filas.isEmpty() ? null : filas.get(0);
    }

    @Override
    public void guardar(Cita cita) {
        jdbc.update("""
                INSERT INTO citas (mascota_id, servicio_id, fecha_hora, estado, diagnostico, monto_final)
                VALUES (?, ?, ?, ?, ?, ?)
                """, cita.getMascota().getId(), cita.getServicio().getId(), cita.getFechaHora(),
                cita.getEstado(), cita.getDiagnostico(), cita.getMontoFinal());
    }

    @Override
    public boolean turnoOcupado(LocalDateTime turno) {
        return jdbc.queryForObject("SELECT COUNT(*) FROM citas WHERE turno_ocupado = ?", Long.class, turno) > 0;
    }

    @Override
    public boolean tienePendientes(long mascotaId) {
        return jdbc.queryForObject("""
                SELECT COUNT(*) FROM citas WHERE mascota_id = ? AND estado = 'PROGRAMADA'
                """, Long.class, mascotaId) > 0;
    }

    @Override
    public boolean tienePendiente(long mascotaId, long servicioId) {
        return jdbc.queryForObject("""
                SELECT COUNT(*) FROM citas WHERE mascota_id = ? AND servicio_id = ? AND estado = 'PROGRAMADA'
                """, Long.class, mascotaId, servicioId) > 0;
    }

    @Override
    public boolean tieneReservasVigentes(long clienteId) {
        return jdbc.queryForObject("""
                SELECT COUNT(*) FROM citas a JOIN mascotas m ON m.id = a.mascota_id
                WHERE m.cliente_id = ? AND a.estado IN ('PROGRAMADA', 'ATENDIDA')
                """, Long.class, clienteId) > 0;
    }

    @Override
    public long contarAtencionesConCosto(long clienteId) {
        return jdbc.queryForObject("""
                SELECT COUNT(*) FROM citas a JOIN mascotas m ON m.id = a.mascota_id
                WHERE m.cliente_id = ? AND a.estado = 'ATENDIDA' AND a.monto_final > 0
                """, Long.class, clienteId);
    }

    @Override
    public long contarControlesBonificados(long clienteId) {
        return jdbc.queryForObject("""
                SELECT COUNT(*) FROM citas a JOIN mascotas m ON m.id = a.mascota_id
                WHERE m.cliente_id = ? AND a.estado IN ('PROGRAMADA', 'ATENDIDA')
                  AND a.monto_final = 0
                """, Long.class, clienteId);
    }

    @Override
    public int atender(long id, String diagnostico) {
        return jdbc.update("""
                UPDATE citas SET estado = 'ATENDIDA', diagnostico = ? WHERE id = ? AND estado = 'PROGRAMADA'
                """, diagnostico, id);
    }

    @Override
    public int cancelar(long id) {
        return jdbc.update("UPDATE citas SET estado = 'CANCELADA' WHERE id = ? AND estado = 'PROGRAMADA'", id);
    }

    @Override
    public List<Map<String, Object>> resumenDiario(LocalDate desde, LocalDate hasta) {
        return jdbc.queryForList("""
                SELECT DATE(a.fecha_hora) AS fecha, COUNT(*) AS citas,
                       SUM(a.estado = 'PROGRAMADA') AS programadas,
                       SUM(a.estado = 'ATENDIDA') AS atendidas,
                       SUM(a.estado = 'CANCELADA') AS canceladas,
                       SUM(CASE WHEN a.estado = 'ATENDIDA' THEN a.monto_final ELSE 0 END) AS monto,
                       COUNT(DISTINCT CASE WHEN a.estado = 'ATENDIDA' THEN a.mascota_id END) AS mascotas,
                       COUNT(DISTINCT m.cliente_id) AS clientes,
                       COUNT(DISTINCT a.servicio_id) AS servicios,
                       COUNT(DISTINCT s.categoria_id) AS categorias
                FROM citas a
                JOIN mascotas m ON m.id = a.mascota_id
                JOIN servicios s ON s.id = a.servicio_id
                WHERE a.fecha_hora >= ? AND a.fecha_hora < ?
                GROUP BY DATE(a.fecha_hora) ORDER BY fecha
                """, desde.atStartOfDay(), hasta.plusDays(1).atStartOfDay());
    }

    private Cita mapear(ResultSet rs, int fila) throws SQLException {
        Cliente cliente = new Cliente(rs.getLong("cliente_id"), rs.getString("cliente"), rs.getBoolean("vip"));
        Mascota mascota = new Mascota(rs.getLong("mascota_id"), rs.getString("mascota"),
                rs.getBoolean("mascota_activa"), cliente);
        Categoria categoria = new Categoria(rs.getLong("categoria_id"), rs.getString("categoria"));
        Servicio servicio = new Servicio(rs.getLong("servicio_id"), rs.getString("servicio"),
                rs.getBigDecimal("precio"), rs.getBoolean("servicio_activo"), categoria);
        return new Cita(rs.getLong("id"), rs.getObject("fecha_hora", LocalDateTime.class),
                rs.getString("estado"), rs.getString("diagnostico"), rs.getBigDecimal("monto_final"),
                mascota, servicio);
    }
}
