import java.util.*;

public class Calculator{
    public static void main (String[] args) { 

        char operator ;
        int number1, number2, Result;

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the first number : ");
        number1 = sc.nextInt();

        System.out.println("Enter the operators : '+' , '-' , '*', '/'");
        operator = sc.next().charAt(0);

        System.out.println("Enter the second number : ");
        number2 = sc.nextInt();

        switch(operator) {

            case '+' :
            Result = number1 + number2;
            System.out.println(number1 + "+" + number2 + "=" + Result);
            break;

            case '-' :
            Result = number1 - number2;
            System.out.println(number1 + "-" + number2 + "=" + Result);
            break;

            case '*' :
            Result = number1 * number2;
            System.out.println(number1 + "*" + number2 + "=" + Result);
            break;

            case '/' :
            Result = number1 / number2;
            System.out.println(number1 + "/" + number2 + "=" + Result);
            break;

            default :
            System.out.println("Invalid input");
        }
    }
}
