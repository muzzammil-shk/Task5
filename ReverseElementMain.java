package array;

import java.util.Scanner;

public class ReverseElementMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter size of array:-");
		int n = sc.nextInt();
		
		int arr[] = new int[n];
		
		ReverseElement r = new ReverseElement();
		
		r.acceptValue(arr);
		r.ReverseElement(arr);
	}

}
