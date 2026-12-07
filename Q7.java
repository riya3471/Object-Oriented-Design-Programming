package oodp;
import java.util.Scanner;
public class Q7 {
	public static void main(String[]args) {
    Scanner sc = new Scanner(System.in);
    
    System.out.print("Enter Principal: ");
    double principal = sc.nextDouble();
    
    
    System.out.print("Enter time :");
    double time = sc.nextDouble();
    
    System.out.print("Enter Rate :");
    double rate = sc.nextDouble();
    
    double interset = (principal * time * rate)/100;
    System.out.println("simple interset:" + interset);
    sc.close();

	}
}
