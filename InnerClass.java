public class InnerClass {
    
    class Toy {
        int price ;
        
    }

    public static void main(String[] args) {
        InnerClass obj = new InnerClass();
        Toy ty = obj.new Toy();
        ty.price = 50;
        
    }
}
