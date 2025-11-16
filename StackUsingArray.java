public class StackUsingArray {

    private int[] stack;
    private int top;
    private int capacity;

    public StackUsingArray(int capacity) {
        this.capacity = capacity;
        stack = new int[capacity];
        top = -1;
    }

    // Push element
    public void push(int value) {
        if (top == capacity - 1) {
            throw new RuntimeException("Stack Overflow");
        }
        stack[++top] = value;
    }

    // Pop element
    public int pop() {
        if (top == -1) {
            throw new RuntimeException("Stack Underflow");
        }
        return stack[top--];
    }

    // Peek top element
    public int peek() {
        if (top == -1) {
            throw new RuntimeException("Stack is Empty");
        }
        return stack[top];
    }

    // Check empty
    public boolean isEmpty() {
        return top == -1;
    }

    // Check full
    public boolean isFull() {
        return top == capacity - 1;
    }

    // Print stack
    public void print() {
        System.out.print("Stack (top→bottom): ");
        for (int i = top; i >= 0; i--) {
            System.out.print(stack[i] + " ");
        }
        System.out.println();
    }

    // Testing
    public static void main(String[] args) {
        StackUsingArray st = new StackUsingArray(5);

        st.push(10);
        st.push(20);
        st.push(30);

        st.print();

        System.out.println("Popped: " + st.pop());
        st.print();

        System.out.println("Top element: " + st.peek());
    }
}
