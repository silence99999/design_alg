package algo.geom;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ClosestPairTest {

    @Test
    void testTwoPoints() {
        Point[] pts = {new Point(0, 0), new Point(3, 4)};
        assertEquals(5.0, ClosestPair.closest(pts), 1e-9);
    }

    @Test
    void testMultiplePoints() {
        Point[] pts = {
                new Point(0, 0),
                new Point(5, 5),
                new Point(1, 1),
                new Point(10, 10)
        };
        assertEquals(Math.sqrt(2), ClosestPair.closest(pts), 1e-9);
    }

    @Test
    void testDuplicates() {
        Point[] pts = {
                new Point(2, 2),
                new Point(2, 2),
                new Point(3, 3)
        };
        assertEquals(0.0, ClosestPair.closest(pts), 1e-9);
    }

    @Test
    void testLinePoints() {
        Point[] pts = {
                new Point(0, 0),
                new Point(1, 0),
                new Point(2, 0),
                new Point(3, 0)
        };
        assertEquals(1.0, ClosestPair.closest(pts), 1e-9);
    }

    @Test
    void testInvalidInput() {
        Point[] pts = {new Point(1, 1)};
        assertThrows(IllegalArgumentException.class, () -> ClosestPair.closest(pts));
    }
}
