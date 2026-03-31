import java.util.*;
public class Inheritance2 extends Inheritance {

    String color;

    void start () {
        super.start(); 
        System.out.println(this);
        System.out.println(this.color+ " car is starting");
    }

    Inheritance2() {
        super(3);
        System.out.println("Car is being created");
    }

    public static void main(String[] args) {
        Inheritance2 obj = new Inheritance2();
        obj.wheelsCount = 4;
        obj.model = "I20";
        obj.color = "Black";
        obj.start();
    }
}
