package cli;

import algo.sort.MergeSort;
import algo.sort.QuickSort;
import algo.select.Select;
import algo.geom.ClosestPair;
import algo.geom.Point;

import java.io.FileWriter;
import java.io.IOException;
import java.util.Arrays;

public class Main {
    public static void main(String[] args) throws IOException {
        if (args.length < 2) {
            System.out.println("Usage: java -jar design_alg.jar --algo [mergesort|quicksort|select|closest]");
            return;
        }
        QuickSort qs = new QuickSort();
        String algo = args[1];
        int[] arr = {5, 3, 8, 2, 7, 1, 6, 4};
        long start = System.nanoTime();
        switch (algo) {
            case "mergesort":
                MergeSort.sort(arr);
                break;
            case "quicksort":
                qs.sort(arr);
                break;
            case "select":
                int k = 3;
                int kth = Select.select(arr, k);
                System.out.println("Selected " + k + "-th smallest: " + kth);
                break;
            case "closest":
                Point[] points = {
                        new Point(0, 0),
                        new Point(1, 5),
                        new Point(3, 4),
                        new Point(7, 2)
                };
                double dist = ClosestPair.closest(points);
                System.out.println("Closest distance = " + dist);
                break;
            default:
                System.out.println("Unknown algorithm: " + algo);
                return;
        }

        long end = System.nanoTime();

        try (FileWriter writer = new FileWriter("results.csv", true)) {
            writer.write(algo + "," + (end - start) / 1e6 + "ms," + Arrays.toString(arr) + "\n");
        }
    }
}
