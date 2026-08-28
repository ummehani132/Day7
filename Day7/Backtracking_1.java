package day7;
public class Backtracking_1 {

    static String requiredProduct = "Laptop";

    static void checkProduct(String product) {

        System.out.println("Checking product: " + product);

        if (product.equals(requiredProduct)) {

            System.out.println("Product found: " + product);

        } else {

            System.out.println("Not the required product. Check another.");

        }
    }

    public static void main(String[] args) {

        String[] products = {"Mobile", "Headphones", "Keyboard", "Laptop"};

        for (String product : products) {

            checkProduct(product);

            if (product.equals(requiredProduct)) {

                break;
            }
        }
    }
}