import java.util.*;
public class Abstraction {
    public static void main(String[] args) {
        Car c1 = new Car();
        c1.accelerate();
        c1.brakes(4);
    }
}

abstract class Vehicle{
    abstract void accelerate();
    abstract int brakes(int wheels);
}

class Car extends Vehicle {
    
    void accelerate() {
        System.out.println("Car is accelerated !");
    }
    int brakes(int wheels) {
        System.out.println("Breakes has been applied !");
        return wheels;
    }
}
