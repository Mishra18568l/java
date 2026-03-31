import java.util.Queue;
import java.util.ArrayDeque;
public class queue_Imp {

    public static void main(String[] args) {
        Queue<Integer> queue = new ArrayDeque<>();
        System.out.println("Implementation of queue using collection framework");
        queue.offer(10);
        queue.offer(20);
        queue.offer(30);
        queue.offer(40);
        System.out.println("Queue elements : " + queue);
        queue.poll();
        queue.poll();
        System.out.println("After deletion queue will be :" + queue);
    }
}
