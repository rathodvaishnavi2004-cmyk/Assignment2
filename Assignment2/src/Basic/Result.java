package Basic;

import java.util.Scanner;

public class Result {
	public static void main(String[] args) {
		Scanner read= new Scanner(System.in);
		
		//Input
		System.out.println("Enter Percentage : ");
		float n=read.nextInt();
		
		if(n>40.0f) {
			System.out.println("Pass");
		}
		else {
			System.out.println("Fail");
			read.close();
		}
	}

}
