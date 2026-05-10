package org.school.sptech.Colector;

import java.util.Scanner;

/**
 * Classe de coletor de dados
 *
 * @author Marley de S. Santos - <a href="github.com/MarleyS439">@MarleyS439</a>
 * @since 09-05-2026
 * @version 1.0.0
 */
public class Colector {

    /**
     * Coleta informações
     */
    public static void colector() {
        Scanner scanner = new Scanner(System.in);

        System.out.println("\nOlá! Seja bem-vindo!");
        System.out.println("\nDigite seu nome: ");
        String nome = scanner.next();

        scanner.close();
    }
}
