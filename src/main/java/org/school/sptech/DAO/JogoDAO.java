package org.school.sptech.DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import org.school.sptech.Database.Conexao;
import org.school.sptech.Model.*;

/**
 * Classe de Database Object Access (DAO) do Jogo
 *
 * @author Marley de S. Santos - <a href="https://github.com/MarleyS439">@MarleyS439</a>
 * @since 09-05-2026
 * @version 1.0.0
 */
public class JogoDAO {

    /**
     * Conexão com o banco
     */
    private Connection conexao;

    /**
     * Construtor
     */
    public JogoDAO() {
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
     * @param jogo Objeto do Jogo
     */
    public void insert(Jogo jogo, Genero genero) {
        String sql = """
                INSERT INTO jogo (nome, ano_lancamento, publicadora, preco)
                VALUES (?, ?, ?, ?)
            """;

        try (PreparedStatement ps = conexao.prepareStatement(sql)) {
            ps.setString(1, jogo.getNome());
            ps.setInt(1, jogo.getAnoLancamento());
            ps.setString(1, jogo.getPublicadora());
            ps.setDouble(1, jogo.getPreco());

            int linhasAfetadas = ps.executeUpdate();

            if (linhasAfetadas > 0) System.out.println("Jogo cadastrado!");
        } catch (SQLException e) {
            System.out.println("Ocorreu um erro no insert: " + e.getMessage());
        }
    }
}
