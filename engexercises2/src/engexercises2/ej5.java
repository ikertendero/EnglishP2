package engexercises2;

import java.util.Scanner;

public class ej5 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in); 
		
		System.out.println("Weight of the person: ");
		double weight= sc.nextDouble(); //User says the Weight
		
		System.out.println("Height of the person: ");
		double height = sc.nextDouble(); //User says the Height
		
		height = height * height; //Square of the height
		
		double bmi = weight / height; //Formula for the BMI
		
		System.out.println("The BMI of that person is: " + bmi);

		sc.close();
	}

}
