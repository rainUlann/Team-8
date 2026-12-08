# System / Class Diagram

GitHub shows the diagram below automatically (it is written in Mermaid).

```mermaid
classDiagram
    class Main
    class ProductCatalog {
        -ArrayList~Product~ products
        +addProduct()
        +removeProduct()
        +findById()
        +searchByName()
        +getSortedById()
    }
    class Product
    class BinarySearchTree {
        +insert()
        +search()
        +delete()
        +inOrder()
    }
    class Sorting {
        +bubbleSort()
        +selectionSort()
        +insertionSort()
        +mergeSort()
        +quickSort()
    }
    class Searching {
        +sequentialSearch()
        +binarySearchIterative()
        +binarySearchRecursive()
    }
    class Benchmark
    class Cart
    class CartItem
    class Order
    class OrderManager {
        +placeOrder()
        +processNextOrder()
    }
    class Recommender
    class CustomLinkedList
    class CustomQueue
    class CustomStack
    class MinHeap
    class Graph {
        +bfs()
        +dfs()
        +shortestDistances()
    }
    class DeliveryPlanner {
        +nearestNeighborRoute()
    }

    Main --> ProductCatalog
    Main --> Cart
    Main --> OrderManager
    Main --> Graph
    Main --> Recommender
    Main --> DeliveryPlanner
    Main --> Benchmark
    ProductCatalog o-- Product
    ProductCatalog *-- BinarySearchTree
    ProductCatalog ..> Sorting : getSortedById
    Searching ..> Product
    Benchmark ..> Sorting
    Cart *-- CustomLinkedList : items
    Cart o-- CartItem
    CartItem --> Product
    Order o-- CartItem
    OrderManager *-- CustomQueue : standard orders
    OrderManager *-- MinHeap : express orders
    OrderManager *-- CustomLinkedList : history
    OrderManager ..> Order
    Recommender ..> ProductCatalog
    Recommender ..> Cart
    Graph ..> CustomQueue : BFS
    Graph ..> CustomStack : DFS
    DeliveryPlanner ..> Graph
```

## Data flow in one sentence

Products live in the catalog -> the customer adds them to the **Cart** (linked list) -> checkout makes an **Order** ->
standard orders wait in a **queue**, express orders in a **priority queue (heap)** -> processed orders go to the
**order history** (linked list) -> pending order locations are fed to the **DeliveryPlanner**, which uses the **Graph**
to build a route.
