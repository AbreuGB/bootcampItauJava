package level.basic.logicaFundamentos.estruturaControleCondicionais;

import java.util.Scanner;

public class SwitchCase {
    public static void main(String[] args) {
//      scanner é uma classe que permite ler a entrada do usuário, nesse caso, o usuário vai digitar um número de 1 a 7 para saber o dia da semana correspondente
        Scanner scanner = new Scanner(System.in);
        System.out.println("Digite um número de 1 a 7 para saber o dia da semana (ex.:1 a 7): ");
        int day = scanner.nextInt();

//      yield permite retornar a mensagem após o operador ternario definir o case.
//      usamos yield também quando usamos o arrow (->) para retornar na linha abaixo uma mensagem, nesse caso, o yield retorna a mensagem formatada com o String.format
//      o String.format permite formatar a mensagem, nesse caso, ele vai substituir o %s pelo valor da variável option
        String message = switch (day) {
            case 1, 7 -> {
                var option = day == 1 ? "Domingo" : "Sábado";
                yield String.format("Hoje é %s, fim de semana :))", option);
                }
            case 2 -> "Segunda-feira";
            case 3 -> "Terça-feira";
            case 4 -> "Quarta-feira";
            case 5 -> "Quinta-feira";
            case 6 -> "Sexta-feira";
            default -> "Número inválido. Digite um número de 1 a 7.";
        };

        System.out.println(message);


//      CÓDIGO 2

        /*
        //      É NECESSÁRIO COLOCAR O BREAK PARA QUE O PROGRAMA NÃO EXECUTE TODOS OS CASES, CASO NÃO TENHA O BREAK, ELE EXECUTA TODOS OS CASES ATÉ ENCONTRAR UM BREAK OU CHEGAR NO FINAL DO SWITCH
        switch (day) {
            case 1:
                System.out.println("Domingo");
                break;
            case 2:
                System.out.println("Segunda-feira");
                break;
            case 3:
                System.out.println("Terça-feira");
                break;
            case 4:
                System.out.println("Quarta-feira");
                break;
            case 5:
                System.out.println("Quinta-feira");
                break;
            case 6:
                System.out.println("Sexta-feira");
                break;
            case 7:
                System.out.println("Sábado");
                break;
            default:
                System.out.println("Número inválido. Digite um número de 1 a 7.");
        }

       scanner.close();
       */
    }
}
