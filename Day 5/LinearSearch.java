public class LinearSearch {

    public static void main(String[] args) {
        int[] array = { 33, 8, 71, 19, 56, 44, 27 };
        int target = 56;
        int steps = 0;
        boolean found = false;

        for (int i = 0; i < array.length; i++) {
            System.out.println("Chechking index " + i + " value " + array[i]);
            steps++;
            if (array[i] == target) {
                found = true;
                System.out.println("Found at index " + i);
                break;
            }
        }

        if (!found) {
            System.out.print("Not found in the array {");
            for (int i = 0; i < array.length - 1; i++) {
                System.out.print(array[i] + ", ");
            }
            System.out.print(array[array.length - 1] + "}");
        }

        System.out.println("Total Steps = " + steps);
    }
}