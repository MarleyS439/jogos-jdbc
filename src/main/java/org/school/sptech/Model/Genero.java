package org.school.sptech.Model;

/**
 * Classe Model de Gênero
 *
 * @author Marley de S. Santos - <a href="github.com/MarleyS439">@MarleyS439</a>
 * @since 09-05-2026
 * @version 1.0.0
 */
public class Genero {

    /**
     * ID do gênero
     */
    private Integer id;

    /**
     * Nome do gênero
     */
    private String nome;

    /**
     * Construtor vazio
     */
    public Genero() {}

    /**
     * Construtor sem ID
     *
     * @param nome Nome do Gênero
     */
    public Genero(String nome) {
        this.nome = nome;
    }

    /**
     * Construtor com ID
     *
     * @param id ID do gênero
     * @param nome Nome do gênero
     */
    public Genero(Integer id, String nome) {
        this.id = id;
        this.nome = nome;
    }

    // Getters e Setters

    /**
     * Obtém o ID do gênero
     *
     * @return ID do gênero
     */
    public Integer getId() {
        return this.id;
    }

    /**
     * Define o ID do gênero
     *
     * @param id ID do gênero
     */
    public void setId(Integer id) {
        this.id = id;
    }

    /**
     * Obtém o nome do gênero
     *
     * @return Nome do gênero
     */
    public String getNome() {
        return this.nome;
    }

    /**
     * Define o nome do gênero
     *
     * @param nome Nome do gênero
     */
    public void setNome(String nome) {
        this.nome = nome;
    }

    @Override
    public String toString() {
        return "Genero{" + "id=" + id + ", nome='" + nome + '\'' + '}';
    }
}
