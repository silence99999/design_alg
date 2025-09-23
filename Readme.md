### 1. Architecture Notes
- Benchmarks are run using **JMH**, which provides reliable microbenchmarking by controlling JVM warmup, iterations, and GC interference.
- **Depth** is measured as recursion depth during execution; in sorting algorithms it corresponds to the size of the recursion tree.
- **Allocations** are minimized by reusing arrays where possible; MergeSort incurs extra allocations due to auxiliary arrays, while QuickSort and Select are in-place.
- JVM optimizations (like inlining, escape analysis, and compiler blackholes) help reduce artificial overheads.

---

### 2. Recurrence Analysis

#### **Deterministic Select**
- Method: Median-of-medians algorithm.
- Recurrence:
    - Partitioning: Θ(n)
    - Recursive call on at most `7n/10` elements.
    - T(n) = T(n/5) + T(7n/10) + Θ(n).
- By Akra–Bazzi: **Θ(n)** expected runtime.
- Low recursion depth (O(log n)) and minimal allocations make it memory efficient.

#### **MergeSort**
- Method: Divide array into halves, recursively sort, then merge.
- Recurrence: T(n) = 2T(n/2) + Θ(n).
- By Master Theorem: **Θ(n log n)**.
- Depth is O(log n), but allocations happen for each merge step.

#### **QuickSort**
- Method: Partition around pivot, recursively sort subarrays.
- Recurrence: T(n) = T(k) + T(n − k − 1) + Θ(n).
- With random/average pivots: **Θ(n log n)**.
- Worst case: **Θ(n²)** (rare with random pivots).
- In-place, so allocations are low, but depth varies with pivot quality.

---

### 3. Plots & Constant-Factor Effects

- **Time vs n**:  
  Deterministic Select grows linearly, while MergeSort/QuickSort grow superlinearly, matching theory.
- **Depth vs n**:
    - Select: logarithmic depth.
    - MergeSort: strict O(log n).
    - QuickSort: variable depth, sometimes deeper than MergeSort.
- **Constant factors**:
    - MergeSort slower due to frequent array allocations and cache-unfriendly merges.
    - QuickSort benefits from in-place partitioning but suffers if pivot choice is poor.
    - GC overhead is small but visible in long runs.
    - CPU cache locality strongly favors QuickSort on medium inputs.

---

### 4. Summary

- **Theory vs Measurements**:
    - Select: Θ(n) matches linear growth in benchmarks.
    - MergeSort & QuickSort: Θ(n log n) scaling confirmed.
- **Alignment**: Growth trends align with theoretical bounds.
- **Mismatch**: Constants matter. QuickSort is often slightly slower than MergeSort at large n despite same asymptotics, due to pivot randomness and deeper recursion.
- **Takeaway**: Asymptotics explain scaling, but architecture-level details (allocation, cache, GC) dominate practical performance.

---

# Algorithm Benchmarking (JMH)

This project benchmarks different selection and sorting algorithms using **JMH (Java Microbenchmark Harness)**.

---

## 📊 Benchmark Results

The following chart shows the average execution time (ms/op) for each algorithm on different input sizes:

![Benchmark Plot](benchmark_plot.png)

---