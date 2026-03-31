
import java.util.Scanner;
public class Collection_Framework {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your age : ");

        try{
            int age = sc.nextInt();
            if( age > 100) {
                throw new ArithmeticException("More than 100 input is not allowed !");
            }
        }
        catch (Exception e) {
            System.out.println(e);
        }
    }
}

class NewException extends Exception {
    public NewException (String message) {
        super(message);
    }
}

// import java.util.Scanner;
// public class Collection_Framework {

//     public static void main(String[] args) {
        
//         Scanner sc = new Scanner(System.in);
//         System.out.println("Enter your age : ");

//         try{
//             int age = sc.nextInt();
//             if( age > 100) {
//                 throw new Exception("Input should less than 100 :)");
//             }
//         }
//         catch(Exception e) {
//                 System.out.println(e);
//         }
//     }
// }
// class AnotherException extends Collection_Framework {
//     public AnotherException(String message) {
//         // super(message);
//     }
// }