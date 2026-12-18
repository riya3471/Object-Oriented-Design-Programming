package week2;

abstract class MyShape {

    abstract void area();
}

class MyCircle extends MyShape {

    double radius = 5;

    @Override
    void area() {
        double result = 3.14 * radius * radius;
        System.out.println("Area of Circle: " + result);
    }
}

class MyRectangle extends MyShape {

    double length = 10;
    double breadth = 5;

    @Override
    void area() {
        double result = length * breadth;
        System.out.println("Area of Rectangle: " + result);
    }
}

public class ques7 {

    public static void main(String[] args) {

        MyCircle c = new MyCircle();
        MyRectangle r = new MyRectangle();

        c.area();
        r.area();
    }
}
