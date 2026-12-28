package week4;

class InvalidMarksException extends Exception {
    public InvalidMarksException(String message) {
        super(message);
    }
}

class InvalidSalaryException extends Exception {
    public InvalidSalaryException(String message) {
        super(message);
    }
}

public class Question23 {

    static void checkMarks(int marks) throws InvalidMarksException {
        if (marks < 0 || marks > 100) {
            throw new InvalidMarksException("Invalid marks");
        }
    }

    static void checkSalary(double salary) throws InvalidSalaryException {
        if (salary < 0) {
            throw new InvalidSalaryException("Invalid salary");
        }
    }

    public static void main(String[] args) {
        try {
            checkMarks(120);
        } catch (InvalidMarksException e) {
            System.out.println(e.getMessage());
        }

        try {
            checkSalary(-5000);
        } catch (InvalidSalaryException e) {
            System.out.println(e.getMessage());
        }
    }
}
