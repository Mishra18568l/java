import java.util.*;
public class Patterns {

    static int Patterns( int n){
        for( int i=0; i<n; i++) {
            for( int j=0; j<i+1; j++) {
                System.out.print("*");
            }
         System.out.println();
        } 
         return 0;
    }
    public static void main(String[] args) {
        // Patterns(4);
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number : ");
        int x = sc.nextInt();
        System.out.println(Patterns(x));
    }
}
