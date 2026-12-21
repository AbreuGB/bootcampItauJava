package level.intermediary.herancaPolimorfismo.exercicios.cinema;

public class TicketFamily extends Ticket {

    private static final double DISCOUNT = 0.05;
    private static final int PEOPLES = 3;

    private int peopleQuantity;

    public TicketFamily(String nameMovie, String languageType, double ticketPrice, int peopleQuantity) {
        super(nameMovie, languageType, ticketPrice);
        this.peopleQuantity = peopleQuantity;
    }

//    1 - 0.5, CONSTANTE DISCOUNT COM O OPERADOR RETORNA O RESULTADO DE FORMA OBJETIVA
    @Override
    public double getRealValue() {
        double totalValue = getTicketPrice() * peopleQuantity;

        return peopleQuantity > PEOPLES
                ? totalValue * (1 - DISCOUNT)
                : totalValue;
    }

/*
OPERADOR TERNÁRIO EXIGE EXPRESSÕES E NÃO PODE CONTER DECLARAÇÃO/COMANDO "RETURN
    @Override
    public double getRealValue() {
        double totalValue = getTicketPrice() * peopleQuantity;

        return peopleQuantity > PEOPLES
                ? totalValue - (totalValue * DISCOUNT)
                : totalValue;
    }
*/

/*
    @Override
    public double getRealValue() {
        double totalValue = getTicketPrice() * peopleQuantity;

        if (peopleQuantity > PEOPLES) {
            double discountValue = totalValue * DISCOUNT;
            return totalValue - discountValue;
        }

        return totalValue;
    }
*/

    public int getPeopleQuantity() {
        return peopleQuantity;
    }

    public void setPeopleQuantity(int peopleQuantity) {
        this.peopleQuantity = peopleQuantity;
    }
}
