// Homework for Binary Search in an array
public class BinarySearch {
    public static void main(String[] args) {

        int[] array = { 9, 21, 34, 48, 57, 66, 83 };
        int target = 66;
        int left = 0;
        int right = array.length - 1;
        int result = -1;
        int step = 0;

        while (left <= right && result == -1) {
            int mid = (left + right) / 2;
            step++;
            System.out.println("Left = " + left);
            System.out.println("Right = " + right);
            System.out.println("Mid = " + mid);
            System.out.println("Mid Value = " + array[mid] + "\n");

            if (array[mid] == target) {
                result = mid;
            } else if (target > array[mid]) {
                left = mid + 1;
            } else if (target < array[mid]) {
                right = mid - 1;
            }
        }

        if (result == -1) {
            System.out.print("Not found in the array {");
            for (int i = 0; i < array.length - 1; i++) {
                System.out.print(array[i] + ", ");
            }
            System.out.print(array[array.length - 1] + "}");
        } else {
            System.out.println("Found at index = " + result);
        }

        System.out.println("\nTotal Steps taken = " + step);

    }
}
