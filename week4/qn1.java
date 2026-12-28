package week4;

public class qn1 {
    public static void main(String[] args) {

       
        try {
            int a = 10 / 0;
        } catch (ArithmeticException e) {
            System.out.println("Exception: " + e);
        }

       
        try {
            throw new StackOverflowError("Stack Overflow Error");
        } catch (StackOverflowError e) {
            System.out.println("Error: " + e);
        }
    }
}