package Basic;

import java.util.Scanner;

public class MinimalBalanceCheck {
	public static void main(String[] args) {
		Scanner read = new Scanner(System.in);
	
	//Input
	System.out.println("Check Balance :");
	double balance = read.nextDouble(); 
	
	//Condition
	if(balance >= 1000) { 
		
	//Output	
		System.out.println("BALANCE OK");
	}
	else {
		System.out.println("LOW BALANCE");
	}
	read.close();
  }
}
