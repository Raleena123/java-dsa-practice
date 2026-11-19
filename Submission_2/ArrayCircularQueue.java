public class ArrayCircularQueue {

    private int[] data = new int[5];
    private int front = 0;
    private int rear = -1;
    private int size = 0;

    // Add an element at the rear
    public void enqueue(int value) {
        if (size == data.length) {
            System.out.println("Queue is full");
            return;
        }

        rear = (rear + 1) % data.length;
        data[rear] = value;
        size++;
    }

    // Remove an element from the front
    public int dequeue() {
        if (size == 0) {
            System.out.println("Queue is empty");
            return -1;
        }

        int value = data[front];
        front = (front + 1) % data.length;
        size--;

        return value;
    }

    // Show the front element
    public int peek() {
        if (size == 0) {
            System.out.println("Queue is empty");
            return -1;
        }

        return data[front];
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public boolean isFull() {
        return size == data.length;
    }

    public int size() {
        return size;
    }

    // Display queue elements from front to rear
    public void display() {
        if (isEmpty()) {
            System.out.println("Queue is empty");
            return;
        }

        for (int i = 0; i < size; i++) {
            int index = (front + i) % data.length;
            System.out.print(data[index] + " ");
        }

        System.out.println();
    }

    public static void main(String[] args) {
        ArrayCircularQueue queue = new ArrayCircularQueue();

        queue.enqueue(10);
        queue.enqueue(20);
        queue.enqueue(30);
        queue.display();

        System.out.println("Removed: " + queue.dequeue());

        queue.enqueue(40);
        queue.enqueue(50);
        queue.enqueue(60);
        queue.display();

        System.out.println("Front element: " + queue.peek());
    }
}
