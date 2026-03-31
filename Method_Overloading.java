import java.util.*;
public class Method_Overloading {
    public static void main(String[] args) {

        Greet obj = new Greet();
        obj.Greeting();
        obj.Greeting("vikash");  
    }
}

 class Greet {

    void Greeting() {
        System.out.println("Hello ! How are you ? ");    
    }

    void Greeting(String name){     
        System.out.println("Hello " + name + " ! " + " How are you ? ");    
    }
}