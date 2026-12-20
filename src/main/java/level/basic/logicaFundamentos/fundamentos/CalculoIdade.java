package level.basic.logicaFundamentos.fundamentos;

import java.util.Scanner;

public class CalculoIdade {
    public static void main(String[] args) {
        System.out.println("Olá, qual o seu nome?");
        Scanner scanner = new Scanner(System.in);
        String name = scanner.nextLine();
//      com %s eu salvo a variável name e com %n eu pulo uma linha
        System.out.printf("Em que ano você nasceu, %s?%n", name);
        int year = scanner.nextInt();
        int age = 2026 - year;
        System.out.printf("Então você tem %d anos, %s!%n", age, name);
    }
}
