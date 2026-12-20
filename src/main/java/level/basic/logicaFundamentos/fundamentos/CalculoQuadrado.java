package level.basic.logicaFundamentos.fundamentos;

import java.util.Scanner;

public class CalculoQuadrado {
    public static void main(String[] args) {
        System.out.println("Olá, vamos calcular a área de um quadrado?");
        System.out.print("Digite o valor do lado do quadrado: ");
        Scanner scanner = new Scanner(System.in);
        double ladoA = scanner.nextDouble();
        double area = ladoA * ladoA;
        System.out.println("A área do quadrado é: " + area);
    }
}