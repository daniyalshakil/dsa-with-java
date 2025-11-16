public class DynamicArray {
    private int[] arr;
    private int size;     // number of elements
    private int capacity; // length of array

    // Constructor
    public DynamicArray() {
        capacity = 5;
        arr = new int[capacity];
        size = 0;
    }

    // Add element at the end
    public void add(int value) {
        if (size == capacity) {
            resize();
        }
        arr[size++] = value;
    }

    // Insert element at given index
    public void insert(int index, int value) {
        if (index < 0 || index > size) {
            throw new IndexOutOfBoundsException("Invalid index");
        }

        if (size == capacity) {
            resize();
        }

        for (int i = size - 1; i >= index; i--) {
            arr[i + 1] = arr[i];
        }

        arr[index] = value;
        size++;
    }

    // Remove element at index
    public int remove(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Invalid index");
        }

        int removed = arr[index];
        for (int i = index; i < size - 1; i++) {
            arr[i] = arr[i + 1];
        }
        size--;
        return removed;
    }

    // Get element at index
    public int get(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Invalid index");
        }
        return arr[index];
    }

    // Resize underlying array (double capacity)
    private void resize() {
        capacity *= 2;
        int[] newArr = new int[capacity];
        System.arraycopy(arr, 0, newArr, 0, size);
        arr = newArr;
    }

    // Current number of elements
    public int size() {
        return size;
    }

    // Print array
    public void print() {
        System.out.print("Dynamic Array: ");
        for (int i = 0; i < size; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }

    // Test program
    public static void main(String[] args) {
        DynamicArray da = new DynamicArray();

        da.add(10);
        da.add(20);
        da.add(30);
        da.add(40);
        da.add(50);

        da.print();

        da.insert(2, 99);
        da.print();

        da.remove(3);
        da.print();

        System.out.println("Element at index 2: " + da.get(2));
        System.out.println("Size: " + da.size());
    }
}

