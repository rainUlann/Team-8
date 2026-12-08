# Complexity and Benchmark Report

Notation: **n** = number of items, **h** = height of the BST, **V** = locations, **E** = roads, **k** = delivery stops,
**q** = pending orders, **m** = items in one cart. "Auxiliary space" means the *extra* memory an operation needs,
not counting the data it is working on.

## 1. Big-O of the major operations

### Custom data structures

| Structure | Operation | Time | Auxiliary space |
|-----------|-----------|------|-----------------|
| Linked list (`CustomLinkedList`) | `addFirst`, `addLast` (we keep a tail pointer), `removeFirst` | O(1) | O(1) |
| | `get(i)`, `removeAt(i)` | O(n) | O(1) |
| Stack (`CustomStack`, array) | `push` | O(1) amortized (O(n) when the array doubles) | O(1) amortized |
| | `pop`, `peek` | O(1) | O(1) |
| Queue (`CustomQueue`, linked) | `enqueue`, `dequeue`, `peek` | O(1) | O(1) |
| Heap (`MinHeap`) | `insert`, `extractMin` | O(log n) | O(1) |
| | `peek` | O(1) | O(1) |
| BST (`BinarySearchTree`) | `insert`, `search`, `delete` | O(log n) average, **O(n) worst** (sorted inserts make a line) | `search`: O(1); `insert`/`delete`: O(h) recursion |
| | `inOrder` | O(n) | O(n) result + O(h) recursion |

### Store features

| Feature | Time | Auxiliary space |
|---------|------|-----------------|
| `ProductCatalog.addProduct` | O(h) for the BST + O(1) amortized for the ArrayList | O(h) |
| `ProductCatalog.removeProduct` | O(h) for the BST + O(n) for `ArrayList.remove` | O(h) |
| `ProductCatalog.searchByName` | O(n * L), L = length of the name | O(r), r = matches |
| `ProductCatalog.getSortedById` (Merge Sort on a copy) | O(n log n) | O(n) |
| `Cart.addItem`, `Cart.getTotal` | O(m) | O(1) |
| `OrderManager.placeOrder` | O(m) for the stock check + O(1) (queue) or O(log q) (heap) | O(m) |
| `OrderManager.processNextOrder` | O(1) standard, O(log q) express | O(1) |
| `OrderManager.getPendingExpress` (Insertion Sort of a copy) | O(q^2) | O(q) |
| `Recommender.recommend` | O(n log n) | O(n) |

### Sorting algorithms

| Algorithm | Best | Average | Worst | Aux. space | Stable |
|-----------|------|---------|-------|-----------|--------|
| Bubble (with early exit) | O(n) | O(n^2) | O(n^2) | O(1) | yes |
| Selection | O(n^2) | O(n^2) | O(n^2) | O(1) | no |
| Insertion | O(n) | O(n^2) | O(n^2) | O(1) | yes |
| Merge | O(n log n) | O(n log n) | O(n log n) | O(n) | yes |
| Quick (middle pivot) | O(n log n) | O(n log n) | O(n^2) | O(log n) average recursion, O(n) worst | no |

### Searching algorithms

| Algorithm | Time | Aux. space | Needs sorted data? |
|-----------|------|------------|--------------------|
| Sequential search | O(n) | O(1) | no |
| Binary search (iterative) | O(log n) | O(1) | **yes** |
| Binary search (recursive) | O(log n) | O(log n) call stack | **yes** |

Note: our binary searches first check that the list is sorted (to guarantee they are never used on unsorted data).
That check is O(n). In a real program you would sort once and skip the repeated check; we keep it as a safety net.

### Graph and delivery

| Operation | Time | Aux. space |
|-----------|------|------------|
| BFS (queue) / DFS (stack) | O(V + E) | O(V) |
| `shortestDistances` (Dijkstra, simple array version) | O(V^2) | O(V) |
| `nearestNeighborRoute` (k rounds of Dijkstra) | O(k * V^2) | O(V + k) |

## 2. The delivery heuristic and its limitations

**Method – Nearest Neighbor:** start at the Warehouse; repeatedly drive to the closest stop not yet visited
(closest = shortest road distance). It is fast and easy to explain, but it is only a *heuristic* (a rule of thumb).

**Limitations**

1. **Greedy, not optimal.** A choice that looks best now can force a long drive later. Example from our tests
   (`TestDeliveryPlanner`): roads `B -2- D -1- A -2- C` with the depot at D. Greedy gives D -> A -> C -> B = **8 km**,
   but D -> B -> A -> C = **7 km**.
2. **Finding the best route needs all orders of stops.** That is k! possibilities, which is impractical beyond about 10 stops.
3. **Depends on the start and on tie-breaking.** Starting elsewhere, or breaking ties differently, can change the route.
4. **Ignores real-world factors:** express urgency, delivery time windows, vehicle capacity, traffic, one-way roads.
5. **One-way trip only:** it does not plan the return to the Warehouse.
6. **Unreachable stops** are skipped and reported instead of being scheduled.

## 3. Benchmark (sorting)
**Input conditions (identical for every algorithm):**

- Data type: `Integer[]`, values 0 to 99,999, from `new Random(42)` (fixed seed, so everyone gets the same numbers)
- Three **sizes**: 1,000 / 5,000 / 10,000
- Three **conditions**: random, already sorted, reversed
- Every algorithm sorts its **own identical copy** of the same input array
- A warm-up run happens first; each time is the **average of 3 runs** in milliseconds
- Every result is checked to be sorted (the program stops with an error if an algorithm is wrong)

| Condition | Size | Bubble | Selection | Insertion | Merge | Quick |
|-----------|------|--------|-----------|-----------|-------|-------|
| Random | 1,000 | 10.51 | 3.14 | 4.41 | 3.58 | 0.35 |
| Random | 5,000 | 157.61 | 64.64 | 35.10 | 20.32 | 1.82|
| Random | 10,000 | 516.13 | 178.13 | 145.39 | 24.31 | 2.39 |
| Already sorted | 1,000 | 0.02 | 2.21 | 0.04 | 0.56 | 0.11 |
| Already sorted | 5,000 | 0.03 | 39.85 | 0.05 | 14.11 | 0.98 |
| Already sorted | 10,000 | 0.07 | 178.84 | 0.18 | 34.08 | 2.52 |
| Reversed | 1,000 | 7.34 | 1.65 | 4.18 | 3.31 | 0.17 |
| Reversed | 5,000 | 186.23 | 53.70 | 95.03 | 18.56 | 0.97 |
| Reversed | 10,000 | 724.66 | 177.19 | 451.63 | 9.57 | 2.06 |

**Analysis:

On random data, doubling the input from 5,000 to 10,000 items made Bubble Sort about 3.3x slower (157.61 ms to 516.13 ms), Selection Sort about 2.8x slower (64.64 ms to 178.13 ms), and Insertion Sort about 4.1x slower (35.10 ms to 145.39 ms). This is in the range of the roughly 4x growth expected from O(n²) algorithms, although Bubble and Selection came in somewhat under 4x, probably because of timing noise and JIT warm-up. Merge Sort (20.32 ms to 24.31 ms) and Quick Sort (1.82 ms to 2.39 ms) grew only about 1.2x and 1.3x, which is below the slightly-over-2x expected for O(n log n), since at a few milliseconds even small noise changes the ratio a lot.

On already sorted data with 10,000 items, Bubble Sort (0.07 ms) and Insertion Sort (0.18 ms) were almost instant. Bubble Sort stops early when a pass makes no swaps, and Insertion Sort finds every item already in place, so it does no shifting. Selection Sort still took 178.84 ms because it always scans the whole remaining array to find the smallest item, whether or not the data is sorted.

On random data, Quick Sort was the fastest (2.39 ms at 10,000 items) and Bubble Sort was the slowest (516.13 ms), which matches the Big-O table: O(n log n) on average for Quick Sort against O(n²) for Bubble Sort. Timings can differ between runs and computers because of Java's JIT compilation, other programs running, and CPU speed. One sign of this in our table is that Merge Sort on reversed data was faster at 10,000 items (9.57 ms) than at 5,000 items (18.56 ms), which Big-O alone could not predict. A single benchmark run is therefore not a proof. Big-O describes how running time grows as the input grows, not the exact milliseconds.
