package algo.sort;

import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.Random;

import static org.junit.jupiter.api.Assertions.*;

public class SortingTest {
    Random rand = new Random();

    @Test
    void testRandomArrays() {
        for (int t = 0; t < 50; t++) {
            int[] arr = rand.ints(1000, -10000, 10000).toArray();
            int[] expected = arr.clone();
            Arrays.sort(expected);

            int[] mergeSorted = arr.clone();
            MergeSort.sort(mergeSorted);
            assertArrayEquals(expected, mergeSorted, "MergeSort failed");

            int[] quickSorted = arr.clone();
            QuickSort qs = new QuickSort();
            qs.sort(quickSorted);
            assertArrayEquals(expected, quickSorted, "QuickSort failed");
        }
    }

    @Test
    void testAdversarialArrays() {
        int[] arr1 = {1,2,3,4,5,6,7,8,9};     // already sorted
        int[] arr2 = {9,8,7,6,5,4,3,2,1};     // reverse
        int[] arr3 = new int[1000];           // all equal

        int[][] cases = {arr1, arr2, arr3};
        for (int[] arr : cases) {
            int[] expected = arr.clone();
            Arrays.sort(expected);

            int[] mergeSorted = arr.clone();
            MergeSort.sort(mergeSorted);
            assertArrayEquals(expected, mergeSorted);

            int[] quickSorted = arr.clone();
            QuickSort qs = new QuickSort();
            qs.sort(quickSorted);
            assertArrayEquals(expected, quickSorted);
        }
    }

    @Test
    void testQuickSortDepthBound() {
        int n = 10_000;
        int[] arr = rand.ints(n, -100000, 100000).toArray();
        QuickSort qs = new QuickSort();
        qs.sort(arr);

        int maxDepth = qs.getMaxDepth();
        int bound = 2 * (int)(Math.floor(Math.log(n) / Math.log(2))) + 5;
        assertTrue(maxDepth <= bound, "QuickSort recursion depth too high");
    }
}
