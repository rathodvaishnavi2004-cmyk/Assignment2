package Basic;

import java.util.Scanner;

public class Grade {
	public static void main(String[] args) {
		Scanner read = new Scanner(System.in);
	
				
				System.out.print("Enter Your Percentage : ");
				float per = read.nextFloat();
				
				if(per >= 90.0f) {
					System.out.print("A");
				}
				else if(per >= 75.0f) {
						System.out.print("B");
				}
				else if(per >= 60.0f) {
						System.out.print("c");
					}
				else if (per >= 35.0f) {
						System.out.print("D");
					}
				else {
					System.out.print("Fail");
				}
				read.close();
			}

		}