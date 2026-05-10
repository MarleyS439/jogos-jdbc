package org.school.sptech.Exceptions;

/**
 * Classe de Exceção de variável indefinida do .env
 *
 * @author Marley de S. Santos - <a href="https://github.com/MarleyS439">@MarleyS439</a>
 * @since 09-05-2026
 * @version 1.0.0
 */
public class VariavelIndefinidaException extends RuntimeException {

    /**
     * Construtor para exceção
     *
     * @param mensagem Mensagem de exceção
     */
    public VariavelIndefinidaException(String mensagem) {
        super(mensagem);
    }
}
