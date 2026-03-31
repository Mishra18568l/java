import java.util.*;
public class Scanner {
public static void main(String[] args) {
    Scanner sc = new Scanner (System.in);
    System.out.println("Enter the age : ");
    int x = sc.nextInt();

    if ( x <= 18) {
        System.out.println("NOt alligible for vote !! ");
    }
    else{
        System.out.println("You are alligible for vote ");
    }
}
}