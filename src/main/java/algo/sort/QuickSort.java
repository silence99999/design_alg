package algo.sort;

public class QuickSort {
    private int maxDepth;

    public void sort(int[] arr) {
        maxDepth = 0;
        quicksort(arr, 0, arr.length - 1, 1);
    }

    private void quicksort(int[] arr, int lo, int hi, int depth) {
        if (lo < hi) {
            maxDepth = Math.max(maxDepth, depth);
            int p = partition(arr, lo, hi);
            quicksort(arr, lo, p - 1, depth + 1);
            quicksort(arr, p + 1, hi, depth + 1);
        }
    }

    private int partition(int[] arr, int lo, int hi) {
        int pivot = arr[hi];
        int i = lo - 1;
        for (int j = lo; j < hi; j++) {
            if (arr[j] <= pivot) {
                i++;
                swap(arr, i, j);
            }
        }
        swap(arr, i + 1, hi);
        return i + 1;
    }

    private void swap(int[] arr, int i, int j) {
        int tmp = arr[i];
        arr[i] = arr[j];
        arr[j] = tmp;
    }

    public int getMaxDepth() {
        return maxDepth;
    }
}
