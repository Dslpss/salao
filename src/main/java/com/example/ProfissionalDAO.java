package com.example;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.sql.ResultSet;

public class ProfissionalDAO {

    public static void inserirProfissional(Profissional profissional) {
        String sql = "INSERT INTO profissionais (nome, especialidade, telefone, cpf) VALUES (?, ?, ?, ?)";
        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, profissional.getNome());
            stmt.setString(2, profissional.getEspecialidade());
            stmt.setString(3, profissional.getTelefone());
            stmt.setString(4, profissional.getCpf());
            stmt.executeUpdate();
            System.out.println("Profissional inserido com sucesso!");
        } catch (SQLException e) {
            System.out.println("Erro ao inserir profissional: " + e.getMessage());
        }
    }

    public static List<Profissional> listarProfissionais() {
        List<Profissional> profissionais = new ArrayList<>();
        String sql = "SELECT * FROM profissionais";
        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                Profissional profissional = new Profissional(
                    rs.getInt("id"),
                    rs.getString("nome"),
                    rs.getString("especialidade"),
                    rs.getString("telefone"),
                    rs.getString("cpf")
                );
                profissionais.add(profissional);
            }
        } catch (SQLException e) {
            System.out.println("Erro ao listar profissionais: " + e.getMessage());
        }
        return profissionais;
    }
}