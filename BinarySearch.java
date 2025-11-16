public class BinarySearch {

    // Iterative Binary Search
    public static int iterativeSearch(int[] arr, int target) {
        int left = 0;
        int right = arr.length - 1;

        while (left <= right) {
            int mid = left + (right - left) / 2;

            if (arr[mid] == target)
                return mid;
            else if (arr[mid] < target)
                left = mid + 1;
            else
                right = mid - 1;
        }

        return -1; // not found
    }

    // Recursive Binary Search
    public static int recursiveSearch(int[] arr, int left, int right, int target) {

        if (left > right) {
            return -1;
        }

        int mid = left + (right - left) / 2;

        if (arr[mid] == target)
            return mid;

        if (arr[mid] < target)
            return recursiveSearch(arr, mid + 1, right, target);

        return recursiveSearch(arr, left, mid - 1, target);
    }

    // Testing
    public static void main(String[] args) {
        int[] arr = { 5, 10, 15, 20, 25, 30 };
        int target = 20;

        System.out.println("Iterative Search Index: " + iterativeSearch(arr, target));
        System.out.println("Recursive Search Index: " +
            recursiveSearch(arr, 0, arr.length - 1, target));
    }
}

