public static void main(String[] args) {
    System.out.println("Task 1:");
    Assignment1.printDigits(5481);

    System.out.println("\nTask 2:");
    int[] arr = {3, 2, 4, 1};
    System.out.println("Average = " + Assignment1.average(arr));

    System.out.println("\nTask 3:");
    System.out.println(Assignment1.isPrime(7, 2) ? "Prime" : "Composite");

    System.out.println("\nTask 4:");
    System.out.println("Factorial(5) = " + Assignment1.factorial(5));

    System.out.println("\nTask 5:");
    System.out.println("Fibonacci(5) = " + Assignment1.fibonacci(5));

    System.out.println("\nTask 6:");
    System.out.println("Power(2,10) = " + Assignment1.power(2, 10));

    System.out.println("\nTask 7:");
    int[] nums = {4, 1, 4, 6, 2};
    Assignment1.reversePrint(nums, nums.length - 1);

    System.out.println("\n\nTask 8:");
    System.out.println(Assignment1.onlyDigits("123456", 0) ? "Yes" : "No");
    System.out.println(Assignment1.onlyDigits("123a12", 0) ? "Yes" : "No");

    System.out.println("\nTask 9:");
    System.out.println("Count = " + Assignment1.countChars("hello", 0));

    System.out.println("\nTask 10:");
    System.out.println("GCD(32,48) = " + Assignment1.gcd(32, 48));
}

