// practice for binary search in lecture
public class BinarySearch {
    public static void main(String[] args) {
        int[] array = { 3, 11, 23, 37, 52, 68, 79 };
        int target = 37;
        int left = 0;
        int right = array.length - 1;
        int result = -1;
        int step = 0;
        while (left <= right && result == -1) {
            int mid = (left + right) / 2;
            step++;
            System.out.println("\nStep " + step);
            System.out.println("Left = " + left);
            System.out.println("Right = " + right);
            System.out.println("Mid = " + mid);
            System.out.println("Mid Value = " + array[mid]);

            if (array[mid] == target) {
                result = mid;
            } else if (target > array[mid]) {
                left = mid + 1;
            } else if (target < array[mid]) {
                right = mid - 1;
            }
        }
        if (result == -1) {
            System.out.print("Target = " + target + " not found in the array {");
            for (int i = 0; i < array.length - 1; i++) {
                System.out.print(array[i] + ", ");
            }
            System.out.print(array[array.length - 1] + "}");
        } else {
            System.out.println("Target = " + target + " found at index = " + result);
        }
    }
}