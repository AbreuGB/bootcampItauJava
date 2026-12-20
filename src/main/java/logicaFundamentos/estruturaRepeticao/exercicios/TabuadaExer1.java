package logicaFundamentos.estruturaRepeticao.exercicios;

import java.util.Scanner;

public class TabuadaExer1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite um número para ver sua tabuada: ");
        int numero = scanner.nextInt();

        System.out.println("Tabuada do número " + numero + ":");
        for (int i = 1; i <= 10; i++) {
            System.out.println(" o resultado de: " + numero + " x " + i + " = " + (numero * i));
        }

    }
}
