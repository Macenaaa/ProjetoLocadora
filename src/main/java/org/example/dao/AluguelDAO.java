package org.example.dao;

import org.example.models.Aluguel;
import org.example.models.AluguelDevolucao;
import org.example.models.Cliente;
import org.example.models.Filme;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class AluguelDAO {


    public void cadastrarAluguel(Aluguel aluguel) {
        String query = "INSERT INTO aluguel (cliente_id,filme_id,dataAluguel)VALUE (?,?,?)";

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(query)) {

            stmt.setInt(1, aluguel.getClienteid());
            stmt.setInt(2, aluguel.getFilmeid());
            stmt.setDate(3, Date.valueOf(aluguel.getAluguel()));
            stmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }


    }

    public List<AluguelDevolucao> listarAlugueisDevolucoes() {

        String query = "SELECT a.id AS id\n" +
                "\t\t,f.titulo AS tituloFilme\n" +
                "\t\t,c.nome AS nomeCliente\n" +
                "\t\t,a.dataAluguel AS dataAluguel\n" +
                "FROM aluguel a\n" +
                "LEFT JOIN filme f\n" +
                "ON a.filme_id = f.id\n" +
                "LEFT JOIN cliente c \n" +
                "ON a.cliente_id = c.id\n" +
                "WHERE dataDevolucao IS NULL;";

        List<AluguelDevolucao> devolucoes = new ArrayList<>();

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(query)) {

            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                int id = rs.getInt("id");
                String tituloFilme = rs.getString("tituloFilme");
                String nomeCliente = rs.getString("nomeCliente");
                LocalDate  dataAluguel = rs.getDate("dataAluguel").toLocalDate();

                AluguelDevolucao devolucao = new AluguelDevolucao(id, dataAluguel, tituloFilme, nomeCliente);
                devolucoes.add(devolucao);

            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return devolucoes;
    }

    public void registroDevolucao (int id){
        String query = "UPDATE aluguel SET dataDevolucao = ? WHERE id = ?";

        try(Connection conn = Conexao.conectar();
        PreparedStatement stmt = conn.prepareStatement(query)){

            stmt.setDate(1,Date.valueOf(LocalDate.now()));
            stmt.setInt(2,id);
            stmt.executeUpdate();

        }catch (SQLException e){
            e.printStackTrace();
        }
    }
}