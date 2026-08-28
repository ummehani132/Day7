package day7;

public class BinaryN {

    public static void main(String[] args) {

        String[] arr = {
            "Ansh", "Ansh",
            "Rahul", "Rahul", "Rahul",
            "Sam", "Sam",
            "Sara", "Sara",
            "Zoya", "Zoya"
        };

        String target = "Rahul";

        int first = -1;
        int last = -1;

        int start = 0;
        int end = arr.length - 1;

        
        while (start <= end) {

            int mid = (start + end) / 2;

            if (arr[mid].equals(target)) {

                first = mid;
                end = mid - 1;

            } else if (arr[mid].compareTo(target) < 0) {

                start = mid + 1;

            } else {

                end = mid - 1;
            }
        }

      
        start = 0;
        end = arr.length - 1;

        while (start <= end) {

            int mid = (start + end) / 2;

            if (arr[mid].equals(target)) {

                last = mid;
                start = mid + 1;

            } else if (arr[mid].compareTo(target) < 0) {

                start = mid + 1;

            } else {

                end = mid - 1;
            }
        }

        System.out.println("First = " + first);
        System.out.println("Last = " + last);
    }
}