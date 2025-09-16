package org.example.DAO;

import org.example.model.Motorista;
import org.example.util.Conexao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MotoristaDAO {

    public int criar(Motorista m) {
        String sql = "INSERT INTO Motorista (nome, cnh, veiculo, cidade_base) VALUES (?, ?, ?, ?)";
        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            stmt.setString(1, m.getNome());
            stmt.setString(2, m.getCnh());
            stmt.setString(3, m.getVeiculo());
            stmt.setString(4, m.getCidade_base());

            int affectedRows = stmt.executeUpdate();
            if (affectedRows == 0) return -1;

            try (ResultSet rs = stmt.getGeneratedKeys()) {
                if (rs.next()) return rs.getInt(1);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return -1;
    }

    public Motorista buscarPorId(int id) {
        String sql = "SELECT * FROM Motorista WHERE id = ?";
        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    Motorista m = new Motorista();
                    m.setId(rs.getInt("id"));
                    m.setNome(rs.getString("nome"));
                    m.setCnh(rs.getString("cnh"));
                    m.setVeiculo(rs.getString("veiculo"));
                    m.setCidade_base(rs.getString("cidade_base"));
                    return m;
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public List<Motorista> listarTodos() {
        List<Motorista> motoristas = new ArrayList<>();
        String sql = "SELECT * FROM Motorista";
        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                Motorista m = new Motorista();
                m.setId(rs.getInt("id"));
                m.setNome(rs.getString("nome"));
                m.setCnh(rs.getString("cnh"));
                m.setVeiculo(rs.getString("veiculo"));
                m.setCidade_base(rs.getString("cidade_base"));
                motoristas.add(m);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return motoristas;
    }

    public boolean excluir(int id) {
        String sql = "DELETE FROM Motorista WHERE id = ?";
        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            return stmt.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }
}
