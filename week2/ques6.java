package week2;

class MyVehicle {

    void start() {
        System.out.println("Vehicle started.");
    }
}

class MyCar extends MyVehicle {

    @Override
    void start() {
        super.start();
        System.out.println("Car started.");
    }
}

public class ques6 {

    public static void main(String[] args) {

        MyCar c = new MyCar();

        c.start();
    }
}