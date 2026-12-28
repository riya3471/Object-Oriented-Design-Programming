package week4;

public class qn4 {
	public static void main(String[] args) {
		try {
			int a = 10;
			int b = 0;
			int result = a / b;
			System.out.println(result);
			int [] numbers = { 1, 2, 3};
			System.out.println(numbers[5]);
			
			String name = null;
			System.out.println(name.length());
			
		} catch (ArithmeticException e) {
			System.out.println("cannot divde by zero");
			
		  } catch (ArrayIndexOutOfBoundsException e) {
	            System.out.println("Array index is invalid!");

	        } catch (NullPointerException e) {
	            System.out.println("Null value found!");
	        }

	        System.out.println("Program continues...");
	}

}
