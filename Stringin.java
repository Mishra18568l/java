import java.util.Scanner;
public class Stringin
{
	public static void main(String[] args) {
	    Scanner sc=new Scanner(System.in);
	    int name[]= new int[3];
        System.out.println("Enter the numbers of the array :");
	    for(int i=0;i<name.length;i++){
	        name[i]=sc.nextInt();
	    }
        for( int j=0; j<=name.length; j++) {
            System.out.println(name[j]);
        }
		
	}
}
    

