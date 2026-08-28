package day7;

public class Backtracking {
	static String correctPassword = "231";
	static void tryPassword(String password) {
		System.out.println("Trying:"+password);
		if(password.equals(correctPassword)) {
			System.out.println("Password found:"+password);
			return;
		}
		System.out.println("Wrong Password. Go back and try another");
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
             tryPassword("123");
             tryPassword("132");
             tryPassword("321");
             tryPassword("213");
             tryPassword("231");
	}

}
