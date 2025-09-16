package org.example.DAO;

import org.example.model.Entrega;
import org.example.util.Conexao;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class EntregaDAO {

    public int criar(Entrega e) {
        String sql = "INSERT INTO Entrega (pedido_id, motorista_id, data_saida, data_entrega, status) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            stmt.setInt(1, e.getPedido_id().getId());
            stmt.setInt(2, e.getMotorista_id().getId());
            stmt.setDate(3, Date.valueOf(e.getData_saida()));
            if (e.getData_entrega() != null) stmt.setDate(4, Date.valueOf(e.getData_entrega()));
            else stmt.setNull(4, Types.DATE);
            stmt.setString(5, e.getStatus());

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

    public List<Entrega> listarTodos() {
        List<Entrega> entregas = new ArrayList<>();
        String sql = "SELECT * FROM Entrega";
        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                Entrega e = new Entrega();
                e.setId(rs.getInt("id"));
                e.setPedido_id(rs.getInt("pedido_id"));
                e.setMotorista_id(rs.getInt("motorista_id"));
                e.setData_saida(rs.getDate("data_saida").toLocalDate());
                Date de = rs.getDate("data_entrega");
                if (de != null) e.setData_entrega(de.toLocalDate());
                e.setStatus(Entrega.Status.valueOf(rs.getString("status")));
                entregas.add(e);
            }

        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        return entregas;
    }

    public List<Entrega> listarPorMotorista(int motoristaId) {
        List<Entrega> entregas = new ArrayList<>();
        String sql = "SELECT * FROM Entrega WHERE motorista_id = ?";
        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, motoristaId);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    Entrega e = new Entrega();
                    e.setId(rs.getInt("id"));
                    e.setPedido_id(rs.getInt("pedido_id"));
                    e.setMotorista_id(rs.getInt("motorista_id"));
                    e.setData_saida(rs.getDate("data_saida").toLocalDate());
                    Date de = rs.getDate("data_entrega");
                    if (de != null) e.setData_entrega(de.toLocalDate());
                    e.setStatus(Entrega.Status.valueOf(rs.getString("status")));
                    entregas.add(e);
                }
            }

        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        return entregas;
    }

    public boolean atualizarStatus(int id, String status) {
        String sql = "UPDATE Entrega SET status = ? WHERE id = ?";
        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, status);
            stmt.setInt(2, id);
            return stmt.executeUpdate() > 0;

        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        return false;
    }

    public boolean excluir(int id) {
        String sql = "DELETE FROM Entrega WHERE id = ?";
        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            return stmt.executeUpdate() > 0;

        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        return false;
    }
}
