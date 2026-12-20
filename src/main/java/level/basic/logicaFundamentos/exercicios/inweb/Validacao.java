package level.basic.logicaFundamentos.exercicios.inweb;

import java.util.Scanner;

public class Validacao {
    private static final String DEPOSITO = "DEPOSITO";
    private static final String DEPOSITO_INVALID = "deposito";
    private static final String SAQUE = "SAQUE";
    private static final String TRANSFERENCIA = "TRANSFERENCIA";
    private static final String VALID = "VALID";
    private static final String INVALID = "INVALID";


    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String operacao = scanner.nextLine().trim();

        // A validacao deve ser exata, respeitando maiusculas e minusculas.
        // Compare a entrada com os tres codigos permitidos.
        boolean operacaoValida = DEPOSITO.equals(operacao) || SAQUE.equals(operacao) || TRANSFERENCIA.equals(operacao);

        System.out.println(operacaoValida ? VALID : INVALID);
        scanner.close();
    }
}
