package week4;

public class Question8 {
	 public static void main(String[] args) {
	        try {
	            System.out.println("Outer try block");

	            try {
	                int a = 10 / 0;
	            } catch (ArithmeticException e) {
	                System.out.println("Inner catch block");
	            }

	            int[] arr = {1, 2, 3};
	            System.out.println(arr[5]);

	        } catch (ArrayIndexOutOfBoundsException e) {
	            System.out.println("Outer catch block");
	        }
	    }

}
