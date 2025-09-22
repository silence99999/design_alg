package algo.sort;

import algo.util.ArrayUtils;

public class QuickSort {

    public static void sort(int[] arr) {

        ArrayUtils.shuffle(arr);
        quicksort(arr, 0, arr.length - 1);
    }

    private static void quicksort(int[] arr, int low, int high) {
        if (low < high) {

            int p = ArrayUtils.partition(arr, low, high);

            if (p - low < high - p) {
                quicksort(arr, low, p - 1);
                quicksort(arr, p + 1, high);
            } else {
                quicksort(arr, p + 1, high);
                quicksort(arr, low, p - 1);
            }
        }
    }
}
