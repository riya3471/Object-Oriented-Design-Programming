package week2;
class Person{
	void displayInfo() {
		System.out.println("Person Information");
	}
}
class Employee extends Person{
	void dispalyRole() {
		System.out.println("Employee Role");
	}
}
class Manager extends Employee {
	void displayDepartment() {
		System.out.println("Manager Depaartment");
	}
}
public class ques2 {
	public static void main (String[]args) {
		Manager m = new Manager();
		m.displayInfo();
		m.dispalyRole();
		m.displayDepartment();
	}

}
