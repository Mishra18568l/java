abstract class Vehicle { 
    abstract void move(); 
    } 
    interface Electric { 
    void charge(); 
    } 
    public class Tesla extends Vehicle implements Electric { 
    
    void move() { 
    System.out.println("The Tesla moves silently."); 
    } 
    
    public class charge() { 
    System.out.println("The Tesla is charging."); 
      } 
    } 
    class Abstract{
        public static void main(String[] args) {
            Tesla t1 = new Tesla();
            t1.move();
            t1.charge();
        }
    }