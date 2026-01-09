package Challenges;

import java.util.Scanner;

public class Challenge11 {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int b=sc.nextInt();
		int a[]= {1,2,-3,4,-5};
		int num=0;
		for(int i=0;i<a.length;i++) {
			if(a[i]==b) {
				num++;
			}
		}
		if(num>0) {
			System.out.println("Element Found");
		}
		else {
			System.out.println("Element Not Found");
		}
	}

}
