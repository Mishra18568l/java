// public class Collage_Exception {
//     public static void main(String[] args) {
//         int arr[] = new int[5];
//     try{
//         int result = 5/0;
//             arr[6] = 5;
          
//         }
//         catch(ArrayIndexOutOfBoundsException e){
//             System.out.println("Array index out of bound ");
//         }
//         catch(Exception e){
//             System.out.println("Zero cant be denominator !!");
//         }
//         finally{
//             System.out.println("All the exceptions are handled !!");
//         }
//     }
// }

    public class Collage_Exception{
        public static void Array() throws ArrayIndexOutOfBoundsException{
             int arr[] = new int[5];
             System.out.println(arr[9]);
        } 
        public static void main(String[] args) {
            try{
                Array();
            }
            catch(ArrayIndexOutOfBoundsException e){
                System.out.println("exception handled");
            }
        }
    }