public class MethodOverriding {
    public static void main(String[] args) {

        // Collage cl = new Collage();
        // cl.MethodFirst();
        Collage st = new Student();
        st.MethodFirst();

        }
    }

   class Collage {
    
    void MethodFirst() {
        System.out.println("Hello");
    }
}

class Student extends Collage{
    
    void MethodFirst(){
        System.out.println("vikash");
    }
}