package Challenges;

public class Challenge5 {
	public static void main(String []args) {
		int array[]= {1,2,3,4,5};
		int max=0;
		for(int i=0;i<array.length;i++) {
			if(max<array[i]) {
				max=array[i];
			}
		}
		System.out.println(max);
		
	}

}
