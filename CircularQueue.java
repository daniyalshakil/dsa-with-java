public class CircularQueue {

    private int[] queue;
    private int front, rear, size, capacity;

    public CircularQueue(int capacity) {
        this.capacity = capacity;
        queue = new int[capacity];
        front = 0;
        rear = -1;
        size = 0;
    }

    // Enqueue with circular indexing
    public void enqueue(int value) {
        if (size == capacity) {
            throw new RuntimeException("Queue is Full");
        }
        rear = (rear + 1) % capacity;
        queue[rear] = value;
        size++;
    }

    // Dequeue
    public int dequeue() {
        if (size == 0) {
            throw new RuntimeException("Queue is Empty");
        }

        int removed = queue[front];
        front = (front + 1) % capacity;
        size--;
        return removed;
    }

    // Print
    public void print() {
        System.out.print("Circular Queue: ");
        for (int i = 0; i < size; i++) {
            int index = (front + i) % capacity;
            System.out.print(queue[index] + " ");
        }
        System.out.println();
    }

    // Test
    public static void main(String[] args) {
        CircularQueue cq = new CircularQueue(5);

        cq.enqueue(10);
        cq.enqueue(20);
        cq.enqueue(30);
        cq.print();

        System.out.println("Dequeued: " + cq.dequeue());
        cq.print();

        cq.enqueue(40);
        cq.enqueue(50);
        cq.enqueue(60); // circular movement
        cq.print();
    }
}

