package engexercises2;

import java.util.Scanner;

public class ej3 {
	public static void main(String[] args) {
	Scanner sc = new Scanner(System.in); 
		
		System.out.println("Lenght of the rectangle: ");
		double length= sc.nextDouble(); //User says the length
		
		System.out.println("Height of the rectangle: ");
		double height = sc.nextDouble(); //User says the height
		
		double area = length * height;
		double perimeter = 2 * (length + height); //We use both formulas
		
		System.out.println("The area is " + area + " and the perimeter is " + perimeter); //And then, we show the result
		
		sc.close();
		
	}
	
}
