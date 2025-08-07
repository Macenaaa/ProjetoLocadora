package org.example.dao;

import com.mysql.cj.Query;
import org.example.models.Cliente;
import java.sql.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;


public class ClienteDAO {

    public void cadastrarCliente(Cliente cliente) {

        String query = "INSERT INTO cliente (nome,email) VALUES (?,?)";

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(query)) {

            stmt.setString(1, cliente.getNome());
            stmt.setString(2, cliente.getEmail());
            stmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public List<Cliente> listarCliente() {
        String query = "SELECT id, nome, email FROM cliente";

        List<Cliente> clientes = new ArrayList<>();

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(query)) {

            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                int id = rs.getInt("id");
                String nome = rs.getString("nome");
                String email = rs.getString("email");

                Cliente cliente = new Cliente(id, nome, email);
                clientes.add(cliente);


            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return clientes;

    }


    public List<Cliente> listarTodos() {
        List<Cliente> clientes = new ArrayList<>();

        String query = "SELECT * FROM cliente ORDER BY nome ASC";

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(query)) {

            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                while (rs.next()) {
                    int id = rs.getInt("id");
                    String nome = rs.getString("nome");
                    String email = rs.getString("email");
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return clientes;
    }
}




