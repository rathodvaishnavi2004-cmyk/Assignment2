package Basic;

import java.util.Scanner;

public class Addition {
	public static void main(String[] args) {
		Scanner read = new Scanner(System.in);
		
		//Input
		System.out.println("Enter First Number : ");
		int a=read.nextInt();
		
		System.out.println("Enter Second Number : ");
		int b=read.nextInt();
		
		//Logic
		int c=a+b;
		
		//Output
		System.out.println("Addition :"+c);
		read.close();
	}

}
