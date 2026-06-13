public class FactorialByRecursion {
    public static void main(String[] args) {
        int number = 11;

        System.out.println("\nFactorial of " + number + " is " + factorial(number));
    }

    static int factorial(int number) {
        int n = number;
        if (n == 1 || n == 0) {
            System.out.println("Base Condition Reached: n = " + n);
            return 1;
        }
        System.out.println("multiplying n = " + n);
        return n * factorial(n - 1);
    }
}