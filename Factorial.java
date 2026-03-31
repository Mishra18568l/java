import java.util.Scanner;
public class Factorial{

    static int Factorial(int x){
        if( x == 0 || x == 1) return 1;
        else {
            return x*Factorial(x-1); 
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number : ");
        int Result = sc.nextInt();

        System.out.println("The factorial of " +  Result + " is : " + Factorial(Result));
    }
}


