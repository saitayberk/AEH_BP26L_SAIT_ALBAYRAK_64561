public class mySixthApp {

    public static void main(String[] args) {

        int n = 5;

        // Iterative hesaplama
        long startIterative = System.nanoTime();
        long resultIterative = factorialIterative(n);
        long endIterative = System.nanoTime();

        // Recursive hesaplama
        long startRecursive = System.nanoTime();
        long resultRecursive = factorialRecursive(n);
        long endRecursive = System.nanoTime();

        // Sonuçlar
        System.out.println("Number: " + n);

        System.out.println("Iterative factorial: " + resultIterative);
        System.out.println("Iterative time: " + (endIterative - startIterative) + " ns");

        System.out.println("Recursive factorial: " + resultRecursive);
        System.out.println("Recursive time: " + (endRecursive - startRecursive) + " ns");
    }

    // Iterative method
    public static long factorialIterative(int n) {
        long result = 1;

        for (int i = 1; i <= n; i++) {
            result *= i;
        }

        return result;
    }

    // Recursive method
    public static long factorialRecursive(int n) {
        if (n <= 1) {
            return 1;
        }
        return n * factorialRecursive(n - 1);
    }
}

