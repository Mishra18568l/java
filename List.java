import java.util.ArrayList;
public class List {
    public static void main(String[] args) {
        
        ArrayList<Integer> list = new ArrayList<>();
        ArrayList<Integer> list2 = new ArrayList<>();

        list.add(10);
        list.add(20);
        list.add(30);
        list2.add(15);
        list2.add(45);

        System.out.println(list);
        System.out.println(list2);

        for(int List: list){
            System.out.println(List);
        }
        for( int List2: list2){
            System.out.println(List2);
        }

        System.out.println();

        list.remove(2);
        list2.remove(0);

        for(int List: list){
            System.out.println(List);
        }
        for( int List2: list2){
            System.out.println(List2);
        }
    }
}
