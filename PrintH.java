import java.util.*;
public class PrintH {
    public static void main(String[] args) {
        int column = 7; 
        int row = 5; 

        for (int i = 0; i < column; i++) {
            for (int j = 0; j < row; j++) {
                
                if (j == 0 || j == row - 1 || i == column / 2) {
                    System.out.print("*");
                } else {
                    System.out.print(" ");
                }
            }
            System.out.println(); 
        }
    }
}
