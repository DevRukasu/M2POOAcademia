package academiamvc.dao;

import academiamvc.factory.ConnectionFactory;
import academiamvc.model.Professor;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ProfessorDAO {

    // Método para inserir professor no banco
    public boolean inserir(Professor professor) {
        String sql = "INSERT INTO professor (nome, cpf, email, fone, data_nascimento) VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, professor.getNome());
            stmt.setString(2, professor.getCpf());
            stmt.setString(3, professor.getEmail());
            stmt.setString(4, professor.getFone());
            stmt.setDate(5, Date.valueOf(professor.getDataNascimento()));

            return stmt.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Erro ao inserir professor: " + e.getMessage());
            return false;
        }
    }

    // Método para listar todos os professores
    public List<Professor> listar() {
        List<Professor> professores = new ArrayList<>();
        String sql = "SELECT * FROM professor ORDER BY id";

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                Professor professor = new Professor(
                    rs.getInt("id"),
                    rs.getString("nome"),
                    rs.getString("cpf"),
                    rs.getString("email"),
                    rs.getString("fone"),
                    rs.getDate("data_nascimento").toLocalDate()
                );
                professores.add(professor);
            }

        } catch (SQLException e) {
            System.out.println("Erro ao listar professores: " + e.getMessage());
        }

        return professores;
    }

    // Método para buscar um professor específico por ID
    public Professor buscarPorId(int id) {
        String sql = "SELECT * FROM professor WHERE id = ?";

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return new Professor(
                        rs.getInt("id"),
                        rs.getString("nome"),
                        rs.getString("cpf"),
                        rs.getString("email"),
                        rs.getString("fone"),
                        rs.getDate("data_nascimento").toLocalDate()
                    );
                }
            }

        } catch (SQLException e) {
            System.out.println("Erro ao buscar professor por ID: " + e.getMessage());
        }

        return null;
    }

    // Método para atualizar os dados do professor
    public boolean atualizar(Professor professor) {
        String sql = "UPDATE professor SET nome = ?, cpf = ?, email = ?, fone = ?, data_nascimento = ? WHERE id = ?";

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, professor.getNome());
            stmt.setString(2, professor.getCpf());
            stmt.setString(3, professor.getEmail());
            stmt.setString(4, professor.getFone());
            stmt.setDate(5, Date.valueOf(professor.getDataNascimento()));
            stmt.setInt(6, professor.getId());

            return stmt.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Erro ao atualizar professor: " + e.getMessage());
            return false;
        }
    }

    // Método para remover um professor do banco
    public boolean remover(int id) {
        String sql = "DELETE FROM professor WHERE id = ?";

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);

            return stmt.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Erro ao remover professor: " + e.getMessage());
            return false;
        }
    }
}