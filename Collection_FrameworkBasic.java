public class Collection_FrameworkBasic {
    public static void main(String[] args) {
       
        int a[] = new int[3];
        // try {
        //     int x = 5/0;
        //     System.out.println(a[5]);
        // }
        // catch(ArrayIndexOutOfBoundsException e) {
        //     System.out.println("Array out of bound");
        // }
        // catch(ArithmeticException e) {
        //     System.out.println("Cant divided by zero");
        //     System.out.println(e.getStackTrace());
        //     System.out.println(e.getMessage());
        //     System.out.println(e);
        // }
        // catch(Exception e) {
        //     System.out.println("all Exception handled"); //can be called parent eception , after that no use to run different exception !!
        // }
        // finally{
        //     System.out.println("All Done");
        // }
        // // System.exit(0);  //After this code is exit no further execution occurs
        //  System.out.println("Hello");
        try{
        NumberFromArray(a);
        } catch(Exception e){
            System.out.println("Found the exception" + e.getMessage());
        }
    }

    static int NumberFromArray( int a[]) throws ArithmeticException{
        return a[5];
    }
}
