package Basic;

import java.util.Scanner;

public class EmployeeBonus {
	public static void main(String[] args) {
		Scanner read = new Scanner(System.in);
		
		//Input
		int salary = read.nextInt();
		int experience = read.nextInt();
		
		//Condition
		if(salary >= 30000 && experience >= 3) {
			
		//Output	
			System.out.println("BONUS ELIGIBLE");
		}
		else{
			System.out.println("NOT ELIGIBLE");
		}
		read.close();
	}

}
