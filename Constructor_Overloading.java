public class Constructor_Overloading {

    public static void main(String[] args) {
        school sc1 = new school(10); 
        school sc2 = new school("Vikash"); 
    }
}

class school {

    int id ;
    String name ;

    school(int i){
    id = i;
        System.out.println("My id is " + id);
    }
    school(String name) {
        System.out.println("My name is " + name);
    }
}

