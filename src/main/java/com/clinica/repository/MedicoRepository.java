package com.clinica.repository;

import com.clinica.model.Medico;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class MedicoRepository {

    private final JdbcTemplate jdbc;

    public MedicoRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    private static final RowMapper<Medico> MAPPER = (rs, rowNum) -> new Medico(
            rs.getString("crm"),
            rs.getString("nome"),
            rs.getString("especialidade"),
            rs.getString("contato"),
            rs.getString("senha")
    );

    public List<Medico> findAll() {
        return jdbc.query("SELECT * FROM medico ORDER BY nome", MAPPER);
    }

    public Optional<Medico> findByCrm(String crm) {
        List<Medico> result = jdbc.query("SELECT * FROM medico WHERE crm = ?", MAPPER, crm);
        return result.stream().findFirst();
    }

    public Optional<Medico> findByCrmAndSenha(String crm, String senha) {
        List<Medico> result = jdbc.query(
                "SELECT * FROM medico WHERE crm = ? AND senha = ?", MAPPER, crm, senha);
        return result.stream().findFirst();
    }

    public boolean existsByCrm(String crm) {
        Integer count = jdbc.queryForObject("SELECT COUNT(*) FROM medico WHERE crm = ?", Integer.class, crm);
        return count != null && count > 0;
    }

    public void save(Medico medico) {
        if (existsByCrm(medico.getCrm())) {
            jdbc.update("UPDATE medico SET nome = ?, especialidade = ?, contato = ?, senha = ? WHERE crm = ?",
                    medico.getNome(), medico.getEspecialidade(), medico.getContato(),
                    medico.getSenha(), medico.getCrm());
        } else {
            jdbc.update("INSERT INTO medico (crm, nome, especialidade, contato, senha) VALUES (?,?,?,?,?)",
                    medico.getCrm(), medico.getNome(), medico.getEspecialidade(),
                    medico.getContato(), medico.getSenha());
        }
    }

    public void deleteByCrm(String crm) {
        jdbc.update("DELETE FROM medico WHERE crm = ?", crm);
    }
}
