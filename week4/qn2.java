package week4;

public class qn2 {
	public static void main(String[] args) {
		try {
			int a = 10;
			int b = 0;
			int result = a / b;
			System.out.println("Result:" + result);
		} catch (ArithmeticException e) {
			System.out.println("cannot divided by zero");
		}
		System.out.println("Program continues........");
	}

}
