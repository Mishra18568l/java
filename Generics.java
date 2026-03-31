public class Generics {
    public static void main(String[] args) {
        School<Integer,String> sc1 = new School<>(12,"Vikash");
        School<Integer,String,String> sc2 = new School<>(10,"Sankalp","Delhi");
        // System.out.println(sc1.getid());
        // System.out.println(sc2.getname());

        
    }
}

class School<E,V,K> {

    E id;
    V name;
    K Address;

    public School(E id, V name) {
        this.id = id ;
        this.name = name ;
        System.out.println(id + name);
    }
    public School(E id, V name, K Address) {
        this(id,name);
        this.Address = Address;
        System.out.println(id + name + Address);
    }

    // E getid(){
    //     return id;
    // }

    //  V getname() {
    //     return name;

    //  }
}