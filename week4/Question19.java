package week4;

import java.util.Scanner;
import java.util.InputMismatchException;

public class Question19 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Enter first number: ");
            int a = sc.nextInt();

            System.out.print("Enter second number: ");
            int b = sc.nextInt();

            int result = a / b;
            System.out.println("Result: " + result);

        } catch (InputMismatchException e) {
            System.out.println("Please enter integers only");

        } catch (ArithmeticException e) {
            System.out.println("Cannot divide by zero");

        } finally {
            sc.close();
        }
    }
}
