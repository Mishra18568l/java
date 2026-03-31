public class Collage_Constructor {
    public static void main(String[] args) {
        School sc1 = new School(12, "xyz");
        School sc2 = new School(10, "vik", 2023); 
        Collage cl1 = new Collage(15, 30);
        Collage cl2 = new Collage(25, "vikash");

    }
}

class School {
    int id;
    String name;
    int SysId;
    School(){
    }

    School(int id, String name){
    this.id = id;
    this.name = name;
    System.out.println(id + name);
    }

    School(int id, String name , int SysId){
    this(id,name);
    this.SysId = SysId; 
    System.out.println(id + name + SysId); 
    } 
}

class Collage extends School {
    int x;
    int y;

    Collage(int x, int y){
    this.x = x;
    this.y = y;
    System.out.println(x + y);
    }

    Collage(int id, String name) {
    super(id,name);
    System.out.println(id + name);
    }
}
