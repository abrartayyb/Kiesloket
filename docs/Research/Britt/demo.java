import java.util.ArrayDeque;
import java.util.Deque;

public class demo {
    public static void main(String[] args) {
        System.out.println("\n=====\n");

        /**
         * LinkedList
         */
        // Deque<Integer> linkedListDeque = new java.util.LinkedList<>();

        // System.out.println("Front operations linkedList\n");
        // linkedListDeque.addFirst(50); // [50]
        // linkedListDeque.offerFirst(60); // [60, 50]
        // System.out.println("LinkedList First element: " + linkedListDeque.getFirst()); // 60
        // System.out.println("LinkedList Peek first: " + linkedListDeque.peekFirst()); // 60
        // System.out.println("LinkedList Remove first: " + linkedListDeque.removeFirst()); // 60, deque: [50]

        // System.out.println("\nBack operations linkedList\n");
        // linkedListDeque.addLast(70); // [50, 70]
        // linkedListDeque.offerLast(80); // [50, 70, 80]
        // System.out.println("LinkedList Last element: " + linkedListDeque.getLast()); // 80
        // System.out.println("LinkedList Peek last: " + linkedListDeque.peekLast()); // 80
        // System.out.println("LinkedList Remove last: " + linkedListDeque.removeLast()); // 80, deque: [50, 70]

        // System.out.println("Final LinkedList deque: " + linkedListDeque); // [50, 70]

        // System.out.println("\n=====\n");

        /**
         * Array Deque
         */
        Deque<Integer> deque = new ArrayDeque<>();

        System.out.println("Front operations ArrayDeque\n");
        deque.addFirst(10); // [10]
        deque.offerFirst(20); // [20, 10]
        System.out.println("First element: " + deque.getFirst()); // 20
        System.out.println("Peek first: " + deque.peekFirst()); // 20
        System.out.println("Remove first: " + deque.removeFirst()); // 20, deque: [10]

        System.out.println("\nBack operations ArrayDeque\n");
        deque.addLast(30); // [10, 30]
        deque.offerLast(40); // [10, 30, 40]
        System.out.println("Last element: " + deque.getLast()); // 40
        System.out.println("Peek last: " + deque.peekLast()); // 40
        System.out.println("Remove last: " + deque.removeLast()); // 40, deque: [10, 30]

        System.out.println("Final deque: " + deque); // [10, 30]

        System.out.println("\n=====\n");
    }
}