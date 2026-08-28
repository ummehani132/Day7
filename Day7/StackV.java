package day7;

public class StackV {
	static void methodA() {
		System.out.println("Inside methodA");
		methodB();
		System.out.println("Back to methodA");
	}
	static void methodB() {
		System.out.println("Inside methodB");
		
		
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
        System.out.println("Inside main");
        methodA();
        System.out.println("Back to main");
	}

}
