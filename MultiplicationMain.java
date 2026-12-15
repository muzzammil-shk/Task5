package array2D;

public class MultiplicationMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a[][] = new int[3][3];
		int b[][] = new int[3][3];
		int c[][] = new int[3][3];
		
		Multiplication m = new Multiplication();
		
		m.acceptData(a);
		m.acceptData(b);
		m.showData(a);
		m.showData(b);
		m.multiplicationArray(a, b, c);
		m.showData(c);
	}

}
