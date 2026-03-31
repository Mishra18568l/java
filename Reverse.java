import java.util.*;
public class Reverse{
    public static void main(String[] args) {
        String name = "MaaM";
        String result = "";
        for( int i=name.length()-1; i>=0; i--) {
            result = result + name.charAt(i);
        }
        System.out.println(result);
        if( name.equals(result)) {
            System.out.println("Palindrome");
        }
        else {
            System.out.println("Not palindrome");
        }
    }
}
