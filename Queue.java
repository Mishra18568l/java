import java.util.LinkedList;
import java.util.Queue;
public class Queue{
public static void main(String[] args) {
// Create a Queue
Queue<String> queue = new LinkedList<>();
// Add elements to the Queue
queue.add("Alice");
queue.add("Bob");
queue.add("Charlie");
queue.add("Diana");
// Display the Queue
System.out.println("Queue: " + queue);
// Peek at the head of the Queue
// System.out.println("Head of the queue: " + queue.peek());
// // Remove an element from the Queue
// System.out.println("Removed element: " + queue.poll());
// // Display the Queue after removal
// System.out.println("Queue after poll: " + queue);
// // Check if the Queue contains an element
// System.out.println("Does the queue contain 'Bob'? " +
// queue.contains("Bob"));
// // Iterate through the Queue
// System.out.println("Iterating through the queue:");
// for (String name : queue) {
// System.out.println(name);
// }
}
}
