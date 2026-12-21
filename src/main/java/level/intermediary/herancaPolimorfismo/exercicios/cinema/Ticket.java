package level.intermediary.herancaPolimorfismo.exercicios.cinema;

public class Ticket {

//    DECLARACAO DAS VARIAVEIS/PROPRIEDADES/CAMPOS
    private String nameMovie;
    private String languageType;
    private double ticketPrice;

//  COMANDO: ALT + INSERT, É POSSIVEL CRIAR OS CONTRUCTS, GETTERS E SETTER

// CONSTRUCTS, QUE SERVEM PRA ACESSAR OS ATRIBUTOS/PROPRIEDADES DA CLASSE
// CONSTRUTOR: É EXECUTADO AUTOMATICAMENTE NA CRIAÇÃO DO OBJETO COM new.
// ELE SERVE PARA INICIALIZAR OS ATRIBUTOS LOGO NO MOMENTO DA CRIAÇÃO.
// COMO TODO INGRESSO PRECISA DESSAS INFORMAÇÕES POSSO MONTAR TODOS PARAMETROS JUNTOS DENTRO DO PARENTESES
    public Ticket(String nameMovie, String languageType, double ticketPrice) {
        this.nameMovie = nameMovie;
        this.languageType = languageType;
        this.ticketPrice = ticketPrice;
    }

//  GETTER, PARA LER/OBTER O NOME DO FILME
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

    public double getTicketPrice() {
        return ticketPrice;
    }

//  MÉTODO PARA RETORNAR O VALOR REAL DOS INGRESSOS APÓS CÁLCULO: MEIA OU FAMILIA
    public double getRealValue() {
        return ticketPrice;
    }

    public void setTicketPrice(double ticketPrice) {
        this.ticketPrice = ticketPrice;
    }
}
