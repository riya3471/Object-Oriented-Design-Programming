package week2;

interface MyRunnable {

    void run();
}

class RunnableCar implements MyRunnable {

    public void run() {
        System.out.println("Car is running.");
    }
}

public class ques9 {

    public static void main(String[] args) {

        RunnableCar c = new RunnableCar();

        c.run();
    }
}