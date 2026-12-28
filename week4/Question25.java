package week4;

public class Question25 {

    static void checkAge(int age) {
        if (age < 18) {
            throw new IllegalArgumentException("Age below 18");
        }
        System.out.println("Valid age");
    }

    static void validateAge(int age) throws IllegalArgumentException {
        checkAge(age);
    }

    public static void main(String[] args) {
        try {
            validateAge(15);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }
}