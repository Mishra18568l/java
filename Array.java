// import java.util.*;
// public class Array {

//     public static void main(String[] args) {
//         float [] marks = { 34.5f, 67.2f, 89.5f, 89.6f, 98.8f, 19.5f};

//         float sum = 0;

//         for( float elements : marks ){
//             sum = sum + elements ;
//         }
//         System.out.println("The sum will be :" + sum );
//     }
// }


import java.util.*;
public class Array {
    public static void main(String[] args) {
        
        int [] marks = { 34, 56, 78, 98 , 23, 90, 98 , 35, 22, 99, 33 };
       
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number : ");
        int num = sc.nextInt();
        boolean isInArray = false ;
        for( int elements : marks ) {
            if(num == elements) {
                isInArray = true ;
            }
        }
        if(isInArray) {
            System.out.println("The number is present in Array ");
        }
        else{
            System.out.println("The number is not present in the Array");
        }
    }
}