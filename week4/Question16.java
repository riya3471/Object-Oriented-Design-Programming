package week4;

public class Question16 {

    static void check() {
        try {
            int a = 10 / 0;
        } catch (ArithmeticException e) {
            System.out.println("Exception caught in method");
            throw e;
        }
    }

    public static void main(String[] args) {
        try {
            check();
        } catch (ArithmeticException e) {
            System.out.println("Exception caught again in main");
        }
    }
}