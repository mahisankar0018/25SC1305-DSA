import java.util.*;

public class JioBucketSort {

    /** Bucket sort. Assumes values in [0, maxVal). Uses k buckets. */
    static int[] bucketSort(int[] arr, int maxVal, int k) {
        if (arr == null) {
            throw new IllegalArgumentException("Array cannot be null");
        }
        if (maxVal <= 0) {
            throw new IllegalArgumentException("maxVal must be positive");
        }
        if (k <= 0) {
            throw new IllegalArgumentException("Number of buckets must be positive");
        }

        @SuppressWarnings("unchecked")
        List<Integer>[] buckets = new List[k];

        for (int i = 0; i < k; i++) {
            buckets[i] = new ArrayList<>();
        }

        int bucketWidth = (maxVal + k - 1) / k;   // ceiling division

        // TODO 1: distribute each arr[i] into bucket index = arr[i] / bucketWidth
        for (int value : arr) {
            if (value < 0 || value >= maxVal) {
                throw new IllegalArgumentException("Value out of range: " + value);
            }

            int bucketIndex = value / bucketWidth;

            if (bucketIndex >= k) {
                bucketIndex = k - 1;
            }

            buckets[bucketIndex].add(value);
        }

        System.out.println("Bucket Assignment:");
        for (int i = 0; i < k; i++) {
            int start = i * bucketWidth;
            int end = start + bucketWidth - 1;
            System.out.println("b" + i + " (" + start + "-" + end + "): " + buckets[i]);
        }

        int[] out = new int[arr.length];
        int idx = 0;

        for (List<Integer> bucket : buckets) {

            // TODO 2: sort the bucket and append to out[]
            Collections.sort(bucket);

            for (int value : bucket) {
                out[idx++] = value;
            }
        }

        return out;
    }

    public static void main(String[] args) {

        int[] arr = {37, 12, 78, 25, 91, 4, 56, 8, 33, 67, 19, 45};

        int maxVal = 100;
        int k = 10;

        System.out.println("Reliance Jio CDR Duration Sorting using Bucket Sort");
        System.out.println("--------------------------------------------------");
        System.out.println("Input Array: " + Arrays.toString(arr));
        System.out.println();

        int[] sorted = bucketSort(arr, maxVal, k);

        System.out.println("\nFinal Sorted Array:");
        System.out.println(Arrays.toString(sorted));

        System.out.println("\nTime Complexity:");
        System.out.println("Average Case: O(n + k), when values are uniformly distributed");
        System.out.println("Worst Case: O(n log n), because each bucket is sorted using Collections.sort()");
        System.out.println("Space Complexity: O(n + k)");

        System.out.println("\nSorting Comparison:");
        System.out.println("Counting Sort: Best for small integer range");
        System.out.println("Bucket Sort: Best for uniform or adaptive numeric distribution");
        System.out.println("Radix Sort: Best for fixed-digit-width keys");
    }
}
