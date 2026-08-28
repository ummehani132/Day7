package day7;

public class Withdraww {

    public static void main(String[] args) {

        int amount = 10000;

        while (amount > 0) {

            System.out.println("Withdraw ₹2000");

            amount = amount - 2000;
        }

        System.out.println("Withdraw completed");
    }
}