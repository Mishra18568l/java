import java.util.Scanner;
public class reverseArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Give the size of the array: ");
        int N = sc.nextInt();
        int arr[] = new int[N];
        System.out.print("Give input to the Array: ");
        for(int i=0; i<N; i++){
            arr[i]=sc.nextInt();
        }
        ReverseArray(arr);
        System.out.println();
        System.out.println("Reversed Array will be: ");
        for( int i=0; i<arr.length; i++){
            System.out.print(arr[i]+ " ");
        }
    }
    public static void ReverseArray(int[] arr){
        // int X = arr.length;
        // int temp[] = new int[X];
        // for( int i=0; i<X; i++){
        //     temp[i]=arr[X-i-1];
        // }
        // for( int i=0; i<X; i++){
        //     arr[i]=temp[i];
        // }
        int left = 0, right = arr.length-1;
        while(left < right){
            int temp = arr[left];
            arr[left]=arr[right];
            arr[right]=temp;

            left++;
            right--;
        }
        
    }
}
