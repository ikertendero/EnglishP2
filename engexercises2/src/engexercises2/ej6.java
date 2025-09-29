package engexercises2;

import java.util.Scanner;

public class ej6 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in); 
		
		System.out.println("How much people does the group have? ");
		int group = sc.nextInt(); //User says the quantity of people his class got

		System.out.println("How much people should the teams have? ");
		int teamSize = sc.nextInt(); //User says the size of each team
		
	    int teams = group / teamSize; //We get the quantity of teams
	    
	    System.out.println("There will be " + teams + " teams");
	    
	    int personsLeft = group % teamSize; //We get the quantity of people left without a team
	    
	    System.out.println(personsLeft + " person is/are left");
	    
	}

}
