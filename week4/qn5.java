package week4;
import java.io.FileReader;
import java.io.IOException;

public class qn5 {
	public static void main(String[] args) {
		try {
			FileReader file = new FileReader("test.text");
			file.close();
		} catch (IOException e) {
			System.out.println("Checked Exception: File not found!");
		}
		try {
            int a = 10 / 0;
            System.out.println(a);
        } catch (ArithmeticException e) {
            System.out.println("Unchecked Exception: Cannot divide by zero!");
		
	}

	}
}
