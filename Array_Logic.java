import java.util.*;
public class Array_Logic {
    public static void main(String[] args) {
        String name = "vikash";
        String SameName = "vikash";
        String NewName = new String("VIKASH");

        System.out.println(name);
        System.out.println(SameName);

        // if( name == SameName) {
        //     System.out.println("They are equal :) ");
        // }

        // if( name == NewName ){
        //     System.out.println("They are equal :) ");
        // }
        // else {
        //     System.out.println("They are not equal :( ");
        // }

        if( name.equals(NewName)) {
            System.out.println("They are equal :) ");
        }
        else {
            System.out.println("They are not equal :( ");
        }
        // if(name.equalsIgnoreCase(NewName)) {
        //     System.out.println("They are equal :) ");
        // }
    }
    

}
