// practice for linear search in lecture
public class linearSearchTask {
    public static void main(String[] args) {
        int[] numbers = { 5, 12, 19, 28, 33, 47, 56 };
        int target = 100;
        boolean found = false;
        for (int i = 0; i < numbers.length; i++) {
            if (numbers[i] == target) {
                System.out.println(target + " found in the array numbers at index " + i);
                found = true;
            }
        }
        if (!found) {
            System.out.println(target + " not found in the array numbers");
        }

    }
}
