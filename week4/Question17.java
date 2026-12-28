package week4;

class MyCheckedException extends Exception {
    public MyCheckedException(String message) {
        super(message);
    }
}

class MyUncheckedException extends RuntimeException {
    public MyUncheckedException(String message) {
        super(message);
    }
}

public class Question17 {
    public static void main(String[] args) {

        try {
            throw new MyCheckedException("Checked exception occurred");
        } catch (MyCheckedException e) {
            System.out.println(e.getMessage());
        }

        try {
            throw new MyUncheckedException("Unchecked exception occurred");
        } catch (MyUncheckedException e) {
            System.out.println(e.getMessage());
        }
    }
}