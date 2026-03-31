public class All_in_One {
    
public static void main(String[] args) {
    school sc1 = new school(12);
    school sc2 = new school("Vikash");
    // school sc = new school();
    // sc.student();
    sc1.student();
    school.student("KENDRIYA VIDYALAYA");
    }
}

class school {
    int id;
    String name;

    school( int id){
        this.id = id;
        System.out.println("My id is : " + id);
    }
    school(String name) {
        this.name = name;
           System.out.println("My name is " + name);
    }

    // school() {
    // }

    void student() {
        System.out.println("I am a student !!");
    }
    static void student(String name){
        System.out.println("I am studing in " + name);
    }
}





