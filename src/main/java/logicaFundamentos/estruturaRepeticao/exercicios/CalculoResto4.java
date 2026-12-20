package logicaFundamentos.estruturaRepeticao.exercicios;

import java.util.Scanner;

public class CalculoResto4 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Vamos cálcular o resto da divisão!");
        System.out.println("Digite o primeiro número:");
        int primeiroNumero = scanner.nextInt();
        while (true){
            System.out.println("Digite outro número (ou um número menor que o primeiro para encerrar):");
            int outroNumero = scanner.nextInt();
            if (outroNumero < primeiroNumero) {
                System.out.println("Número menor que o primeiro informado. Programa encerrado.");
            }
            if (outroNumero % primeiroNumero != 0) {
                System.out.println("O resto da divisão é diferente de 0. Encerrando o programa.");
                break;
            }
            System.out.println("O resto da divisão é: " + (outroNumero % primeiroNumero));
        }

    }
}
