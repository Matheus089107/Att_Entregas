package org.example.DAO;

import org.example.model.HistoricoEntrega;
import org.example.util.Conexao;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class HistoricoEntregaDAO {

    public int criar(HistoricoEntrega h) {
        String sql = "INSERT INTO HistoricoEntrega (entrega_id, data_evento, descricao) VALUES (?, ?, ?)";
        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            stmt.setInt(1, h.getEntregaId());
            stmt.setDate(2, Date.valueOf(h.getDataEvento()));
            stmt.setString(3, h.getDescricao());

            int affectedRows = stmt.executeUpdate();
            if (affectedRows == 0) return -1;

            try (ResultSet rs = stmt.getGeneratedKeys()) {
                if (rs.next()) return rs.getInt(1);
            }

        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        return -1;
    }

    public List<HistoricoEntrega> listarPorEntrega(int entregaId) {
        List<HistoricoEntrega> eventos = new ArrayList<>();
        String sql = "SELECT * FROM HistoricoEntrega WHERE entrega_id = ?";
        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, entregaId);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    HistoricoEntrega h = new HistoricoEntrega();
                    h.setId(rs.getInt("id"));
                    h.setEntregaId(rs.getInt("entrega_id"));
                    h.setDataEvento(rs.getDate("data_evento").toLocalDate());
                    h.setDescricao(rs.getString("descricao"));
                    eventos.add(h);
                }
            }

        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        return eventos;
    }
}
