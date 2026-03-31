import java.util.Scanner;
 class vehicle {

    int id ;
    String name ;
}

 class car {
    int id;
    String name; 

}

public class test {
    public static void main(String[] args) {
        
        vehicle vc = new vehicle();
        // vc.id = 1;
        // vc.name = "Brezza";
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the id of vehicle : ");
        vc.id = sc.nextInt();
        System.out.println("Enter the name of vehicle : ");
        vc.name = sc.next();
        System.out.println(vc.id + " " + vc.name);

        car cr = new car();
        // cr.id = 2;
        // cr.name = "I20";
        Scanner ar = new Scanner(System.in);
        System.out.println("Enter the id of car :");
        cr.id = ar.nextInt();
        System.out.println("Enter the name of car : ");
        cr.name = ar.next();
        System.out.println(cr.id + " " +  cr.name);
    }
}