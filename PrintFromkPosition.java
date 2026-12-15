package array;

import java.util.Scanner;

public class PrintFromkPosition {
	private static Scanner sc = new Scanner(System.in);
	
	public void acceptValue(int []y) {
		
		System.out.println("Enter Values in Array:-");
		for(int i = 0; i < y.length; i++) {
			y[i] = sc.nextInt();
		}
	}
	
	public void PrintFromk(int y[], int n) {
		System.out.println("From Position "+n);
		for(int i = n - 1; i < y.length; i++) {
			System.out.println(y[i]+" ");
		}
		
		for(int j = 0; j < n - 1; j++) {
			System.out.println(y[j]+" ");
		}
	}
}
