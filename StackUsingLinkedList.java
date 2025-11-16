
public class StackUsingLinkedList {

    // Node class
    static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
        }
    }

    private Node top;

    // Push element
    public void push(int value) {
        Node newNode = new Node(value);
        newNode.next = top;
        top = newNode;
    }

    // Pop element
    public int pop() {
        if (top == null) {
            throw new RuntimeException("Stack Underflow");
        }

        int popped = top.data;
        top = top.next;
        return popped;
    }

    // Peek
    public int peek() {
        if (top == null) {
            throw new RuntimeException("Stack is Empty");
        }
        return top.data;
    }

    // Check empty
    public boolean isEmpty() {
        return top == null;
    }

    // Print stack
    public void print() {
        System.out.print("Stack (top→bottom): ");
        Node temp = top;

        while (temp != null) {
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
        System.out.println();
    }

    // Test
    public static void main(String[] args) {
        StackUsingLinkedList st = new StackUsingLinkedList();

        st.push(5);
        st.push(15);
        st.push(25);

        st.print();

        System.out.println("Pop: " + st.pop());
        st.print();

        System.out.println("Peek: " + st.peek());
    }
}
