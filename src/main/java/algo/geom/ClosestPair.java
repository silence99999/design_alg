package algo.geom;

import java.util.Arrays;
import java.util.Comparator;

public class ClosestPair {

    public static double closest(Point[] points) {
        if (points.length < 2) {
            throw new IllegalArgumentException("Need at least 2 points");
        }

        Point[] sortedByX = points.clone();
        Arrays.sort(sortedByX, Comparator.comparingDouble(p -> p.x));

        Point[] aux = new Point[points.length];
        return closestRec(sortedByX, aux, 0, points.length - 1);
    }

    private static double closestRec(Point[] pts, Point[] aux, int lo, int hi) {
        if (hi - lo <= 3) {
            double min = Double.POSITIVE_INFINITY;
            for (int i = lo; i <= hi; i++) {
                for (int j = i + 1; j <= hi; j++) {
                    min = Math.min(min, dist(pts[i], pts[j]));
                }
            }
            Arrays.sort(pts, lo, hi + 1, Comparator.comparingDouble(p -> p.y));
            return min;
        }

        int mid = (lo + hi) >>> 1;
        double midX = pts[mid].x;

        double d1 = closestRec(pts, aux, lo, mid);
        double d2 = closestRec(pts, aux, mid + 1, hi);
        double d = Math.min(d1, d2);

        mergeByY(pts, aux, lo, mid, hi);

        int m = 0;
        for (int i = lo; i <= hi; i++) {
            if (Math.abs(pts[i].x - midX) < d) {
                aux[m++] = pts[i];
            }
        }

        for (int i = 0; i < m; i++) {
            for (int j = i + 1; j < m && (aux[j].y - aux[i].y) < d; j++) {
                d = Math.min(d, dist(aux[i], aux[j]));
            }
        }
        return d;
    }

    private static void mergeByY(Point[] pts, Point[] aux, int lo, int mid, int hi) {
        int i = lo, j = mid + 1, k = lo;
        while (i <= mid && j <= hi) {
            if (pts[i].y <= pts[j].y) {
                aux[k++] = pts[i++];
            } else {
                aux[k++] = pts[j++];
            }
        }
        while (i <= mid) aux[k++] = pts[i++];
        while (j <= hi) aux[k++] = pts[j++];
        for (i = lo; i <= hi; i++) pts[i] = aux[i];
    }

    private static double dist(Point a, Point b) {
        double dx = a.x - b.x, dy = a.y - b.y;
        return Math.sqrt(dx * dx + dy * dy);
    }
}
