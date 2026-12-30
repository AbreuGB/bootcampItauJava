package level.intermediary.herancaPolimorfismo.exercicios.cinema;

public class Ticket {

    private static final double TICKET_VALUE = 40.0;

//    DECLARACAO DAS VARIAVEIS/PROPRIEDADES/CAMPOS
    private double ticketPrice;
    private Movie movie;

//  COMANDO: ALT + INSERT, É POSSIVEL CRIAR OS CONTRUCTS, GETTERS E SETTER

// CONSTRUCTS, QUE SERVEM PRA ACESSAR OS ATRIBUTOS/PROPRIEDADES DA CLASSE
// CONSTRUTOR: É EXECUTADO AUTOMATICAMENTE NA CRIAÇÃO DO OBJETO COM new.
// ELE SERVE PARA INICIALIZAR OS ATRIBUTOS LOGO NO MOMENTO DA CRIAÇÃO.
// COMO TODO INGRESSO PRECISA DESSAS INFORMAÇÕES POSSO MONTAR TODOS PARAMETROS JUNTOS DENTRO DO PARENTESES
    public Ticket(Movie movie) {
        this.movie = movie;
        this.ticketPrice = TICKET_VALUE;
    }

    //  GETTER, PARA LER/OBTER O NOME DO FILME
    public double getTicketPrice() {
        return ticketPrice;
    }

//    public Movie getMovie() {
//        return movie;
//    }

    //  MÉTODO PARA RETORNAR O VALOR REAL DOS INGRESSOS APÓS CÁLCULO: MEIA OU FAMILIA
    public double getRealValue() {
        return ticketPrice;
    }

    public void setTicketPrice(double ticketPrice) {
        this.ticketPrice = ticketPrice;
    }
}
