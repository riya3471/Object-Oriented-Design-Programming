package week2;
class Animal1 {
	Animal1() {
		System.out.println("Animal created");
		
	}
}
class Dog1 extends Animal1 {
    Dog1() {
        super();
        System.out.println("Dog created");
    }
}

public class ques5 {
	    public static void main(String[] args) {
	        Dog1 d = new Dog1();
	    }
	    
}
	


