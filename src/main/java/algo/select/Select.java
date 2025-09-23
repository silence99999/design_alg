package algo.select;

public class Select {

    public static int select(int[] arr, int k) {
        if (k < 0 || k >= arr.length) {
            throw new IllegalArgumentException("k out of range");
        }
        return momSelect(arr, 0, arr.length - 1, k);
    }

    private static int momSelect(int[] arr, int left, int right, int k) {
        while (true) {
            if (left == right) {
                return arr[left];
            }

            int pivotValue = medianOfMedians(arr, left, right);
            int pivotIndex = partition(arr, left, right, pivotValue);

            if (k == pivotIndex) {
                return arr[k];
            } else if (k < pivotIndex) {
                right = pivotIndex - 1;
            } else {
                left = pivotIndex + 1;
            }
        }
    }


    private static int medianOfMedians(int[] arr, int left, int right) {
        int n = right - left + 1;
        int numMedians = (int) Math.ceil((double) n / 5);

        int[] medians = new int[numMedians];
        for (int i = 0; i < numMedians; i++) {
            int subLeft = left + i * 5;
            int subRight = Math.min(subLeft + 4, right);

            java.util.Arrays.sort(arr, subLeft, subRight + 1);
            medians[i] = arr[subLeft + (subRight - subLeft) / 2];
        }

        if (numMedians == 1) {
            return medians[0];
        } else {
            return medianOfMedians(medians, 0, numMedians - 1);
        }
    }

    private static int partition(int[] arr, int left, int right, int pivotValue) {
        while (left <= right) {
            while (arr[left] < pivotValue) left++;
            while (arr[right] > pivotValue) right--;

            if (left <= right) {
                int tmp = arr[left];
                arr[left] = arr[right];
                arr[right] = tmp;
                left++;
                right--;
            }
        }
        return left - 1;
    }
}
