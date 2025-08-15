import java.util.Arrays;

public class Sort012_Assignment {

    // Function to sort array containing only 0, 1, 2 using Dutch National Flag Algorithm
    public static void sortArray(int[] arr) {
        // Pointers:
        int low = 0;                 // points where next 0 will go
        int mid = 0;                 // current element pointer
        int high = arr.length - 1;   // points where next 2 will go

        // Process elements until mid crosses high
        while (mid <= high) {
            if (arr[mid] == 0) {
                // If element is 0 -> swap with position 'low'
                int temp = arr[low];
                arr[low] = arr[mid];
                arr[mid] = temp;

                // Move both low and mid forward
                low++;
                mid++;
            }
            else if (arr[mid] == 1) {
                // If element is 1 -> it's already in correct position
                mid++;
            }
            else { // arr[mid] == 2
                // If element is 2 -> swap with position 'high'
                int temp = arr[mid];
                arr[mid] = arr[high];
                arr[high] = temp;

                // Move high backward (do NOT move mid yet)
                high--;
            }
        }
    }

    public static void main(String[] args) {
        // Example Test Cases
        int[][] testCases = {
            {0, 1, 2, 1, 0, 2, 1, 0},
            {2, 2, 2, 2},
            {0, 0, 0, 0},
            {1, 1, 1, 1},
            {2, 0, 1},
            {}
        };

        // Print sorted output for each test case
        for (int[] test : testCases) {
            System.out.println("Original: " + Arrays.toString(test));
            sortArray(test);
            System.out.println("Sorted:   " + Arrays.toString(test));
            System.out.println();
        }
    }
}
