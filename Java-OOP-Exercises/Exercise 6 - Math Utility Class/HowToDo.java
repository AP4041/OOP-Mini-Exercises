import java.util.Scanner;

/**
 * ?? MATH UTILITY CLASS
 * 
 * ?? DESCRIPTION:
 * Create a utility class with static mathematical operations.
 * 
 * ?? LEARNING OBJECTIVES:
 * - Understand static methods and fields
 * - Implement mathematical algorithms
 * - Practice input validation
 * 
 * ?? REQUIREMENTS:
 * 
 * MathUtils Class:
 * ? Static Methods:
 *    - factorial(n): Calculate factorial of n
 *    - isPrime(n): Check if number is prime
 *    - gcd(a, b): Find greatest common divisor
 *    - power(base, exponent): Calculate power
 *    - fibonacci(n): Return nth Fibonacci number
 * 
 * ? Validation Rules:
 *    - All methods should validate inputs
 *    - Return appropriate error values
 * 
 * ? Utility Class Design:
 *    - Private constructor to prevent instantiation
 *    - All methods and fields should be static
 * 
 * ?? EXTRA CHALLENGE:
 * - Add statistical methods
 * - Implement combinatorial functions
 * - Add number theory functions
 * 
 * ?? IMPLEMENTATION TIPS:
 * 1. Make constructor private
 * 2. Implement simplest methods first
 * 3. Use iterative approaches
 * 4. Test each method thoroughly
 */

public class HowToDo {
    // This file contains the exercise description and requirements
    // Use this as a guide to implement your solution
    

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        while (true) {
            System.out.println("\n===== MATH UTILITY MENU =====");
            System.out.println("1. Factorial");
            System.out.println("2. Prime Check");
            System.out.println("3. GCD");
            System.out.println("4. LCM");
            System.out.println("5. Power");
            System.out.println("6. Fibonacci");
            System.out.println("0. Exit");
            System.out.print("Choose an option: ");

            int choice = input.nextInt();

            switch (choice) {
                case 1 -> {
                    System.out.print("Enter n: ");
                    int n = input.nextInt();
                    System.out.println("Factorial = " + MathUtils.factorial(n));
                }
                case 2 -> {
                    System.out.print("Enter number: ");
                    int n = input.nextInt();
                    System.out.println("Prime? " + MathUtils.isPrime(n));
                }
                case 3 -> {
                    System.out.print("Enter a: ");
                    int a = input.nextInt();
                    System.out.print("Enter b: ");
                    int b = input.nextInt();
                    System.out.println("GCD = " + MathUtils.gcd(a, b));
                }
                case 4 -> {
                    System.out.print("Enter a: ");
                    int a = input.nextInt();
                    System.out.print("Enter b: ");
                    int b = input.nextInt();
                    System.out.println("LCM = " + MathUtils.lcm(a, b));
                }
                case 5 -> {
                    System.out.print("Base: ");
                    double base = input.nextDouble();
                    System.out.print("Exponent: ");
                    int exp = input.nextInt();
                    System.out.println("Result = " + MathUtils.power(base, exp));
                }
                case 6 -> {
                    System.out.print("Enter n: ");
                    int n = input.nextInt();
                    System.out.println("Fibonacci = " + MathUtils.fibonacci(n));
                }
                case 0 -> {
                    System.out.println("Exiting program...");
                    return;
                }
                default -> System.out.println("Invalid option! Try again.");
            }
        }
    }
}
