package com.clinica.repository;

import com.clinica.model.Paciente;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class PacienteRepository {

    private final JdbcTemplate jdbc;

    public PacienteRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    private static final RowMapper<Paciente> MAPPER = (rs, rowNum) -> new Paciente(
            rs.getString("cpf"),
            rs.getString("nome"),
            rs.getString("endereco"),
            rs.getString("contato"),
            rs.getString("plano_saude")
    );

    public List<Paciente> findAll() {
        return jdbc.query("SELECT * FROM paciente ORDER BY nome", MAPPER);
    }

    public Optional<Paciente> findByCpf(String cpf) {
        List<Paciente> result = jdbc.query("SELECT * FROM paciente WHERE cpf = ?", MAPPER, cpf);
        return result.stream().findFirst();
    }

    public boolean existsByCpf(String cpf) {
        Integer count = jdbc.queryForObject("SELECT COUNT(*) FROM paciente WHERE cpf = ?", Integer.class, cpf);
        return count != null && count > 0;
    }

    public void save(Paciente paciente) {
        if (existsByCpf(paciente.getCpf())) {
            jdbc.update("UPDATE paciente SET nome = ?, endereco = ?, contato = ?, plano_saude = ? WHERE cpf = ?",
                    paciente.getNome(), paciente.getEndereco(), paciente.getContato(),
                    paciente.getPlanoSaude(), paciente.getCpf());
        } else {
            jdbc.update("INSERT INTO paciente (cpf, nome, endereco, contato, plano_saude) VALUES (?,?,?,?,?)",
                    paciente.getCpf(), paciente.getNome(), paciente.getEndereco(),
                    paciente.getContato(), paciente.getPlanoSaude());
        }
    }

    public void deleteByCpf(String cpf) {
        jdbc.update("DELETE FROM paciente WHERE cpf = ?", cpf);
    }
}
