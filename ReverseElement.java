package array;

import java.util.Scanner;

public class ReverseElement {
	private static Scanner sc = new Scanner(System.in);
	
	public void acceptValue(int []y) {
		
		System.out.println("Enter Values in Array:-");
		for(int i = 0; i < y.length; i++) {
			y[i] = sc.nextInt();
		}
	}
	
	public void ReverseElement(int y[]) {
		int temp;
		
		for(int i = 0; i < y.length / 2; i++) {
			temp = y[i];
			y[i] = y[y.length - 1 - i];
			y[y.length - 1 - i] = temp;
		}
		
		for(int i = 0; i < y.length; i++) {
			System.out.println(y[i]+" ");
		}
	}
}
