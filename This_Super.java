public class This_Super {

    public static void main(String[] args) {

        school sc1 = new school(12,"vikash");
        school sc2 = new school(10,"sankalp",2023);
        student st = new student(166, "sharda gate no.4", 123, "Ankit", 2024);
    }
}
class school{
    int id;
    String name;
    int systemId;

 school(int id, String name){
    this.id = id ;
    this.name = name ;
    System.out.println(id + " " + name);
}

    school(int id, String name, int systemId) {
        this(id, name);
        this.systemId = systemId;
        System.out.println(id + " " + name + " " + systemId);
    }
}
class student extends school {
    int number;
    String Address;

    student(int number, String Address, int id, String name , int systemId){
        super(id,name,systemId);
        this.number = number;
        this.Address = Address;
        System.out.println(number + " " + Address + " " + id + " " +  name + " " + systemId);
    }
}

