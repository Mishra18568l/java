public class Interfaces {

    public static void main(String[] args) {
        
        Monkey mn = new Monkey();
            mn.eats();
            mn.action();
            mn.sings();
    }
}
interface Pet {
    void sings();
}
interface Robot {
    void action();
}
interface Animal {
    void eats();
}

class Monkey implements Animal,Pet,Robot {
    public void eats() {
        System.out.println("Monkey is eating !!");
    }
    public void sings() {
        System.out.println("My pet can sing !!");
    }
    public void action() {
        System.out.println(" Action mode on !!");
      }
    }