package array;

import java.util.Scanner;

public class PrintFromkPositionMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter size of array:-");
		int n = sc.nextInt();
		
		int arr[] = new int[n];
		
		PrintFromkPosition p = new PrintFromkPosition();
		
		p.acceptValue(arr);
		
		System.out.println("Enter Position:-");
        int k = sc.nextInt();

        if (k >= 1 && k <= n) {
            p.PrintFromk(arr, k);
        } else {
            System.out.println("Invalid Position");
        }
	}

}
