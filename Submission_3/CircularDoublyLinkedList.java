public class CircularDoublyLinkedList {
    // First node in the list
    private Node head;

    private class Node {
        int data;
        Node previous, next;
        Node(int data) { this.data = data; }
    }

    // Add a node at the end
    public void add(int value) {
        Node newNode = new Node(value);
        // Handle the first node
        if (head == null) {
            head = newNode;
            head.next = head;
            head.previous = head;
            return;
        }
        // Connect the new node to the last node and head
        Node tail = head.previous;
        tail.next = newNode;
        newNode.previous = tail;
        newNode.next = head;
        head.previous = newNode;
    }

    // Remove the first matching value
    public void remove(int value) {
        if (head == null) {
            System.out.println("List is empty");
            return;
        }
        Node current = head;
        do {
            if (current.data == value) {
                if (current.next == current) {
                    head = null;
                } else {
                    current.previous.next = current.next;
                    current.next.previous = current.previous;
                    if (current == head) head = current.next;
                }
                return;
            }
            current = current.next;
        } while (current != head);
        System.out.println("Value not found");
    }

    // Display from head to tail
    public void displayForward() {
        if (head == null) {
            System.out.println("List is empty");
            return;
        }
        Node current = head;
        do {
            System.out.print(current.data + " <-> ");
            current = current.next;
        } while (current != head);
        System.out.println("(back to head)");
    }

    // Display from tail to head
    public void displayBackward() {
        if (head == null) {
            System.out.println("List is empty");
            return;
        }
        // Connect the new node to the last node and head
        Node tail = head.previous;
        Node current = tail;
        do {
            System.out.print(current.data + " <-> ");
            current = current.previous;
        } while (current != tail);
        System.out.println("(back to tail)");
    }

    public static void main(String[] args) {
        CircularDoublyLinkedList list = new CircularDoublyLinkedList();
        list.add(10);
        list.add(20);
        list.add(30);
        list.displayForward();
        list.displayBackward();
        list.remove(20);
        list.displayForward();
    }
}