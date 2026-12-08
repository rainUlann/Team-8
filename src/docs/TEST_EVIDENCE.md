# Test Evidence

## How to run

```bash
javac -d out src/*.java test/*.java
java -cp out RunAllTests
```

## What is tested

| Test class | Module(s) tested | Normal | Boundary | Invalid |
|------------|------------------|:------:|:--------:|:-------:|
| `TestLinkedList` | `CustomLinkedList` | yes | one-item list, tail after removal | empty list, bad index |
| `TestStackAndQueue` | `CustomStack`, `CustomQueue` | yes | growth past capacity, reuse after empty | pop/peek/dequeue on empty |
| `TestMinHeap` | `MinHeap` | yes | one item, duplicates | empty, null item, null comparator |
| `TestBST` | `BinarySearchTree` | yes | empty tree, line-shaped tree | duplicate key, delete missing |
| `TestCatalog` | `Product`, `ProductCatalog` | yes | | duplicate ID, bad values, missing product |
| `TestSorting` | all 5 sorts | yes | empty, one, equal, reversed | null array / comparator |
| `TestSearching` | 3 searches | yes | first, last, missing, empty | binary search on unsorted list |
| `TestCartAndOrders` | `Cart`, `OrderManager` | yes | empty queues, sold-out stock | empty cart, bad urgency, bad index |
| `TestRecommender` | `Recommender` | yes | empty cart, fallback | limit 0, null |
| `TestGraph` | `Graph` BFS / DFS / distances | yes | isolated node, cycle, empty graph | unknown location, duplicate road |
| `TestDeliveryPlanner` | `DeliveryPlanner` | yes | no stops, one stop | unknown stop, unreachable stop |

## Test run output

> **TODO (each team member):** run the tests on your own computer and paste the final lines of the output here,
> and/or add a screenshot to this folder (for example `docs/test-run.png`).

```
(paste output here, for example:)
Tests passed: ___
Tests failed: 0
ALL TESTS PASSED
```
