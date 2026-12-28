package week4;

public class Question7 {
	public static void main(String[] args) {
        try {
            int[] arr = {10, 20, 30};
            System.out.println(arr[5]);

        } catch (ArithmeticException e) {
            System.out.println("Arithmetic Exception");

        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Array Index Exception");

        } catch (Exception e) {
            System.out.println("Other Exception");
        }
    }

}
