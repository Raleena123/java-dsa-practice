public class DoublyLinkedList {

    private Node head;
    private Node tail;

    // Each node points to the previous and next nodes
    private class Node {
        int data;
        Node previous;
        Node next;

        Node(int data) {
            this.data = data;
        }
    }

    // Add a new node at the end
    public void add(int value) {
        Node newNode = new Node(value);

        if (head == null) {
            head = newNode;
            tail = newNode;
        } else {
            tail.next = newNode;
            newNode.previous = tail;
            tail = newNode;
        }
    }

    // Remove the first node with the given value
    public void remove(int value) {
        Node current = head;

        while (current != null && current.data != value) {
            current = current.next;
        }

        if (current == null) {
            System.out.println("Value not found");
            return;
        }

        if (current == head) {
            head = current.next;
        } else {
            current.previous.next = current.next;
        }

        if (current == tail) {
            tail = current.previous;
        } else {
            current.next.previous = current.previous;
        }
    }

    // Display from head to tail
    public void displayForward() {
        Node current = head;

        while (current != null) {
            System.out.print(current.data + " <-> ");
            current = current.next;
        }

        System.out.println("null");
    }

    // Display from tail to head
    public void displayBackward() {
        Node current = tail;

        while (current != null) {
            System.out.print(current.data + " <-> ");
            current = current.previous;
        }

        System.out.println("null");
    }

    public static void main(String[] args) {
        DoublyLinkedList list = new DoublyLinkedList();

        list.add(10);
        list.add(20);
        list.add(30);

        list.displayForward();
        list.displayBackward();

        list.remove(20);
        list.displayForward();
    }
}
