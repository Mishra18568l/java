public class MidArray {
    public static void main(String[] args) {
        int arr[] = {1,2,3,4,5,6,7};
        midArray(arr);
        
    }
    public static void midArray(int []arr){
        int start = 0;
        int end = arr.length-1;
        int mid = start+((end-start)/2);
        System.out.println(mid);
    }
}
