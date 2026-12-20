package level.basic.logicaFundamentos.fundamentos;

import java.util.Scanner;

public class CalculoRetangulo {
    public static void main(String[] args) {
        System.out.println("Olá, vamos calcular a área de um retângulo?");
        System.out.print("Digite o valor da base do retângulo: ");
        Scanner scanner = new Scanner(System.in);
        double base = scanner.nextInt();
        System.out.print("Digite o valor da altura do retângulo: ");
        double altura = scanner.nextDouble();
        double area = base * altura;
        /*diferentes tipos de print:
        System.out.print(): imprime na mesma linha
        System.out.println(): imprime e pula uma linha
        System.out.printf(): imprime formatado, podendo salvar variáveis e pular linhas com %, e %n pula para próxima linha.

        %s salva uma variável do tipo String, %d salva uma variável do tipo int, %f salva uma variável do tipo double.
        */
        System.out.printf("base: %s, altura: %s, A área do retângulo é: %s ", base, altura, area);
    }
}