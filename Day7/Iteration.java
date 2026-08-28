package day7;

public class Iteration {

    public static void main(String[] args) {

        for (int amount = 10000; amount > 0; amount = amount - 2000) {

            System.out.println("Withdraw ₹2000");
        }

        System.out.println("Withdraw completed");
    }
}