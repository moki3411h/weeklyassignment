package week4;

import java.util.Arrays;

public class AccountIDLookup {

    // Linear Search (first + last)
    public static void linearSearch(String[] arr, String target) {

        int first = -1;
        int last = -1;
        int comparisons = 0;

        for (int i = 0; i < arr.length; i++) {
            comparisons++;

            if (arr[i].equals(target)) {
                if (first == -1)
                    first = i;
                last = i;
            }
        }

        System.out.println("Linear Search:");
        System.out.println("First Occurrence: " + first);
        System.out.println("Last Occurrence: " + last);
        System.out.println("Comparisons: " + comparisons);
    }

    // Binary search (find one index)
    public static int binarySearch(String[] arr, String target, int[] comparisons) {

        int low = 0;
        int high = arr.length - 1;

        while (low <= high) {

            int mid = (low + high) / 2;
            comparisons[0]++;

            int cmp = arr[mid].compareTo(target);

            if (cmp == 0)
                return mid;
            else if (cmp < 0)
                low = mid + 1;
            else
                high = mid - 1;
        }

        return -1;
    }

    // Count duplicates
    public static int countOccurrences(String[] arr, String target, int index) {

        if (index == -1) return 0;

        int count = 1;

        int left = index - 1;
        while (left >= 0 && arr[left].equals(target)) {
            count++;
            left--;
        }

        int right = index + 1;
        while (right < arr.length && arr[right].equals(target)) {
            count++;
            right++;
        }

        return count;
    }

    public static void main(String[] args) {

        String[] logs = {"accB", "accA", "accB", "accC"};

        // Linear Search (unsorted allowed)
        linearSearch(logs, "accB");

        // Sort for binary search
        Arrays.sort(logs);

        System.out.println("\nSorted Logs:");
        System.out.println(Arrays.toString(logs));

        int[] comparisons = {0};

        int index = binarySearch(logs, "accB", comparisons);
        int count = countOccurrences(logs, "accB", index);

        System.out.println("\nBinary Search:");
        System.out.println("Index: " + index);
        System.out.println("Comparisons: " + comparisons[0]);
        System.out.println("Count: " + count);
    }
}