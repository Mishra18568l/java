public class collage_recursion {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        return sum;
    }
    public static void sum( int n){
        if ( n == 0) return 0;
        int sum = n + sum(n-1);
    }
}
