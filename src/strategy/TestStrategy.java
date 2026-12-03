package strategy;

public class TestStrategy {

	public static void main(String[] args) {
		ShoppingCart studentShoppingCart = new ShoppingCart(new StudentDiscount());
		ShoppingCart pensionerShoppingCart = new ShoppingCart(new PensionersDiscount());
		
		double amount = 100;
		
		System.out.println("Cena za studente: " + studentShoppingCart.calculateTotal(amount));
		System.out.println("Cena za penzionere: " + pensionerShoppingCart.calculateTotal(amount));
	
		//Crtež:
		//ObjectOutputStream - klasa u jeziku Java koja omogućava pisanje objekata u tok podataka (stream)
		//ObjectInputStream
		
		//Tekstualni dokument (frame - textArea)
		//BuffredWriter - klasa u jeziku Java koja omogućava pisanje podataka u tok podatak (stram)
		//BuffredReader* 
		
	}

}
