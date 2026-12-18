package week2;

interface MySwimable {

    void swim();
}

interface MyFlyable {

    void fly();
}

class MyDuck implements MySwimable, MyFlyable {

    public void swim() {
        System.out.println("Duck is swimming.");
    }

    public void fly() {
        System.out.println("Duck is flying.");
    }
}

public class ques10 {

    public static void main(String[] args) {

        MyDuck d = new MyDuck();

        d.swim();
        d.fly();
    }
}
