package com.clinica.repository;

import com.clinica.model.ItemReceituario;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;

import java.sql.PreparedStatement;
import java.sql.Statement;
import java.util.List;

@Repository
public class ItemReceituarioRepository {

    private final JdbcTemplate jdbc;

    public ItemReceituarioRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    private static final String BASE_SELECT =
            "SELECT i.*, med.nome AS medicamento_nome " +
            "FROM item_receituario i " +
            "JOIN medicamento med ON med.codigo = i.medicamento_codigo ";

    private static final RowMapper<ItemReceituario> MAPPER = (rs, rowNum) -> {
        ItemReceituario i = new ItemReceituario();
        i.setCodigo(rs.getInt("codigo"));
        i.setDosagem((Integer) rs.getObject("dosagem"));
        i.setIntervaloEntreDoses((Integer) rs.getObject("intervalo_entre_doses"));
        i.setObservacao(rs.getString("observacao"));
        i.setMedicamentoCodigo(rs.getInt("medicamento_codigo"));
        i.setReceituarioCodigo(rs.getInt("receituario_codigo"));
        i.setMedicamentoNome(rs.getString("medicamento_nome"));
        return i;
    };

    public List<ItemReceituario> findByReceituarioCodigo(Integer receituarioCodigo) {
        return jdbc.query(BASE_SELECT + "WHERE i.receituario_codigo = ?", MAPPER, receituarioCodigo);
    }

    public ItemReceituario save(ItemReceituario item) {
        KeyHolder keyHolder = new GeneratedKeyHolder();
        jdbc.update(con -> {
            PreparedStatement ps = con.prepareStatement(
                    "INSERT INTO item_receituario (dosagem, intervalo_entre_doses, observacao, medicamento_codigo, receituario_codigo) VALUES (?,?,?,?,?)",
                    Statement.RETURN_GENERATED_KEYS);
            if (item.getDosagem() != null) ps.setInt(1, item.getDosagem()); else ps.setNull(1, java.sql.Types.INTEGER);
            if (item.getIntervaloEntreDoses() != null) ps.setInt(2, item.getIntervaloEntreDoses()); else ps.setNull(2, java.sql.Types.INTEGER);
            ps.setString(3, item.getObservacao());
            ps.setInt(4, item.getMedicamentoCodigo());
            ps.setInt(5, item.getReceituarioCodigo());
            return ps;
        }, keyHolder);
        item.setCodigo(keyHolder.getKey().intValue());
        return item;
    }
}
