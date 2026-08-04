package com.clinica.repository;

import com.clinica.model.Prontuario;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;

import java.sql.PreparedStatement;
import java.sql.Statement;
import java.util.List;
import java.util.Optional;

@Repository
public class ProntuarioRepository {

    private final JdbcTemplate jdbc;

    public ProntuarioRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    private static final RowMapper<Prontuario> MAPPER = (rs, rowNum) -> {
        Prontuario p = new Prontuario();
        p.setCodigo(rs.getInt("codigo"));
        p.setDescricao(rs.getString("descricao"));
        p.setObservacao(rs.getString("observacao"));
        p.setConsultaCodigo(rs.getInt("consulta_codigo"));
        return p;
    };

    public Optional<Prontuario> findByConsultaCodigo(Integer consultaCodigo) {
        List<Prontuario> result = jdbc.query(
                "SELECT * FROM prontuario WHERE consulta_codigo = ?", MAPPER, consultaCodigo);
        return result.stream().findFirst();
    }

    public Optional<Prontuario> findById(Integer codigo) {
        List<Prontuario> result = jdbc.query("SELECT * FROM prontuario WHERE codigo = ?", MAPPER, codigo);
        return result.stream().findFirst();
    }

    public Prontuario save(Prontuario p) {
        KeyHolder keyHolder = new GeneratedKeyHolder();
        jdbc.update(con -> {
            PreparedStatement ps = con.prepareStatement(
                    "INSERT INTO prontuario (descricao, observacao, consulta_codigo) VALUES (?,?,?)",
                    Statement.RETURN_GENERATED_KEYS);
            ps.setString(1, p.getDescricao());
            ps.setString(2, p.getObservacao());
            ps.setInt(3, p.getConsultaCodigo());
            return ps;
        }, keyHolder);
        p.setCodigo(keyHolder.getKey().intValue());
        return p;
    }
}
