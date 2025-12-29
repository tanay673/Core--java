package elc;

import blc.Address;
import blc.Details;

public class DetailsApp {

	public static void main(String[] args) {
		
		Address ad = new Address("Neharu nagar");
		
		Details d1 = new Details(101, 22, ad);
		
		Details d2 = new Details(d1);
		
		ad.setAddr("delhi");
		
		System.out.println(d1);
		
		System.out.println(d2);
	}

}
