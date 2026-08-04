package com.clinica.repository;

import com.clinica.model.Receituario;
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
public class ReceituarioRepository {

    private final JdbcTemplate jdbc;

    public ReceituarioRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    private static final RowMapper<Receituario> MAPPER = (rs, rowNum) -> {
        Receituario r = new Receituario();
        r.setCodigo(rs.getInt("codigo"));
        r.setObservacao(rs.getString("observacao"));
        r.setProntuarioCodigo(rs.getInt("prontuario_codigo"));
        return r;
    };

    public Optional<Receituario> findByProntuarioCodigo(Integer prontuarioCodigo) {
        List<Receituario> result = jdbc.query(
                "SELECT * FROM receituario WHERE prontuario_codigo = ?", MAPPER, prontuarioCodigo);
        return result.stream().findFirst();
    }

    public Optional<Receituario> findById(Integer codigo) {
        List<Receituario> result = jdbc.query("SELECT * FROM receituario WHERE codigo = ?", MAPPER, codigo);
        return result.stream().findFirst();
    }

    public Receituario save(Receituario r) {
        KeyHolder keyHolder = new GeneratedKeyHolder();
        jdbc.update(con -> {
            PreparedStatement ps = con.prepareStatement(
                    "INSERT INTO receituario (observacao, prontuario_codigo) VALUES (?,?)",
                    Statement.RETURN_GENERATED_KEYS);
            ps.setString(1, r.getObservacao());
            ps.setInt(2, r.getProntuarioCodigo());
            return ps;
        }, keyHolder);
        r.setCodigo(keyHolder.getKey().intValue());
        return r;
    }
}
