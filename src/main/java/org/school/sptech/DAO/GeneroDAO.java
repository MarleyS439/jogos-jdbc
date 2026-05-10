package org.school.sptech.DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import org.school.sptech.Database.Conexao;
import org.school.sptech.Model.Genero;

/**
 * Classe de Database Object Access (DAO) do Gênero
 *
 * @author Marley de S. Santos - <a href="https://github.com/MarleyS439">@MarleyS439</a>
 * @since 09-05-2026
 * @version 1.0.0
 */
public class GeneroDAO {

    /**
     * Conexão com o banco
     */
    private Connection conexao;

    /**
     * Construtor
     */
    public GeneroDAO() {
        try {
            Conexao conn = new Conexao();
            this.conexao = conn.conectar();
        } catch (SQLException e) {
            throw new RuntimeException(
                "Erro ao iniciar DAO de Jogo: " + e.getMessage()
            );
        }
    }

    /**
     * Realiza a inserção no banco de dados
     *
     * @param genero Objeto do gênero
     */
    public void insert(Genero genero) {
        String sql = """
            INSERT INTO genero (nome) VALUES (?)
            """;

        try (PreparedStatement ps = conexao.prepareStatement(sql)) {
            ps.setString(1, genero.getNome());

            int linhasAfetadas = ps.executeUpdate();

            if (linhasAfetadas > 0) System.out.println("Gênero cadastrado!");
        } catch (SQLException e) {
            System.out.println("Ocorreu um erro no insert: " + e.getMessage());
        }
    }
}
