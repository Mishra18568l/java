public class CollageWork {
    public static void main(String[] args) {
        school s1 = new school(10, "vikash");
        school s2 = new school(12,"kundan", 2023);
        s1.Marks();
        school.Marks(90);
        student sc1 = new student(15, "KV");
        student sc2 = new student(30, "Sankalp", 2024);
    }
}
class school{
    int id;
    String name;
    int SysNumber;
    school(){
    }

    school(int id, String name){
        this.id = id;
        this.name = name;
        System.out.println(id + " " + name);
    }
    school( int id, String name , int SysNumber){
        this(id,name);
        this.SysNumber = SysNumber;
        System.out.println(id +" " + name + " " + SysNumber);
    }
        void Marks() {
            System.out.println("I have scored good marks!!!");
        }
        static void Marks(int marks){
            System.out.println("I have scored " + marks);
        }
    }

class student extends school{
    int number;
    String collage;

    student( int number,String collage) {
        this.number = number;
        this.collage = collage;
    }
    student( int id, String name , int SysNumber) {
        super(id,name,SysNumber);
        System.out.println(id + " " + name + " " + SysNumber);
        
        }
    }

