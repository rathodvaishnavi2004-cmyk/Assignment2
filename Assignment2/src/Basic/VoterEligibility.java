package Basic;

import java.util.Scanner;

public class VoterEligibility {
	public static void main(String[] args) {
		Scanner read = new Scanner(System.in);
		
		//Input
		System.out.println("Enter The Person Age : ");
		int age=read.nextInt();
		
		//Condition
		if(age >= 18) {
			
		//Output	
			System.out.println("ELIGIBLE");
		}
		else {
			System.out.println("NOT ELIGIBLE");
		}
	}

}
