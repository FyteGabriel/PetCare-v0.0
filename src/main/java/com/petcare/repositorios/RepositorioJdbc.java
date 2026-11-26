package com.petcare.repositorios;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import java.util.List;

public abstract class RepositorioJdbc<T> {
    protected final JdbcTemplate jdbc;
    private final String consulta;
    private final String columnaId;
    private final String orden;
    private final RowMapper<T> mapper;

    protected RepositorioJdbc(JdbcTemplate jdbc, String consulta, String columnaId, String orden, RowMapper<T> mapper) {
        this.jdbc = jdbc;
        this.consulta = consulta;
        this.columnaId = columnaId;
        this.orden = orden;
        this.mapper = mapper;
    }

    public List<T> listar() {
        return jdbc.query(consulta + " ORDER BY " + orden, mapper);
    }

    public T buscar(long id) {
        var filas = jdbc.query(consulta + " WHERE " + columnaId + " = ?", mapper, id);
        return filas.isEmpty() ? null : filas.get(0);
    }

    protected void actualizar(String sql, Object... parametros) {
        if (jdbc.update(sql, parametros) == 0) throw new IllegalArgumentException("El registro ya no existe.");
    }
}
