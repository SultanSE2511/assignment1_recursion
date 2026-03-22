public class Assignment1 {

    static void printDigits(int n) {
        if (n == 0) return;
        printDigits(n / 10);
        System.out.println(n % 10);
    }

    static int sum(int[] arr, int i) {
        if (i == arr.length) return 0;
        return arr[i] + sum(arr, i + 1);
    }
    static double average(int[] arr) {
        return (double) sum(arr, 0) / arr.length;
    }

    static boolean isPrime(int n, int i) {
        if (n < 2) return false;
        if (i == n) return true;
        if (n % i == 0) return false;
        return isPrime(n, i + 1);
    }

    static int factorial(int n) {
        if (n <= 1) return 1;
        return n * factorial(n - 1);
    }

    static int fibonacci(int n) {
        if (n == 0) return 0;
        if (n == 1) return 1;
        return fibonacci(n - 1) + fibonacci(n - 2);
    }

    static int power(int a, int n) {
        if (n == 0) return 1;
        return a * power(a, n - 1);
    }

    static void reversePrint(int[] arr, int i) {
        if (i < 0) return;
        System.out.print(arr[i] + " ");
        reversePrint(arr, i - 1);
    }

    static boolean onlyDigits(String s, int i) {
        if (i == s.length()) return true;
        if (!Character.isDigit(s.charAt(i))) return false;
        return onlyDigits(s, i + 1);
    }

    static int countChars(String s, int i) {
        if (i == s.length()) return 0;
        return 1 + countChars(s, i + 1);
    }

    static int gcd(int a, int b) {
        if (b == 0) return a;
        return gcd(b, a % b);
    }

}
