package org.example.DAO;

import org.example.model.Pedido;
import org.example.util.Conexao;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class PedidoDAO {

    public int criar(Pedido p) {
        String sql = "INSERT INTO Pedido (cliente_id, data_pedido, volume_m3, peso_kg, status) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            stmt.setInt(1, p.getCliente_id());
            if (p.getDataPedido() != null)
                stmt.setDate(2, Date.valueOf(p.getDataPedido()));
            else
                stmt.setNull(2, Types.DATE);

            stmt.setDouble(3, p.getVolume_m3());
            stmt.setDouble(4, p.getPeso_kg());
            stmt.setString(5, p.getStatus() != null ? p.getStatus().name() : Pedido.Status.PENDENTE.name());

            int affectedRows = stmt.executeUpdate();
            if (affectedRows == 0) return -1;

            try (ResultSet rs = stmt.getGeneratedKeys()) {
                if (rs.next()) return rs.getInt(1);
            }

        } catch (SQLException e) {
            System.out.println("Erro ao criar pedido: " + e.getMessage());
        }
        return -1;
    }

    public List<Pedido> listarTodos() {
        List<Pedido> lista = new ArrayList<>();
        String sql = "SELECT * FROM Pedido";
        try (Connection conn = Conexao.conectar();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Pedido p = new Pedido();
                p.setId(rs.getInt("id"));
                p.setCliente_id(rs.getInt("cliente_id"));

                Date d = rs.getDate("data_pedido");
                if (d != null) p.setDataPedido(d.toLocalDate());

                p.setVolume_m3(rs.getDouble("volume_m3"));
                p.setPeso_kg(rs.getDouble("peso_kg"));

                try {
                    p.setStatus(Pedido.Status.valueOf(rs.getString("status").toUpperCase()));
                } catch (IllegalArgumentException ex) {
                    p.setStatus(Pedido.Status.PENDENTE);
                }

                lista.add(p);
            }

        } catch (SQLException e) {
            System.out.println("Erro ao listar pedidos: " + e.getMessage());
        }
        return lista;
    }

    public List<Pedido> listarPorCliente(int clienteId) {
        List<Pedido> lista = new ArrayList<>();
        String sql = "SELECT * FROM Pedido WHERE cliente_id = ?";
        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, clienteId);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    Pedido p = new Pedido();
                    p.setId(rs.getInt("id"));
                    p.setCliente_id(rs.getInt("cliente_id"));

                    Date d = rs.getDate("data_pedido");
                    if (d != null) p.setDataPedido(d.toLocalDate());

                    p.setVolume_m3(rs.getDouble("volume_m3"));
                    p.setPeso_kg(rs.getDouble("peso_kg"));

                    try {
                        p.setStatus(Pedido.Status.valueOf(rs.getString("status").toUpperCase()));
                    } catch (IllegalArgumentException ex) {
                        p.setStatus(Pedido.Status.PENDENTE);
                    }

                    lista.add(p);
                }
            }

        } catch (SQLException e) {
            System.out.println("Erro ao listar pedidos por cliente: " + e.getMessage());
        }
        return lista;
    }
    public Pedido buscarPorId(int id) {
        String sql = "SELECT * FROM Pedido WHERE id = ?";
        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    Pedido p = new Pedido();
                    p.setId(rs.getInt("id"));
                    p.setCliente_id(rs.getInt("cliente_id"));

                    Date d = rs.getDate("data_pedido");
                    if (d != null) p.setDataPedido(d.toLocalDate());

                    p.setVolume_m3(rs.getDouble("volume_m3"));
                    p.setPeso_kg(rs.getDouble("peso_kg"));

                    try {
                        p.setStatus(Pedido.Status.valueOf(rs.getString("status").toUpperCase()));
                    } catch (IllegalArgumentException ex) {
                        p.setStatus(Pedido.Status.PENDENTE);
                    }

                    return p;
                }
            }

        } catch (SQLException e) {
            System.out.println("Erro ao buscar pedido por ID: " + e.getMessage());
        }
        return null;
    }

    public boolean atualizarStatus(int id, String status) {
        String sql = "UPDATE Pedido SET status = ? WHERE id = ?";
        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, status.toUpperCase());
            stmt.setInt(2, id);
            return stmt.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Erro ao atualizar status: " + e.getMessage());
        }
        return false;
    }
}
