package elc;

import java.util.Scanner;

import blc.CardType;
import blc.CardsOnOffer;
import blc.Customer;

public class CreditCardApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your name : ");
        String name = sc.nextLine();

        System.out.println("Enter your CIBIL score");
        int creditPoints = Integer.parseInt(sc.nextLine());

        Customer c1 = new Customer(name, creditPoints);
        CardType cardC1 = CardsOnOffer.getOfferedCard(c1);
        System.out.println(cardC1);

        // System.out.println(CardsOnOffer.getOfferedCard(c1));
        sc.close();
        
    }
}
