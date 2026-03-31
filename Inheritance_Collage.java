public class Inheritance_Collage {
    public static void main(String[] args) {
        Single sc = new Single();
        sc.id();
        Vehicle vc = new Vehicle();
        vc.car();
        Gari gc = new Gari();
        gc.Bike();
        vc.van();
        Movie mv = new Movie();
        mv.film();
        mv.Cartoons();
        mv.JJK();
    }
}

// single type of inheritance !!
class Single{
    public void id(){
        System.out.println("my id is 3 ");
    }
}
class Double extends Single{
   void name(){
    System.out.println("Nothing");
   }
}
// multiple Inheritance !!
class Vehicle{
    void car(){
        System.out.println("I have a car");
    }
}
class Gari extends Vehicle{
    void van(){
        System.out.println("I have a van");
    }
}
class Toyota extends Gari{
    void Bike(){
        System.out.println("I have a Bike");
    }
}
//Hierarchical !!
class Movie{
    void film(){
        System.out.println("I hate films");
    }
}
class Cartoon extends Movie{
    void Cartoons(){
        System.out.println("CArtoons are ok ok !!");
    }
}
class Anime extends Movie{
    void JJK(){
        System.out.println("I love JJK");
    }
}