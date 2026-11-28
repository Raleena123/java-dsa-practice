public class LinkedListFIFOQueue {
    private Node front, rear;

    private class Node {
        int data;
        Node next;
        Node(int data) { this.data = data; }
    }

    // Add a value at the rear
    public void enqueue(int value) {
        Node newNode = new Node(value);
        if (rear == null) {
            front = newNode;
            rear = newNode;
        } else {
            rear.next = newNode;
            rear = newNode;
        }
    }

    // Remove a value from the front
    public int dequeue() {
        if (front == null) {
            System.out.println("Queue is empty");
            return -1;
        }
        int value = front.data;
        front = front.next;
        if (front == null) rear = null;
        return value;
    }

    // Get the front value without removing it
    public int peek() {
        if (front == null) {
            System.out.println("Queue is empty");
            return -1;
        }
        return front.data;
    }

    // Check whether the queue is empty
    public boolean isEmpty() {
        return front == null;
    }

    // Display values from front to rear
    public void display() {
        Node current = front;
        while (current != null) {
            System.out.print(current.data + " -> ");
            current = current.next;
        }
        System.out.println("null");
    }

    public static void main(String[] args) {
        LinkedListFIFOQueue queue = new LinkedListFIFOQueue();
        queue.enqueue(10);
        queue.enqueue(20);
        queue.enqueue(30);
        System.out.println("Front: " + queue.peek());
        System.out.println("Removed: " + queue.dequeue());
        queue.display();
    }
}