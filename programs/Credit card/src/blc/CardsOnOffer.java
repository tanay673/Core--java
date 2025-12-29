package blc;

public class CardsOnOffer {

    public static CardType getOfferedCard(Customer cust) {
        if (cust.getCreditPoints() > 1000) {
            return new CardType(cust, "Platinum");
        } else if (cust.getCreditPoints() > 500) {
            return new CardType(cust, "Gold");
        }
        else if (cust.getCreditPoints() >100) {
            return new CardType(cust, "Silver");
        }
        else{
            return new CardType(cust, "EMI");
        }
    }
}
