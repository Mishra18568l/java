import java.util.*;

public class Inheritance {

    int wheelsCount;
    String model;

    Inheritance() {
        System.out.println("Creating a vehical instance");
    }

    Inheritance(int wheelsCount) {
        this.wheelsCount = wheelsCount;
        System.out.println("Creating vehical with wheels"); 
    }
    void start() {
        System.out.println("vehical is starting");
    }
}
