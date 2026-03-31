import java .util.*;
public class If_Else{
    public static void main(String[] args) {

        System.out.println("Enter the marks of the student : ");
        Scanner sc = new Scanner(System.in);
        int marks = sc.nextInt();

        if(marks >= 90 && marks <= 100) {
            System.out.println("You got A Grade");
        }
        else if( marks >= 75 && marks < 90) {
            System.out.println("YOu got B Grade");
        }
        else if( marks >= 50 && marks < 75 ) {
            System.out.println("You got C Grade");
        }
        else if( marks < 50) {
            System.out.println("You are fail :) ");
        }
        else {
            System.out.println("Invalid input :> ");
        }
    }
}
  


