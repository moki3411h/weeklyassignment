package week4;

import java.util.Arrays;

public class RiskThresholdBinary {

    // Linear Search (unsorted)
    public static void linearSearch(int[] arr, int target) {

        int comparisons = 0;
        boolean found = false;

        for (int i = 0; i < arr.length; i++) {
            comparisons++;

            if (arr[i] == target) {
                System.out.println("Linear: Found at index " + i);
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Linear: threshold=" + target + " → not found");
        }

        System.out.println("Comparisons: " + comparisons);
    }

    // Binary floor (largest <= target)
    public static int floor(int[] arr, int target, int[] comp) {

        int low = 0, high = arr.length - 1;
        int floor = -1;

        while (low <= high) {
            int mid = (low + high) / 2;
            comp[0]++;

            if (arr[mid] == target)
                return arr[mid];

            if (arr[mid] < target) {
                floor = arr[mid];
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }

        return floor;
    }

    // Binary ceiling (smallest >= target)
    public static int ceiling(int[] arr, int target, int[] comp) {

        int low = 0, high = arr.length - 1;
        int ceil = -1;

        while (low <= high) {
            int mid = (low + high) / 2;
            comp[0]++;

            if (arr[mid] == target)
                return arr[mid];

            if (arr[mid] > target) {
                ceil = arr[mid];
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }

        return ceil;
    }

    // insertion point (lower bound)
    public static int insertionPoint(int[] arr, int target) {

        int low = 0, high = arr.length;

        while (low < high) {
            int mid = (low + high) / 2;

            if (arr[mid] < target)
                low = mid + 1;
            else
                high = mid;
        }

        return low;
    }

    public static void main(String[] args) {

        int[] risks = {10, 25, 50, 100};

        // Linear search (unsorted allowed)
        linearSearch(risks, 30);

        // Binary operations require sorted
        Arrays.sort(risks);

        int[] comparisons = {0};

        int floor = floor(risks, 30, comparisons);
        int ceiling = ceiling(risks, 30, comparisons);
        int insert = insertionPoint(risks, 30);

        System.out.println("\nBinary Search Results:");
        System.out.println("Floor(30): " + floor);
        System.out.println("Ceiling(30): " + ceiling);
        System.out.println("Insertion Index: " + insert);
        System.out.println("Comparisons: " + comparisons[0]);
    }
}