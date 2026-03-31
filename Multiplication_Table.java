import java.util.*;
public class Multiplication_Table {

    static int Result( int a){
        for( int b=1; b<=10; b++) {
            System.out.format("%d X %d = %d\n",a,b,a*b);
        }
        return 0;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number : ");
        
        int x = sc.nextInt();
        System.out.println(Result(x));
        
    }
}
