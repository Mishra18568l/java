import java.util.*;
public class Fibonacci {

    static int Fibo(int x) {
        if( x==1 || x==2) {
            return 1;
        }
        else{
            return Fibo(x-1) + Fibo(x-2);
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number : ");
        int x = sc.nextInt();
        System.out.println("The " + x + "th" + " Fibonacci number will be : " + Fibo(x));

    }
}
