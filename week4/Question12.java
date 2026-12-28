package week4;

public class Question12 {

    static int test() {
        try {
            System.out.println("Try block");
            return 10;
        } finally {
            System.out.println("Finally block");
        }
    }

    public static void main(String[] args) {
        System.out.println("Returned value: " + test());
    }
}