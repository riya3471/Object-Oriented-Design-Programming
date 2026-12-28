package week4;

public class qn3 {
	public static void main(String[] args) {
		try {
			int a = 10 / 0;
			
		} catch (ArithmeticException e) {
			System.out.println("Arithmetic Exception");
		}
		try {
			String name = null;
			System.out.println(name.length());
		} catch (NullPointerException e ) {
			System.out.println("NUll Pointer Exception");
		}
		try {
			int[] numbers = {1, 2, 3,};
			System.out.println(numbers[5]);
		} catch (ArrayIndexOutOfBoundsException e) {
			System.out.println("Array Index Out Of Bounds Exception");
		}
	}

}
