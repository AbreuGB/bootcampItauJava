package level.intermediary.herancaPolimorfismo.exercicios.cinema;

public class HalfPriceTicket extends Ticket {

//  COMANDO: ALT + ENTER, APÓS EXTENDER CLASSE PAI É POSSIVEL CRIAR O CONSTRUCT SUPER

//  O CONSTRUCT SUPER SERVE PARA CHAMAR O CONSTRUTOR DA CLASSE PAI (Ticket).
//  ELE ENVIA AO CONSTRUTOR PAI OS VALORES RECEBIDOS NOS PARÂMETROS DA CLASSE FILHA.
//  DENTRO DOS PARENTESES SÃO (PARAMENTROS)
    public HalfPriceTicket(String nameMovie, String languageType, double ticketPrice) {
        super(nameMovie, languageType, ticketPrice);
//      super (OS ARGUMENTOS) PASSADOS NO new ENTRAM NOS PARÂMETROS DA CLASSE FILHA.
//      EM SEGUIDA, ELES SÃO ENVIADOS AO CONSTRUTOR DE Ticket PARA INICIALIZAR OS ATRIBUTOS HERDADOS.
    }

//  CHAMEI O MÉTODO DA CLASSE PAI (Ticket), E ELE JÁ SOBRESCREVEU COM A ANOTAÇÃO @Override, PARA QUE QUANdO O OBJETO FOR DO TIPO DA CLASSE (HalfPriceTicket), UTILIZAR ESSE MÉTODO AO INVÉS DO PRESENTE NA CLASSE PAI.
    @Override
    public double getRealValue() {
//      NÃO PRECISA USAR O SUPER, POIS JÁ VOU ESTAR CHAMANDO O GET DA CLASSE PAI
        return (getTicketPrice() / 2);
    }


}
