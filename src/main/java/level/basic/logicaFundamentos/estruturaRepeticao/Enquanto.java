package level.basic.logicaFundamentos.estruturaRepeticao;

import java.util.Scanner;

public class Enquanto {
    public static void main(String[] args) {
        // WHILE verifica a condição antes do bloco; pode executar zero vezes.
        var contadorWhile = 1;
        while (contadorWhile <= 5) {
            System.out.println("while: " + contadorWhile);
            contadorWhile++;
        }

        // DO WHILE executa o bloco antes de verificar a condição;
        // por isso, executa pelo menos uma vez, mesmo que a condição comece falsa.
        var contadorDoWhile = 2;
        do {
            System.out.println("do while: " + contadorDoWhile);
            contadorDoWhile++;
        } while (contadorDoWhile <= 8);

        // Use do while quando a ação precisa acontecer pelo menos uma vez.
        // Aqui, pede uma resposta (sair ou outro texto) antes de verificar se deve encerrar.
        try (var scanner = new Scanner(System.in)) {
            String resposta;
            do {
                System.out.print("Digite um texto ou 'sair' para encerrar: ");
                resposta = scanner.nextLine();
                // Se a resposta não for "sair", imprime o texto digitado.
                if (!resposta.equalsIgnoreCase("sair")) {
                    System.out.println("Você digitou: " + resposta);
                }
            } while (!resposta.equalsIgnoreCase("sair"));
        }

        // while só executa se a condição for verdadeira no início;
        // do while executa pelo menos uma vez e repete enquanto a condição for verdadeira.
    }

}
