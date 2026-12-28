package week4;

public class Question24 {
    public static void main(String[] args) {
        System.out.println("Program started");

        try {
            int a = 10;
            int b = 0;

            int result = a / b;
            System.out.println(result);

        } catch (ArithmeticException e) {
            System.out.println("Error handled safely");
        }

        System.out.println("Program continues running");
        System.out.println("Program ended successfully");
    }
}