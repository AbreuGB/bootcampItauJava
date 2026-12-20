package level.intermediary.Encapsulamento.exercicios.petShop3;

public class PetMachine {

    private boolean clean = true;

    private int water = 30;

    private int shampoo = 10;

    private Pet pet;


    public void takeAShowerPet() {
        if (this.pet == null) {
            System.out.println("Nenhum pet posicionado. Coloque o pet na máquina para iniciar o banho");
            return;
        }
        this.water -= 10;
        this.shampoo -= 2;
        pet.setClean(true);
        System.out.println("Banho concluído! O pet " + pet.getName() + " está limpo");
    }

    public void addWater() {
        if (water == 30) {
            System.out.println("A capacidade de água da máquina está no máximo");
            return;
        }
        water += 2;
    }

//
    public void addShampoo() {
        if (shampoo == 10) {
        System.out.println("A capacidade de shampoo da máquina está no máximo");
        }
        shampoo += 2;
    }
    public int getWater() {
        return water;
    }

    public int getShampoo() {
        return shampoo;
    }

    public boolean hasPet(){
        return pet != null;
    }

    public Pet getPet() {
        return pet;
    }


//
    public void setPet(Pet pet) {
        if (!this.clean) {
            System.out.println("A máquina está suja, para colocar o pet é necessário limpa-la");
            return;
        }
        if (this.pet != null) {
            System.out.println("O pet " + this.pet.getName() + " está na máquina no momento");
            return;
        }
        this.pet = pet;
    }

    public void removePet() {
        if (this.pet == null) {
            System.out.println("O pet" + this.pet.getName() + " foi tirado da máquina");
            return;
        }
        this.clean = this.pet.isClean();
        System.out.println("Banho Finalizado! Liberando o pet " + this.pet.getName() + " limpo");
        this.pet = null;
    }

    public void wash() {
        this.water -=10;
        this.shampoo -= 2;
        this.clean = true;
        System.out.println("A máquina foi limpa");
    }
}
