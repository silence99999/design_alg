package algo.sort;

import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.Random;

import static org.junit.jupiter.api.Assertions.*;

class MergeSortTest {

    @Test
    void testSmallArray() {
        int[] arr = {5, 3, 8, 1, 2};
        MergeSort.sort(arr);
        assertTrue(MergeSort.isSorted(arr));
    }

    @Test
    void testAlreadySorted() {
        int[] arr = {1, 2, 3, 4, 5};
        MergeSort.sort(arr);
        assertArrayEquals(new int[]{1, 2, 3, 4, 5}, arr);
    }

    @Test
    void testReverseSorted() {
        int[] arr = {5, 4, 3, 2, 1};
        MergeSort.sort(arr);
        assertArrayEquals(new int[]{1, 2, 3, 4, 5}, arr);
    }

    @Test
    void testWithDuplicates() {
        int[] arr = {2, 3, 2, 1, 1};
        MergeSort.sort(arr);
        assertArrayEquals(new int[]{1, 1, 2, 2, 3}, arr);
    }

    @Test
    void testLargeRandomArray() {
        Random rand = new Random(42);
        int[] arr = rand.ints(10_000, -1000, 1000).toArray();

        int[] expected = arr.clone();
        Arrays.sort(expected);

        MergeSort.sort(arr);
        assertArrayEquals(expected, arr);
    }
}
