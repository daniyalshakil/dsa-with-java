public class QueueUsingLinkedList {

    static class Node {
        int data;
        Node next;
        Node(int data) { this.data = data; }
    }

    private Node front, rear;
    private int size = 0;

    // Enqueue
    public void enqueue(int value) {
        Node newNode = new Node(value);

        if (rear == null) {
            front = rear = newNode;
        } else {
            rear.next = newNode;
            rear = newNode;
        }

        this.size++;
    }

    // Dequeue
    public int dequeue() {
        if (front == null) {
            throw new RuntimeException("Queue Underflow");
        }

        int removed = front.data;
        front = front.next;

        if (front == null) { // queue becomes empty
            rear = null;
        }
        size--;
        return removed;
    }

    // Front element
    public int peek() {
        if (front == null) {
            throw new RuntimeException("Queue is Empty");
        }
        return front.data;
    }

    // Print
    public void print() {
        System.out.print("Queue (front→rear): ");
        Node temp = front;

        while (temp != null) {
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
        System.out.println();
    }

    // Test
    public static void main(String[] args) {
        QueueUsingLinkedList q = new QueueUsingLinkedList();

        q.enqueue(5);
        q.enqueue(10);
        q.enqueue(15);

        q.print();

        System.out.println("Dequeued: " + q.dequeue());
        q.print();

        System.out.println("Peek: " + q.peek());
    }
}

