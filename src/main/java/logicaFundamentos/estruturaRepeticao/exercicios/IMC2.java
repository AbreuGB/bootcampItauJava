package logicaFundamentos.estruturaRepeticao.exercicios;

import java.util.Locale;
import java.util.Scanner;

public class IMC2 {
    private static final String MESSAGE_ABAIXO_PESO = "Você está abaixo do peso.";
    private static final double PESO_IDEAL_MIN = 18.6;
    private static final double PESO_IDEAL_MAX = 24.9;
    private static final String MESSAGE_PESO_IDEAL = "Você está com o peso normal.";

    private static final double ACIMA_PESO_MIN = 25.0;
    private static final double ACIMA_PESO_MAX = 29.9;
    private static final String MESSAGE_ACIMA_PESO = "Você está levemente acima do peso.";

    private static final double OBESIDADE_I_MIN = 30.0;
    private static final double OBESIDADE_I_MAX = 34.9;
    private static final String MESSAGE_OBESIDADE_I = "Você está com obesidade grau I.";

    private static final double OBESIDADE_II_MIN = 35.0;
    private static final double OBESIDADE_II_MAX = 39.9;
    private static final String MESSAGE_OBESIDADE_II = "Você está com obesidade grau II.";

private static final double OBESIDADE_III_MIN = 40.0;
    private static final String MESSAGE_OBESIDADE_III = "Você está com obesidade grau III (Mórbida).";

//    Mensgem formatada para exibir o IMC com duas casas decimais e vírgula.
    private static final String FORMATO_IMC = "Seu IMC é: %.2f%n";

    public static void main(String[] args) {

        Locale.setDefault(Locale.Category.FORMAT, Locale.forLanguageTag("pt-BR"));
        Scanner scanner = new Scanner(System.in);
        scanner.useLocale(Locale.forLanguageTag("pt-BR"));
        System.out.println("Olá, vamos calcular o seu IMC?");
        System.out.println("Digite o seu peso em kg (ex: 70,5): ");
        double pesoUsuario = scanner.nextDouble();
        System.out.println("Digite a sua altura em metros (ex: 1,75): ");
        double alturaUsuario = scanner.nextDouble();
        double imcCalculo = pesoUsuario / (alturaUsuario * alturaUsuario);

        System.out.printf(FORMATO_IMC, imcCalculo);

        String comparacao = imcCalculo < PESO_IDEAL_MIN
                ? MESSAGE_ABAIXO_PESO
                : imcCalculo <= PESO_IDEAL_MAX
                ? MESSAGE_PESO_IDEAL
                : imcCalculo <= ACIMA_PESO_MAX
                ? MESSAGE_ACIMA_PESO
                : imcCalculo <= OBESIDADE_I_MAX
                ? MESSAGE_OBESIDADE_I
                : imcCalculo <= OBESIDADE_II_MAX
                ? MESSAGE_OBESIDADE_II
                : imcCalculo >= OBESIDADE_III_MIN
                ? MESSAGE_OBESIDADE_III
                : "Erro: não foi possível classificar o IMC.";

        System.out.println(comparacao);
    }
}
