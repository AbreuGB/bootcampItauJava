package level.basic.logicaFundamentos.estruturaRepeticao;

import java.util.Scanner;

public class Para {
    public static void main(String[] args) {
//      realiza um loop de 2 a 100, incrementando de 2 em 2, e imprime os números pares. O loop para quando i chega a 100.
        for (var i = 2; i <= 100; i+=2) {
            System.out.println(i);
            if (i == 100) break;

        }

        /*var scanner = new Scanner(System.in);
        for(;;){
            System.out.println("Digite um nome");
            var name = scanner.next();

            if (name.equalsIgnoreCase("exit")) break;

            System.out.println(name);
            }*/
        }
    }
