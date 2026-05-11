package tests;

import java.util.Scanner;
public class test {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        double num1, num2;
        int choice;

        System.out.println("===== JAVA CALCULATOR =====");

        System.out.println("1. Addition");
        System.out.println("2. Subtraction");
        System.out.println("3. Multiplication");
        System.out.println("4. Division");
        System.out.println("5. Modulus");

        System.out.print("Enter your choice: ");
        choice = sc.nextInt();

        System.out.print("Enter First Number: ");
        num1 = sc.nextDouble();

        System.out.print("Enter Second Number: ");
        num2 = sc.nextDouble();

        switch(choice) {

            case 1:
                System.out.println("Result = " + add(num1, num2));
                break;

            case 2:
                System.out.println("Result = " + subtract(num1, num2));
                break;

            case 3:
                System.out.println("Result = " + multiply(num1, num2));
                break;

            case 4:

                if(num2 == 0) {
                    System.out.println("Division by zero is not allowed");
                }
                else {
                    System.out.println("Result = " + divide(num1, num2));
                }

                break;

            case 5:
                System.out.println("Result = " + modulus(num1, num2));
                break;

            default:
                System.out.println("Invalid Choice");
        }

        sc.close();
    }

    public static double add(double a, double b) {
        return a + b;
    }

    public static double subtract(double a, double b) {
        return a - b;
    }

    public static double multiply(double a, double b) {
        return a * b;
    }

    public static double divide(double a, double b) {
        return a / b;
    }

    public static double modulus(double a, double b) {
        return a % b;
    }
    
}
