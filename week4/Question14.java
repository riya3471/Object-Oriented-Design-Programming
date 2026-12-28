package week4;

public class Question14 {
    public static void main(String[] args) {
        try {
            int choice = 1;

            if (choice == 1) {
                int a = 10 / 0;
            } else {
                int[] arr = {1, 2, 3};
                System.out.println(arr[5]);
            }

        } catch (ArithmeticException | ArrayIndexOutOfBoundsException e) {
            System.out.println("Exception caught: " + e);
        }
    }
}
