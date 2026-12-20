package level.intermediary.exercicios.petShop3;

import java.util.Scanner;

public class Main {

//    PARA O SCANNER PODER SER USADO DENTRO DO METODO MAIN, É NECESSÁRIO SER STATIC
    private final static Scanner SCANNER = new Scanner(System.in);

    private final static PetMachine PET_MACHINE = new PetMachine();

    public static void main(String[] args) {
        var option = -1;

        do {
            System.out.println("===Escolha uma das opções===");
            System.out.println("1 - Dar banho no pet");
            System.out.println("2 - Abastecer a máquina com água");
            System.out.println("3 - Abastecer a máquina com shampoo");
            System.out.println("4 - Verificar a água da máquina");
            System.out.println("5 - Verificar o shampoo da máquina");
            System.out.println("6 - Verificar se ten pet no banho");
            System.out.println("7 - Colocar pet na máquina");
            System.out.println("8 - Retirar pet da máquina");
            System.out.println("9 - Limpar máquina");
            System.out.println("0 - Sair");
            option = SCANNER.nextInt();

            switch (option) {
                case 7 -> setPetInPetMachine();
            }

        }while (option != 0);
    }

    public static void setPetInPetMachine(){
        var name = "";
        while (name == null || name.isEmpty()){
            System.out.println("Informe o nome do pet");
            name = SCANNER.next();
        }
        var pet = new Pet(name);
        PET_MACHINE.setPet(pet);
        System.out.println("O pet " + pet.getName() + "foi colocado na máquina");
    }



}
