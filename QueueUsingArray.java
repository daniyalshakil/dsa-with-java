public class QueueUsingArray {

    private int[] queue;
    private int front, rear, size, capacity;

    public QueueUsingArray(int capacity) {
        this.capacity = capacity;
        queue = new int[capacity];
        front = 0;
        rear = -1;
        size = 0;
    }

    // Enqueue
    public void enqueue(int value) {
        if (size == capacity) {
            throw new RuntimeException("Queue Overflow");
        }
        rear++;
        queue[rear] = value;
        size++;
    }

    // Dequeue
    public int dequeue() {
        if (size == 0) {
            throw new RuntimeException("Queue Underflow");
        }
        int removed = queue[front];
        front++;
        size--;
        return removed;
    }

    // Check empty
    public boolean isEmpty() {
        return size == 0;
    }

    // Check full
    public boolean isFull() {
        return size == capacity;
    }

    // Print
    public void print() {
        System.out.print("Queue (front→rear): ");
        for (int i = front; i <= rear; i++) {
            System.out.print(queue[i] + " ");
        }
        System.out.println();
    }

    // Test
    public static void main(String[] args) {
        QueueUsingArray q = new QueueUsingArray(5);
        q.enqueue(10);
        q.enqueue(20);
        q.enqueue(30);
        q.print();

        System.out.println("Dequeued: " + q.dequeue());
        q.print();
    }
}

