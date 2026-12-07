package oodp;
public class Q4 {
	public static void main(String[]args) {
		

		double a = 3;
		double b = 5;
		double c = 8;
		
		double s = (a+b+c)/2;
		double area= Math.sqrt(s*( s - b )* (s - b)* (s - c));
		System.out.println("semi-perimeter =" +s);
		System.out.println("area of triangle=" + area);
		
	}

}
