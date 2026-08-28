package day7;

public class Withdraw {

    static void withdraw(int amount) {

        if (amount == 0) {
            System.out.println("Withdraw completed");
            return;
        }

        System.out.println("Withdraw ₹2000");

        withdraw(amount - 2000);
    }

    public static void main(String[] args) {

        withdraw(10000);

    }
}