# Test Evidence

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
```
== CustomLinkedList ==
  [PASS] new list is empty
  [PASS] size after 3 adds
  [PASS] get(0) after addFirst
  [PASS] get(2) is the last item
  [PASS] removeFirst returns first item
  [PASS] size after removeFirst
  [PASS] removeAt(1) removes the middle item
  [PASS] removeAt(last) removes the last item
  [PASS] addLast works after removing the tail
  [PASS] for-each visits items in order
  [PASS] clear empties the list
  [PASS] removeAt(0) on a one-item list
  [PASS] list is empty again
  [PASS] addFirst works after list became empty
  [PASS] removeFirst on empty list
  [PASS] get(-1)
  [PASS] get(size)
  [PASS] removeAt on empty list
  [PASS] removeAt(5) too big

== CustomStack ==
  [PASS] new stack is empty
  [PASS] peek shows the top
  [PASS] pop returns last pushed (LIFO)
  [PASS] next pop
  [PASS] size after pops
  [PASS] stack grows past its starting size
  [PASS] top after growing
  [PASS] pop on empty stack
  [PASS] peek on empty stack

== CustomQueue ==
  [PASS] new queue is empty
  [PASS] peek shows the front
  [PASS] toArrayList keeps order
  [PASS] dequeue returns first added (FIFO)
  [PASS] dequeue again
  [PASS] size after 2 dequeues
  [PASS] queue empty after removing everything
  [PASS] enqueue works after the queue was emptied
  [PASS] dequeue on empty queue
  [PASS] peek on empty queue

== MinHeap ==
  [PASS] new heap is empty
  [PASS] size after inserts
  [PASS] peek is the smallest
  [PASS] extractMin gives sorted order (with duplicate)
  [PASS] reversed comparator gives biggest first
  [PASS] extract from one-item heap
  [PASS] heap empty again
  [PASS] extractMin on empty heap
  [PASS] peek on empty heap
  [PASS] insert null
  [PASS] null comparator

== BinarySearchTree ==
  [PASS] new tree is empty
  [PASS] search in empty tree returns null
  [PASS] delete from empty tree returns false
  [PASS] height of empty tree
  [PASS] insert 50
  [PASS] insert 30
  [PASS] insert 70
  [PASS] insert 20
  [PASS] insert 40
  [PASS] insert 60
  [PASS] insert 80
  [PASS] size after inserts
  [PASS] height of balanced 7-node tree
  [PASS] search finds an existing ID
  [PASS] search for missing ID returns null
  [PASS] duplicate ID is rejected
  [PASS] size unchanged after duplicate
  [PASS] inOrder is sorted
  [PASS] delete a leaf (20)
  [PASS] deleted leaf is gone
  [PASS] delete node with one child (30)
  [PASS] 40 still found after deleting 30
  [PASS] delete node with two children (70)
  [PASS] 60 and 80 still found after deleting 70
  [PASS] delete the root (50)
  [PASS] tree is still sorted after deletes
  [PASS] delete missing ID returns false
  [PASS] sorted inserts give height 5 (worst case)
  [PASS] insert null

== Product validation ==
  [PASS] ID 0
  [PASS] empty name
  [PASS] negative price
  [PASS] negative stock
  [PASS] rating above 5
  [PASS] reduceStock lowers stock
  [PASS] reduceStock too much
  [PASS] reduceStock zero

== ProductCatalog ==
  [PASS] new catalog is empty
  [PASS] size after adds
  [PASS] getAll keeps the added order
  [PASS] getSortedById sorts the copy
  [PASS] original order not changed by getSortedById
  [PASS] findById finds a product
  [PASS] findById returns null for missing
  [PASS] searchByName finds 2 lamps (case-insensitive)
  [PASS] searchByName with no match
  [PASS] duplicate product ID
  [PASS] add null product
  [PASS] empty search keyword
  [PASS] size after remove
  [PASS] removed product not found in BST
  [PASS] remove missing product

== Bubble Sort ==
  [PASS] empty array
  [PASS] one element
  [PASS] two elements out of order
  [PASS] already sorted
  [PASS] reverse sorted
  [PASS] all equal
  [PASS] duplicates mixed in
  [PASS] negative numbers
  [PASS] 500 random numbers

== Selection Sort ==
  [PASS] empty array
  [PASS] one element
  [PASS] two elements out of order
  [PASS] already sorted
  [PASS] reverse sorted
  [PASS] all equal
  [PASS] duplicates mixed in
  [PASS] negative numbers
  [PASS] 500 random numbers

== Insertion Sort ==
  [PASS] empty array
  [PASS] one element
  [PASS] two elements out of order
  [PASS] already sorted
  [PASS] reverse sorted
  [PASS] all equal
  [PASS] duplicates mixed in
  [PASS] negative numbers
  [PASS] 500 random numbers

== Merge Sort ==
  [PASS] empty array
  [PASS] one element
  [PASS] two elements out of order
  [PASS] already sorted
  [PASS] reverse sorted
  [PASS] all equal
  [PASS] duplicates mixed in
  [PASS] negative numbers
  [PASS] 500 random numbers

== Quick Sort ==
  [PASS] empty array
  [PASS] one element
  [PASS] two elements out of order
  [PASS] already sorted
  [PASS] reverse sorted
  [PASS] all equal
  [PASS] duplicates mixed in
  [PASS] negative numbers
  [PASS] 500 random numbers

== Sorting - products and invalid input ==
  [PASS] Merge Sort products by name (ignore case)
  [PASS] Quick Sort products by price
  [PASS] Insertion Sort by rating, highest first
  [PASS] Merge Sort is stable
  [PASS] null array
  [PASS] null comparator
  [PASS] invalid algorithm choice

== Searching ==
  [PASS] sequential finds 30
  [PASS] iterative binary finds 30
  [PASS] recursive binary finds 30
  [PASS] iterative finds first
  [PASS] recursive finds first
  [PASS] iterative finds last
  [PASS] recursive finds last
  [PASS] missing ID below range
  [PASS] missing ID above range
  [PASS] missing ID between items
  [PASS] sequential missing ID
  [PASS] sequential on empty list
  [PASS] iterative binary on empty list
  [PASS] recursive binary on empty list
  [PASS] iterative binary on one item
  [PASS] recursive binary on one item
  [PASS] isSortedById is true for sorted list
  [PASS] isSortedById is false for unsorted list
  [PASS] iterative binary on unsorted data
  [PASS] recursive binary on unsorted data
  [PASS] sequential search works on unsorted data
  [PASS] binary search works after sorting
  [PASS] null list (sequential)
  [PASS] null list (binary)

== Cart (linked list) ==
  [PASS] new cart is empty
  [PASS] empty cart total
  [PASS] cart has 2 lines
  [PASS] cart total
  [PASS] adding the same product merges lines
  [PASS] merged quantity
  [PASS] quantity above stock
  [PASS] quantity 0
  [PASS] negative quantity
  [PASS] null product
  [PASS] remove with invalid index
  [PASS] remove with negative index
  [PASS] removeItem returns the removed line
  [PASS] removed product no longer in cart
  [PASS] clear empties the cart
  [PASS] remove from empty cart

== OrderManager (queue + priority queue) ==
  [PASS] process with no orders returns null
  [PASS] no pending orders at start
  [PASS] history starts empty
  [PASS] order IDs increase
  [PASS] 5 pending orders
  [PASS] stock was reduced by checkout
  [PASS] 2 standard pending
  [PASS] 3 express pending
  [PASS] pending express list is sorted by priority
  [PASS] 1st processed: most urgent express
  [PASS] 2nd processed: same urgency, placed later
  [PASS] 3rd processed: less urgent express
  [PASS] 4th processed: first standard (FIFO)
  [PASS] 5th processed: second standard
  [PASS] queue is empty after 5 orders
  [PASS] history holds 5 orders
  [PASS] history status is PROCESSED
  [PASS] express beats an older standard order
  [PASS] standard comes after
  [PASS] cart is empty after checkout
  [PASS] checkout with empty cart
  [PASS] empty customer name
  [PASS] empty location
  [PASS] express urgency 0
  [PASS] express urgency 4
  [PASS] null cart
  [PASS] stock gone before checkout

== Recommender ==
  [PASS] empty cart: best rated overall first
  [PASS] empty cart: limit is respected
  [PASS] same category only, no stationery
  [PASS] highest rating first; tie goes to the cheaper one
  [PASS] second pick
  [PASS] items already in the cart are not recommended
  [PASS] out-of-stock items are not recommended
  [PASS] falls back to other categories
  [PASS] empty catalog gives empty list
  [PASS] limit 0
  [PASS] null catalog

== Graph - building ==
  [PASS] new graph has no locations
  [PASS] 7 locations
  [PASS] hasLocation ignores case
  [PASS] unknown location
  [PASS] canonicalName fixes spelling
  [PASS] duplicate location
  [PASS] empty location name
  [PASS] road to unknown location
  [PASS] road with 0 distance
  [PASS] road from a place to itself
  [PASS] duplicate road

== Graph - BFS and DFS ==
  [PASS] BFS from A (level by level)
  [PASS] DFS from A (deep first)
  [PASS] BFS from D
  [PASS] BFS from isolated location
  [PASS] DFS from isolated location
  [PASS] BFS start name is case-insensitive
  [PASS] BFS never visits the unreachable location
  [PASS] BFS from unknown location
  [PASS] DFS from unknown location
  [PASS] BFS on empty graph
  [PASS] BFS on one-node graph
  [PASS] BFS handles a cycle
  [PASS] DFS handles a cycle

== Graph - shortest distances ==
  [PASS] distance to itself is 0
  [PASS] shortest path uses the detour (1+1, not 5)
  [PASS] unreachable location
  [PASS] distances from unknown location

== DeliveryPlanner (nearest neighbor) ==
  [PASS] always picks the closest stop next
  [PASS] total distance
  [PASS] no unreachable stops
  [PASS] no stops: route is only the depot
  [PASS] no stops: distance 0
  [PASS] one stop
  [PASS] one stop distance
  [PASS] duplicates and the depot are ignored
  [PASS] reachable stop is still visited
  [PASS] unreachable stop is reported
  [PASS] unknown depot
  [PASS] unknown stop
  [PASS] null stops
  [PASS] null graph
  [PASS] greedy route
  [PASS] greedy total distance
  [PASS] a different order (D,B,A,C) is shorter
  [PASS] so the heuristic result is not always optimal

==================================
Tests passed: 277
Tests failed: 0
ALL TESTS PASSED
==================================
```
