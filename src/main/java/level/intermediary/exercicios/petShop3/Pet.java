package level.intermediary.exercicios.petShop3;

public class Pet {
    private final String name;

    private boolean clean;

//    Constructor, atalho: alt+insert , para criar o construtor de todos os atributos da classe, nesse caso, name e clean
    public Pet(String name) {
        this.name = name;
        this.clean = false;
    }
//    --------SOBRECARGA--------
    public Pet(String name, boolean clean) {
        this.name = name;
        this.clean = false;
    }




//    atalho: alt+insert , para criar os getters e setters de todos os atributos da classe, nesse caso, name e clean

//    o getter é um metodo que retorna o valor de um atributo da classe, nesse caso, name e clean
    public String getName() {
        return name;
    }

    public boolean isClean() {
        return clean;
    }

    public void setClean(boolean clean) {
        this.clean = clean;
    }
}
