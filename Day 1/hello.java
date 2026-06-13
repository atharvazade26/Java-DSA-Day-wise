public class hello {
    public static void main(String[] args) {
        int[] a = new int[50];
        for (int b = 0; b < 50; b++) {
            a[b] = b * 800;
        }
        for (int i = 0; i < 50; i++) {
            System.out.println(a[i]);
        }
    }
}