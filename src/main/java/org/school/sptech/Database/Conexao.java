package org.school.sptech.Database;

import io.github.cdimascio.dotenv.Dotenv;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import org.school.sptech.Exceptions.VariavelIndefinidaException;

/**
 * Classe de conexão com o banco de dados
 *
 * @author Marley de S. Santos - <a href="https://github.com/MarleyS439">@MarleyS439</a>
 * @since 09-05-2026
 * @version 1.0.0
 */
public class Conexao {

    /**
     * Nome do host
     */
    private String host;

    /**
     * Banco de dados
     */
    private String database;

    /**
     * Porta de acesso
     */
    private Integer porta;

    /**
     * Usuário
     */
    private String usuario;

    /**
     * Senha de acesso
     */
    private String senha;

    /**
     * Construtor
     * */
    public Conexao() {
        Dotenv dotenv = Dotenv.load();

        String[] variaveis = {
            "DB_HOSTNAME",
            "DB_DATABASE",
            "DB_PORT",
            "DB_USER",
            "DB_PASSWORD",
        };

        for (String variavel : variaveis) {
            if (
                dotenv.get(variavel) == null || dotenv.get(variavel).isBlank()
            ) {
                throw new VariavelIndefinidaException(
                    "Erro de configuração de variável de ambiente: Variável '" +
                        variavel +
                        "' ausente."
                );
            }
        }

        this.host = dotenv.get("DB_HOSTNAME");
        this.database = dotenv.get("DB_DATABASE");
        this.porta = Integer.parseInt(dotenv.get("DB_PORT"));
        this.usuario = dotenv.get("DB_USER");
        this.senha = dotenv.get("DB_PASSWORD");
    }

    /**
     * Conecta ao banco de dados
     *
     * @return A conexão com o banco de dados
     */
    public Connection conectar() throws SQLException {
        // URL de conexão
        final String URL = String.format(
            "jdbc:mariadb://%s:%d/%s",
            this.database,
            this.host,
            this.porta
        );

        // Retorna a conexão
        return DriverManager.getConnection(URL, this.usuario, this.senha);
    }
}
