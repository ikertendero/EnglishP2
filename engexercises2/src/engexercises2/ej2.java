package engexercises2;
import java.util.Scanner;

public class ej2 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("How old are you? ");
		int yearsUser = sc.nextInt(); //We ask for the age
		
		System.out.println("In what year are you living right now? ");
		int yearNow = sc.nextInt(); //We ask the user for the year, we could have just set a "int year = 2025" but I'd prefer asking for it in case the program is used in the future.

		int result = yearNow - yearsUser; //Simple calc
		System.out.println("Naciste en el año: " + result ); 
		
		sc.close();
	}

}
