import java.util.Scanner;

public class CollageImp {
    public static void main(String[] args) {
        Scanner sc1 = new Scanner(System.in);
        System.out.println("Enter the value of x: ");
        int x = sc1.nextInt();
        Scanner sc2 = new Scanner(System.in);
        System.out.println("Enter the value of y: ");
        int y = sc2.nextInt();

        Mathematics mt = new Calculator();
        mt.add(x,y);
    }
}

class Mathematics{
    void add( int x, int y){
        System.out.println(x+y);
    }
}

class Calculator extends Mathematics{
    void add( int x, int y) {
        System.out.println(x+y);
    }
}
