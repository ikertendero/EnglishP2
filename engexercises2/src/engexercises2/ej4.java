package engexercises2;

import java.util.Scanner;

public class ej4 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in); 

		System.out.println("Enter the pounds you want to convert: ");
		double pounds = sc.nextDouble(); //The user says the pounds
		
		double kg = pounds / 2.2; //We do the conversion
		
		System.out.println("That would be " + kg + "kg!");
			
	}

}
	
