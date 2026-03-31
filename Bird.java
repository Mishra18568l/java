interface Flyable { 
    void fly(); 
} 
 
interface Swimmable { 
    void swim(); 
} 
 
public class Bird implements Flyable, Swimmable { 
    
    public void fly() { 
        System.out.println("The bird can fly."); 
    } 
 

    public void swim() { 
        System.out.println("The bird can swim."); 
    } 
 
    public static void main(String[] args) { 
        Bird bird = new Bird(); 
        bird.fly(); 
        bird.swim(); 
    } 
} 