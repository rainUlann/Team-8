# System / Class Diagram

Visualization:
<img width="2720" height="2660" alt="ecommerce_system_folder_diagram" src="https://github.com/user-attachments/assets/05d79060-9b42-4f8f-811e-67959ec0c18a" />


Class Diagram:

```mermaid
classDiagram
    class Main {
        -ProductCatalog catalog
        -Graph graph
        -Cart cart
        -OrderManager orders
        +main()
    }

    class Product {
        -int id
        -String name
        -String category
        -double price
        -int stock
        -double rating
        +reduceStock()
    }
    class CartItem {
        -Product product
        -int quantity
        +getSubtotal()
    }
    class Order {
        -int id
        -String customerName
        -String location
        -boolean express
        -int urgency
        -double total
        -String status
    }

    class ProductCatalog {
        -ArrayList products
        -BinarySearchTree tree
        +addProduct()
        +removeProduct()
        +findById()
        +searchByName()
        +getSortedById()
    }
    class Cart {
        -CustomLinkedList items
        +addItem()
        +removeItem()
        +getTotal()
    }
    class OrderManager {
        -CustomQueue standardQueue
        -MinHeap expressQueue
        -CustomLinkedList history
        +placeOrder()
        +processNextOrder()
    }
    class Recommender {
        +recommend()
    }

    class Sorting {
        +bubbleSort()
        +selectionSort()
        +insertionSort()
        +mergeSort()
        +quickSort()
        +sortByChoice()
    }
    class Searching {
        +sequentialSearch()
        +binarySearchIterative()
        +binarySearchRecursive()
    }
    class Benchmark {
        +runSortBenchmark()
    }

    class Graph {
        -ArrayList names
        -ArrayList adjacency
        +addLocation()
        +addRoad()
        +bfs()
        +dfs()
        +shortestDistances()
    }
    class DeliveryPlanner {
        +nearestNeighborRoute()
    }

    class CustomLinkedList {
        +addFirst()
        +addLast()
        +removeFirst()
        +get()
        +removeAt()
    }
    class CustomQueue {
        +enqueue()
        +dequeue()
        +peek()
    }
    class CustomStack {
        +push()
        +pop()
        +peek()
    }
    class MinHeap {
        +insert()
        +extractMin()
        +peek()
    }
    class BinarySearchTree {
        +insert()
        +search()
        +delete()
        +inOrder()
    }
    class SampleData {
        +createCatalog()
        +createGraph()
    }

    Main --> ProductCatalog
    Main --> Cart
    Main --> OrderManager
    Main --> Graph
    Main --> Recommender
    Main --> DeliveryPlanner
    Main --> Benchmark
    Main --> Searching
    Main --> Sorting
    Main --> SampleData

    ProductCatalog o-- Product
    ProductCatalog *-- BinarySearchTree
    ProductCatalog ..> Sorting
    Cart *-- CustomLinkedList
    Cart o-- CartItem
    CartItem --> Product
    Order o-- CartItem
    Order *-- CustomLinkedList
    OrderManager *-- CustomQueue
    OrderManager *-- MinHeap
    OrderManager *-- CustomLinkedList
    OrderManager ..> Order
    OrderManager ..> Sorting
    Recommender ..> ProductCatalog
    Recommender ..> Cart
    Searching ..> Product
    Benchmark ..> Sorting
    BinarySearchTree o-- Product
    Graph ..> CustomQueue
    Graph ..> CustomStack
    DeliveryPlanner ..> Graph
    SampleData ..> ProductCatalog
    SampleData ..> Graph
```
