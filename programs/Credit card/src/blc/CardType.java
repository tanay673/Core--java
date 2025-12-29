package blc;

public class CardType {
    private Customer customer;
    private String cardType;
    
    public CardType(Customer customer, String cardType) {
        this.customer = customer;
        this.cardType = cardType;
    }

    @Override
    public String toString() {
        return "The Customer '"+this.customer+"' is eligible for '"+cardType+"' Card";
    }

    
}
