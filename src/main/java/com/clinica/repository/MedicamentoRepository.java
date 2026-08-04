package com.clinica.repository;

import com.clinica.model.Medicamento;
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
public class MedicamentoRepository {

    private final JdbcTemplate jdbc;

    public MedicamentoRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    private static final RowMapper<Medicamento> MAPPER = (rs, rowNum) -> new Medicamento(
            rs.getInt("codigo"),
            rs.getString("nome"),
            (Integer) rs.getObject("dosagem"),
            rs.getString("tipo_dosagem"),
            rs.getString("descricao"),
            rs.getString("observacao")
    );

    public List<Medicamento> findAll() {
        return jdbc.query("SELECT * FROM medicamento ORDER BY nome", MAPPER);
    }

    public Optional<Medicamento> findById(Integer codigo) {
        List<Medicamento> result = jdbc.query("SELECT * FROM medicamento WHERE codigo = ?", MAPPER, codigo);
        return result.stream().findFirst();
    }

    public Medicamento save(Medicamento m) {
        if (m.getCodigo() != null && findById(m.getCodigo()).isPresent()) {
            jdbc.update("UPDATE medicamento SET nome=?, dosagem=?, tipo_dosagem=?, descricao=?, observacao=? WHERE codigo=?",
                    m.getNome(), m.getDosagem(), m.getTipoDosagem(), m.getDescricao(), m.getObservacao(), m.getCodigo());
            return m;
        } else {
            KeyHolder keyHolder = new GeneratedKeyHolder();
            jdbc.update(con -> {
                PreparedStatement ps = con.prepareStatement(
                        "INSERT INTO medicamento (nome, dosagem, tipo_dosagem, descricao, observacao) VALUES (?,?,?,?,?)",
                        Statement.RETURN_GENERATED_KEYS);
                ps.setString(1, m.getNome());
                if (m.getDosagem() != null) ps.setInt(2, m.getDosagem()); else ps.setNull(2, java.sql.Types.INTEGER);
                ps.setString(3, m.getTipoDosagem());
                ps.setString(4, m.getDescricao());
                ps.setString(5, m.getObservacao());
                return ps;
            }, keyHolder);
            m.setCodigo(keyHolder.getKey().intValue());
            return m;
        }
    }

    public void deleteById(Integer codigo) {
        jdbc.update("DELETE FROM medicamento WHERE codigo = ?", codigo);
    }
}
