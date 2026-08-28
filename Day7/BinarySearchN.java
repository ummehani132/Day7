 package day7;
 public class BinarySearchN {

    public static int searchPerson(String[] names, String targetName) {

        int left = 0;
        int right = names.length - 1;

        while (left <= right) {

            int mid = (left + right) / 2;

            System.out.println("Checking: " + names[mid]);

            if (names[mid].equals(targetName)) {

                return mid;

            } else if (targetName.compareTo(names[mid]) > 0) {

                left = mid + 1;

            } else {

                right = mid - 1;
            }
        }

        return -1;
    }

    public static void main(String[] args) {

        String[] names = {
            "Arjun",
            "Kiran",
            "Meera",
            "Neha",
            "Priya",
            "Rahul",
            "Sanjay",
            "Sneha",
            "Varun"
        };

        String targetName = "Sanjay";

        int result = searchPerson(names, targetName);

        if (result != -1) {

            System.out.println("Person found at index: " + result);

        } else {

            System.out.println("Person not found");
        }
    }
}