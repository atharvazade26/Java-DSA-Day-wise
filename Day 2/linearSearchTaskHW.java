// Homework for Linear Search in an array
public class linearSearchTaskHW {
    public static void main(String[] args) {
        int[] array = { 18, 35, 7, 92, 44, 61, 29 };
        int target = 44;
        boolean found = false;

        for (int i = 0; i < array.length; i++) {
            System.out.println("Index = " + i + "Value = " + array[i]);
            if (array[i] == target) {
                found = true;
                System.out.println("Target = " + target + " found at index = " + i);
            }
        }

        if (!found) {
            System.out.print("Target = " + target + " not found in the array {");
            for (int i = 0; i < array.length - 1; i++) {
                System.out.print(array[i] + ", ");
            }
            System.out.print(array[array.length - 1] + "}");
        }
    }
}