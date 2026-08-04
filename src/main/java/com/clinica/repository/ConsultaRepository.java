package com.clinica.repository;

import com.clinica.model.Consulta;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;

import java.sql.PreparedStatement;
import java.sql.Statement;
import java.sql.Timestamp;
import java.util.List;
import java.util.Optional;

@Repository
public class ConsultaRepository {

    private final JdbcTemplate jdbc;

    public ConsultaRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    private static final String BASE_SELECT =
            "SELECT c.*, m.nome AS medico_nome, p.nome AS paciente_nome, " +
            "       (pr.codigo IS NOT NULL) AS realizada " +
            "FROM consulta c " +
            "JOIN medico m ON m.crm = c.medico_crm " +
            "JOIN paciente p ON p.cpf = c.paciente_cpf " +
            "LEFT JOIN prontuario pr ON pr.consulta_codigo = c.codigo ";

    private static final RowMapper<Consulta> MAPPER = (rs, rowNum) -> {
        Consulta c = new Consulta();
        c.setCodigo(rs.getInt("codigo"));
        Timestamp dh = rs.getTimestamp("data_hora");
        if (dh != null) c.setDataHora(dh.toLocalDateTime());
        Timestamp dhv = rs.getTimestamp("data_hora_volta");
        if (dhv != null) c.setDataHoraVolta(dhv.toLocalDateTime());
        c.setObservacao(rs.getString("observacao"));
        c.setMedicoCrm(rs.getString("medico_crm"));
        c.setPacienteCpf(rs.getString("paciente_cpf"));
        c.setMedicoNome(rs.getString("medico_nome"));
        c.setPacienteNome(rs.getString("paciente_nome"));
        c.setRealizada(rs.getBoolean("realizada"));
        return c;
    };

    public List<Consulta> findAll() {
        return jdbc.query(BASE_SELECT + "ORDER BY c.data_hora DESC", MAPPER);
    }

    public Optional<Consulta> findById(Integer codigo) {
        List<Consulta> result = jdbc.query(BASE_SELECT + "WHERE c.codigo = ?", MAPPER, codigo);
        return result.stream().findFirst();
    }

    public List<Consulta> findPendentesByMedico(String crm) {
        return jdbc.query(BASE_SELECT + "WHERE c.medico_crm = ? AND pr.codigo IS NULL ORDER BY c.data_hora",
                MAPPER, crm);
    }

    public List<Consulta> findRealizadasByMedico(String crm) {
        return jdbc.query(BASE_SELECT + "WHERE c.medico_crm = ? AND pr.codigo IS NOT NULL ORDER BY c.data_hora DESC",
                MAPPER, crm);
    }

    public Consulta save(Consulta c) {
        KeyHolder keyHolder = new GeneratedKeyHolder();
        jdbc.update(con -> {
            PreparedStatement ps = con.prepareStatement(
                    "INSERT INTO consulta (data_hora, data_hora_volta, observacao, medico_crm, paciente_cpf) VALUES (?,?,?,?,?)",
                    Statement.RETURN_GENERATED_KEYS);
            ps.setTimestamp(1, Timestamp.valueOf(c.getDataHora()));
            if (c.getDataHoraVolta() != null) {
                ps.setTimestamp(2, Timestamp.valueOf(c.getDataHoraVolta()));
            } else {
                ps.setNull(2, java.sql.Types.TIMESTAMP);
            }
            ps.setString(3, c.getObservacao());
            ps.setString(4, c.getMedicoCrm());
            ps.setString(5, c.getPacienteCpf());
            return ps;
        }, keyHolder);
        c.setCodigo(keyHolder.getKey().intValue());
        return c;
    }
}
