public class Summer {
    public static void main(String[] args) {
        int question = 10;
        int marks = 30;
        int totalMarks = question*4;
        int SubTotal= totalMarks-marks;
        int wrong = SubTotal/5;
        int result = question-wrong;
        // System.out.println(result);

        for( int i=0; i<=10; i++){
            if( (i*4 + (wrong*-1)) == 30){
                System.out.println("Correct answer is " + i);
            }else{
                System.out.println("Incorrect answer ");
            }
        }

    }
}
