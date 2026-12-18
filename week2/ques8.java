package week2;

abstract class MyAppliance {

    void turnOn() {
        System.out.println("Appliance is turned on.");
    }

    abstract void operate();
}

class MyWashingMachine extends MyAppliance {

    @Override
    void operate() {
        System.out.println("Washing machine is operating.");
    }
}

public class ques8 {

    public static void main(String[] args) {

        MyWashingMachine w = new MyWashingMachine();

        w.turnOn();
        w.operate();
    }
}
