package Basic;

import java.util.Scanner;

public class ElectricityUnit {
	public static void main(String[] args) {
		Scanner read = new Scanner(System.in);
		
		//Input
		System.out.println("Usage of Electricity :");
		int unit=read.nextInt();
		
		//Condition
		if(unit<=100) {
			System.out.println("LOW USAGE");
		}
		else {
			if(unit<=300) {
				System.out.println("MEDIUM USAGE");
			}
			else{
				System.out.println("HIGH USAHE");
			}
		}
		read.close();
	}

}
