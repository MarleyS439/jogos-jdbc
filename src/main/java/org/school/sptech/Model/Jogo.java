package org.school.sptech.Model;

import org.school.sptech.DAO.JogoDAO;

/**
 * Classe Model de Jogo
 *
 * @author Marley de S. Santos - <a href="https://github.com/MarleyS439">@MarleyS439</a>
 * @since 09-05-2026
 * @version 1.0.0
 */
public class Jogo {

    /**
     * ID do jogo
     */
    private Integer id;

    /**
     * Nome do jogo
     */
    private String nome;

    /**
     * Ano de lançamento do jogo
     */
    private Integer anoLancamento;

    /**
     * Publicadora do jogo
     */
    private String publicadora;

    /**
     * Preço do Jogo
     */
    private Double preco;

    /**
     * Construtor vazio
     */
    public Jogo() {}

    /**
     * Construtor sem ID
     *
     * @param nome Nome do jogo
     * @param anoLancamento Ano de Lançamento do jogo
     * @param publicadora Publicadora do jogo
     * @param preco Preço do jogo
     */
    public Jogo(
        String nome,
        Integer anoLancamento,
        String publicadora,
        Double preco
    ) {
        this.nome = nome;
        this.anoLancamento = anoLancamento;
        this.publicadora = publicadora;
        this.preco = preco;
    }

    /**
     * Construtor com ID
     *
     * @param id ID do jogo
     * @param nome Nome do jogo
     * @param anoLancamento Ano de lançamento do jogo
     * @param publicadora Publicadora do jogo
     * @param preco Preço do jogo
     */
    public Jogo(
        Integer id,
        String nome,
        Integer anoLancamento,
        String publicadora,
        Double preco
    ) {
        this.id = id;
        this.nome = nome;
        this.anoLancamento = anoLancamento;
        this.publicadora = publicadora;
        this.preco = preco;
    }

    /**
     * Cadastra um gênero
     *
     * @param jogo Nome do gênero
     */
    public void cadastrar(Jogo jogo, Genero genero) {
        JogoDAO jogoDAO = new JogoDAO();
        jogoDAO.insert(jogo, genero);
    }

    // Getters e Setters

    /**
     * Obtém o ID do jogo
     *
     * @return ID do jogo
     */
    public Integer getId() {
        return this.id;
    }

    /**
     * Define o ID do jogo
     *
     * @param id ID do jogo
     */
    public void setId(Integer id) {
        this.id = id;
    }

    /**
     * Obtém o nome do jogo
     *
     * @return Nome do jogo
     */
    public String getNome() {
        return this.nome;
    }

    /**
     * Define o nome do jogo
     *
     * @param nome Nome do jogo
     */
    public void setNome(String nome) {
        this.nome = nome;
    }

    /**
     * Obtém o ano de lançamento do jogo
     *
     * @return Ano de lançamento
     */
    public Integer getAnoLancamento() {
        return this.anoLancamento;
    }

    /**
     * Define o ano de lançamento do jogo
     *
     * @param anoLancamento Ano de lançamento do jogo
     */
    public void setAnoLancamento(Integer anoLancamento) {
        this.anoLancamento = anoLancamento;
    }

    /**
     * Obtém a publicadora do jogo
     *
     * @return Publicadora do jogo
     */
    public String getPublicadora() {
        return this.publicadora;
    }

    /**
     * Define a publicadora do jogo
     *
     * @param publicadora Publicadora do jogo
     */
    public void setPublicadora(String publicadora) {
        this.publicadora = publicadora;
    }

    /**
     * Obtém o preço do jogo
     *
     * @return Preço do jogo
     */
    public Double getPreco() {
        return this.preco;
    }

    /**
     * Define o preço do jogo
     *
     * @param preco
     */
    public void setPreco(Double preco) {
        this.preco = preco;
    }

    @Override
    public String toString() {
        return (
            "Jogo{" +
            "id=" +
            id +
            ", nome='" +
            nome +
            '\'' +
            "anoLancamento='" +
            anoLancamento +
            '\'' +
            "publicadora='" +
            publicadora +
            '\'' +
            "preco='" +
            preco +
            '\'' +
            "}"
        );
    }
}
