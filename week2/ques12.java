package week2;

interface InterfaceA {

    default void show() {
        System.out.println("This is Interface A.");
    }
}

interface InterfaceB {

    default void show() {
        System.out.println("This is Interface B.");
    }
}

class ClassC implements InterfaceA, InterfaceB {

    public void show() {
        InterfaceA.super.show();
        InterfaceB.super.show();
        System.out.println("Conflict resolved in Class C.");
    }
}

public class ques12 {

    public static void main(String[] args) {

        ClassC c = new ClassC();

        c.show();
    }
}