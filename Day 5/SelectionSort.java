public class SelectionSort {
    public static void main(String[] args) {

        int[] array = { 52, 18, 37, 9, 64 };

        System.out.print("Before Sorting: ");
        printArray(array);

        selectionSort(array);

        System.out.print("\nAfter Sorting:  ");
        printArray(array);
    }

    // PRINT ARRAY METHOD
    static void printArray(int[] arr) {
        int n = arr.length;

        System.out.print("{");
        for (int i = 0; i < n - 1; i++) {
            System.out.print(arr[i] + ", ");
        }
        System.out.print(arr[n - 1] + "}");
        System.out.println();
    }

    // SELECTION SORT METHOD
    static void selectionSort(int[] arr) {
        int n = arr.length;

        for (int pass = 0; pass < n - 1; pass++) {

            int minIndex = pass;

            System.out.println("\n--- Pass " + (pass + 1) + " ---");
            System.out.println("Assumed minimum: " + arr[minIndex]
                    + " at index " + minIndex);

            for (int j = pass + 1; j < n; j++) {
                if (arr[j] < arr[minIndex]) {
                    minIndex = j;
                    System.out.println("New minimum found: "
                            + arr[minIndex]
                            + " at index " + minIndex);
                }
            }

            if (minIndex != pass) {
                int temp = arr[pass];
                arr[pass] = arr[minIndex];
                arr[minIndex] = temp;
                System.out.println("Swapped: " + arr[pass]
                        + " to index " + pass);
            } else {
                System.out.println("No swap needed!");
            }

            System.out.print("Array after Pass "
                    + (pass + 1) + ": ");
            printArray(arr);
        }
    }
}