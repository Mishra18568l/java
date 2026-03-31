import java.util.Scanner;
public class Addition_multiplication {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter first number : ");
        int x = sc.nextInt();
        System.out.println("Enter the second number : ");
        int y = sc.nextInt();

        int sum = x + y;
        System.out.println("The sum will be " + sum );

        int product = x * y;    
        System.out.println("The product will be " + product);
    }
}
