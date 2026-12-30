package level.intermediary.herancaPolimorfismo.exercicios.cinema;

public class Movie {

    private String nameMovie;
    private String languageType;

    public Movie(String nameMovie, String languageType) {
        this.nameMovie = nameMovie;
        this.languageType = languageType;
    }

    public String getNameMovie() {
        return nameMovie;
    }

/*
   public void setNameMovie(String novoNomeDoFilme) {
   this.nameMovie = novoNomeDoFilme;
*/
//  SETTER, PRA ALTETAR O NOME DO FILME
//  String nameMovie É UM PARAMETRO
    public void setNameMovie(String nameMovie) {
        this.nameMovie = nameMovie;
//          atributo = (recebe) o valor ALTERADO/SETADO, QUANDO FOR SETADO SERÁ CRIADO O "ARGUMENTO"
//      O atributo deste objeto recebe o valor passado no parâmetro.
//      O argumento, que será o Matrix por exemplo, é informado na chamada: ingresso.setNameMovie("Matrix")
    }

    public String getLanguageType() {
        return languageType;
    }

    public void setLanguageType(String languageType) {
        this.languageType = languageType;
    }

}
