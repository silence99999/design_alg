package algo.sort;

import algo.select.Select;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class SelectTest {

    @Test
    void testSelectSmallArray() {
        int[] arr = {3, 1, 4, 1, 5};
        assertEquals(1, Select.select(arr, 0));
        assertEquals(1, Select.select(arr, 1));
        assertEquals(3, Select.select(arr, 2));
        assertEquals(4, Select.select(arr, 3));
        assertEquals(5, Select.select(arr, 4));
    }

    @Test
    void testSelectWithDuplicates() {
        int[] arr = {7, 7, 7, 7, 7};
        for (int i = 0; i < arr.length; i++) {
            assertEquals(7, Select.select(arr, i));
        }
    }

    @Test
    void testSelectSortedArray() {
        int[] arr = {1, 2, 3, 4, 5};
        for (int i = 0; i < arr.length; i++) {
            assertEquals(i + 1, Select.select(arr, i));
        }
    }

    @Test
    void testSelectReverseArray() {
        int[] arr = {9, 7, 5, 3, 1};
        assertEquals(1, Select.select(arr, 0));
        assertEquals(3, Select.select(arr, 1));
        assertEquals(5, Select.select(arr, 2));
        assertEquals(7, Select.select(arr, 3));
        assertEquals(9, Select.select(arr, 4));
    }

    @Test
    void testOutOfRangeThrows() {
        int[] arr = {2, 4, 6};
        assertThrows(IllegalArgumentException.class, () -> Select.select(arr, -1));
        assertThrows(IllegalArgumentException.class, () -> Select.select(arr, 3));
    }
}
