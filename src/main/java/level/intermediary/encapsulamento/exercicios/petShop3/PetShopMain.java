package level.intermediary.encapsulamento.exercicios.petShop3;

import java.util.Scanner;

public class PetShopMain {

//    PARA O SCANNER PODER SER USADO DENTRO DO METODO MAIN, É NECESSÁRIO SER STATIC
    private final static Scanner SCANNER = new Scanner(System.in);

    private final static PetMachine PET_MACHINE = new PetMachine();

    public static void main(String[] args) {
        SCANNER.useDelimiter("\\n");
        var option = -1;

        do {
            System.out.println("===Escolha uma das opções===");
            System.out.println("1 - Dar banho no pet");
            System.out.println("2 - Abastecer a máquina com água");
            System.out.println("3 - Abastecer a máquina com shampoo");
            System.out.println("4 - Verificar a água da máquina");
            System.out.println("5 - Verificar o shampoo da máquina");
            System.out.println("6 - Verificar se tem pet no banho");
            System.out.println("7 - Colocar pet na máquina");
            System.out.println("8 - Retirar pet da máquina");
            System.out.println("9 - Limpar máquina");
            System.out.println("0 - Sair");
            option = SCANNER.nextInt();

            switch (option) {
                case 1 -> PET_MACHINE.takeAShowerPet();
                case 2 -> setWater();
                case 3 -> setShampoo();
                case 4 -> verifyWater();
                case 5 -> verifyShampoo();
                case 6 -> checkIfHasPetInMachine();
                case 7 -> setPetInPetMachine();
                case 8 -> PET_MACHINE.removePet();
                case 9 -> PET_MACHINE.wash();
                case 0 -> System.out.println("Desligando a máquina.");
//                case 0 -> System.exit(0);
                default -> System.out.println("Opção Inválida");
            }

        } while (option != 0);
    }

    private static void setWater(){
        System.out.println("Tentando adicionar água na máquina");
        PET_MACHINE.addWater();
    }

    private static void setShampoo(){
        System.out.println("Tentando adicionar shampoo na máquina");
        PET_MACHINE.addShampoo();
    }

    private static void verifyWater() {
        var amout = PET_MACHINE.getWater();
        System.out.println("A máquina está no momento com " + amout + "litro(s) de água");
    }

    private static void verifyShampoo() {
        var amout = PET_MACHINE.getShampoo();
        System.out.println("A máquina está no momento com " + amout + "litro(s) de shampoo");
    }

    private static void checkIfHasPetInMachine() {
        var hasPet = PET_MACHINE.hasPet();
        System.out.println(hasPet ? "O pet" + PET_MACHINE.getPet().getName() + " está na máquina" : "Nenhum pet está na máquina");
    }

    public static void setPetInPetMachine(){
        var name = "";
        while (name == null || name.isEmpty()){
            System.out.println("Informe o nome do pet");
            name = SCANNER.next();
        }
        var pet = new Pet(name);
        PET_MACHINE.setPet(pet);
        System.out.println("O pet " + pet.getName() + " foi colocado na máquina");
    }


/*
TODO: NÃO PERMITIR QUE A MÁQUINA SEJA LIMPA CASO TENHA PET NA MÁQUINA;
TODO: NÃO PERMITIR OUTRO PET NA MÁQUINA ATÉ A RETIRADA DO ATUAL;
*/

}
