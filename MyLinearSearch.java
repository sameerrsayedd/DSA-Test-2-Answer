public class MyLinearSearch {
    public static void main(String[] args) {

        int[] arr = {33, 8, 71, 19, 56, 44, 27};
        int target = 56;
        int steps = 0;
        boolean found = false;

        for (int i = 0; i < arr.length; i++) {
            steps++;
            System.out.println("Checking index " + i + " value " + arr[i]);

            if (arr[i] == target) {
                System.out.println("Found at index " + i);
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Not Found");
        }

        System.out.println("Total Steps = " + steps);
    }
}