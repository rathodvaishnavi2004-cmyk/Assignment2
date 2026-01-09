package Basic;

import java.util.Scanner;

public class LoanApprovalSystem {
	public static void main(String[] args) {
		Scanner read = new Scanner(System.in);
		
		int age=read.nextInt();
		double salary=read.nextDouble();
		int  creditStore=read.nextInt();
		
		//Condition
		if(age>=21) {
			if(salary>=25000 && creditStore>=700) {
				System.out.println("LOAN APPPROVED");	
			}
			else{
				System.out.println("LOAN REJECTED");
			}
		}
		else{
			System.out.println("LOAN REJECTED");
		}
		read.close();
	}
}
