public class DoublyLinkedList {

    // Node class
    static class Node {
        int data;
        Node prev;
        Node next;

        Node(int data) {
            this.data = data;
        }
    }

    private Node head;
    private Node tail;

    // Insert at end
    public void insert(int data) {
        Node newNode = new Node(data);

        if (head == null) {
            head = tail = newNode;
            return;
        }

        tail.next = newNode;
        newNode.prev = tail;
        tail = newNode;
    }

    // Insert at beginning
    public void insertAtBeginning(int data) {
        Node newNode = new Node(data);

        if (head == null) {
            head = tail = newNode;
            return;
        }

        newNode.next = head;
        head.prev = newNode;
        head = newNode;
    }

    // Delete a node
    public boolean delete(int key) {
        if (head == null) return false;

        Node temp = head;

        // If head is to be deleted
        if (temp.data == key) {
            head = head.next;
            if (head != null) head.prev = null;
            else tail = null;
            return true;
        }

        while (temp != null) {
            if (temp.data == key) {
                if (temp.next != null)
                    temp.next.prev = temp.prev;

                if (temp.prev != null)
                    temp.prev.next = temp.next;

                if (temp == tail)
                    tail = temp.prev;

                return true;
            }
            temp = temp.next;
        }
        return false;
    }

    // Search a node
    public boolean search(int key) {
        Node temp = head;

        while (temp != null) {
            if (temp.data == key) return true;
            temp = temp.next;
        }
        return false;
    }

    // Display forward
    public void displayForward() {
        Node temp = head;
        System.out.print("Forward: ");
        while (temp != null) {
            System.out.print(temp.data + " <-> ");
            temp = temp.next;
        }
        System.out.println("null");
    }

    // Display backward
    public void displayBackward() {
        Node temp = tail;
        System.out.print("Backward: ");
        while (temp != null) {
            System.out.print(temp.data + " <-> ");
            temp = temp.prev;
        }
        System.out.println("null");
    }

    // Test the doubly linked list
    public static void main(String[] args) {
        DoublyLinkedList dll = new DoublyLinkedList();

        dll.insert(10);
        dll.insert(20);
        dll.insert(30);
        dll.insertAtBeginning(5);

        dll.displayForward();
        dll.displayBackward();

        System.out.println("Search 20: " + dll.search(20));
        System.out.println("Delete 10: " + dll.delete(10));

        dll.displayForward();
    }
}

