package week2;

interface flyable {
	void fly();
}
class animal {
	void eat() {
		System.out.println("Eating");
	}
}
class Bird implements flyable {
	public void fly() {
		System.out.println("Bird is flying");
	}
	
}
class Eagle extends animal implements flyable {
	public void fly() {
		System.out.println("Eagle is flying");
	}
}

public class ques4 {
	public static void main (String [] args) {
	
		Eagle e = new Eagle();
		e.eat();
		e.fly();
		
	}

}

