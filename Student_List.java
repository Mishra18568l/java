import java.util.ArrayList;
class Student{
    int id;
    String name;
    int InrollmentNum;

     Student( int id, String name , int InrollmentNum){
        this.id = id ;
        this.name = name;
        this.InrollmentNum = InrollmentNum;
    }
    public void display(){
        System.out.println(id + " " + name + " " + InrollmentNum);
   }
}

public class Student_List{
    public static void main(String[] args) {
    Student s1 = new Student(1, "XYZ", 2023);
    Student s2 = new Student(2, "ABC", 2024);
    
        ArrayList<Student> list = new ArrayList<Student>();
        
        list.add(s1);
        list.add(s2);
    
        for(Student List: list){
            System.out.println(List);
        }
        System.out.println(List.id+" "+List.name+" "+List.InrollmentNum);
        // List.display();
    }
   
}
