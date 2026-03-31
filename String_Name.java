// import java.util.Scanner;
// public class String_Name {
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         System.out.println("Enter the first name : ");
//         String FirstName = sc.nextLine();
//         System.out.println("Enter the last name : ");
//         String LastName = sc.nextLine();

//             System.out.println("Your name is " + FirstName + LastName);
//     }
// }

// -------------------------------------------------------------------------------------------------

// COMPLEX NUMBER 

import java.util.*;
public class String_Name {

    public static void main(String[] args) {

        complex num = new complex();
        num.a = 3;
        num.b = 5;
        num.print();
        }
    }
    class complex{
        int a,b;

        void print() {
            System.out.println(a + "+" + b + "i");
        }
}
