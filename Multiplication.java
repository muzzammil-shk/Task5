package array2D;

import java.util.Scanner;

public class Multiplication {
	
	private static Scanner sc = new Scanner(System.in);
	
	public void acceptData(int y[][]) {
		System.out.println("Enter Values in Array:-");
		for(int i = 0; i < y.length; i++) {
			for(int j = 0; j < y[i].length; j++) {
				y[i][j] = sc.nextInt();
			}
		}
	}
	
	public void showData(int y[][]) {
		System.out.println("Values From Array:-");
		for(int i = 0; i < y.length; i++) {
			for(int j = 0; j < y[i].length; j++) {
				System.out.print(y[i][j]+" ");
			}
			System.out.println();
		}
	}
	
	public void multiplicationArray(int x[][], int y[][], int z[][]) {		//Multiplication
		System.out.println("Multiplication of Array:-");
		for(int i = 0; i < 3; i++) {
			for(int j = 0; j < 3; j++) {
				z[i][j] = x[i][j] * y[i][j];
			}
		}
	}
}
