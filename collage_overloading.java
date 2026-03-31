import java.util.*;
public class collage_overloading {
public static void main(String[] args) {

    school sc = new school();
    sc.student();
    // sc.student("Vikash");
    // school.student();
    school.student("vikash");
    }  
}

class school {

     void student() {
        System.out.println("I am a student!!");
    }
    static void student(String name) {
        System.out.println("My name is " + name);
    }
}





    

