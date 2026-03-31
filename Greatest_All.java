public class Greatest_All {
    public static void main(String[] args) {
        int arr[] = {1,2,3,4,5};
        int temp;
        int y = Integer.MIN_VALUE;
        for(int i=0; i<arr.length; i++){
            if(arr[i] > y){
                temp = arr[i];
            }
        }
        System.out.println(temp);
    }
}
