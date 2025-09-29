package engexercises2;
import java.util.Scanner;

public class ej1 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Tax calculator"); //Program name
		
		System.out.println("Tell me the price: ");
		double price = sc.nextDouble(); //The user must say the price of whatever he wants
		
		System.out.println("Let me know the value of the taxes: ");
		double taxes = sc.nextDouble(); //We ask for taxes
		
		price = price * (1 + taxes/100); //We use the pseudocode formula
		
		System.out.println("El precio con impuestos añadidos sería de: " + price); //This shows the final price
		
		sc.close();
	}

}
