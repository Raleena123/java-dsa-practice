import java.util.ArrayDeque;
import java.util.Deque;

public class StackQueueDequeueFriendly {

    private Deque<Integer> mainStack = new ArrayDeque<>();
    private Deque<Integer> helperStack = new ArrayDeque<>();

    // Add an element to the queue 
    public void enqueue(int value) {

        // Move old elements to the helper stack
        while (!mainStack.isEmpty()) {
            helperStack.push(mainStack.pop());
        }

        // Add the new element
        mainStack.push(value);

        // Move old elements back
        while (!helperStack.isEmpty()) {
            mainStack.push(helperStack.pop());
        }
    }

    // Remove the oldest element 
    public int dequeue() {
        if (mainStack.isEmpty()) {
            System.out.println("Queue is empty");
            return -1;
        }

        return mainStack.pop();
    }

    public boolean isEmpty() {
        return mainStack.isEmpty();
    }

    public int size() {
        return mainStack.size();
    }

    public static void main(String[] args) {
        StackQueueDequeueFriendly queue = new StackQueueDequeueFriendly();

        queue.enqueue(5);
        queue.enqueue(7);
        queue.enqueue(9);

        System.out.println("Dequeued: " + queue.dequeue());
        System.out.println("Dequeued: " + queue.dequeue());
        System.out.println("Size: " + queue.size());
    }
}
