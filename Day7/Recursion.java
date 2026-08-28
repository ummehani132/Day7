package day7;

public class Recursion {
	static void count (int n) {
		if (n==0) {
			return;
		}
		System.out.println("Calling count("+n+")");
		count(n-1);
		System.out.println("Returning from count("+n+")");
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		count(5);

	}

}
