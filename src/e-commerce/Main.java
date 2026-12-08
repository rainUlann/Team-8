import java.util.ArrayList;
import java.util.NoSuchElementException;
import java.util.Scanner;

/**
 * Menu-driven console application for the E-Commerce Order, Delivery and Recommendation System.
 * Main only talks to the user (prints menus, reads input). The real work happens in the other classes.
 */
public class Main {

    private static final String DEPOT = "Warehouse"; // where every delivery trip starts
    private static final Scanner scanner = new Scanner(System.in);

    private static ProductCatalog catalog = SampleData.createCatalog();
    private static Graph graph = SampleData.createGraph();
    private static Cart cart = new Cart();
    private static OrderManager orders = new OrderManager();

    public static void main(String[] args) {
        System.out.println("Welcome to the Online Store Simulation!");
        boolean running = true;
        while (running) {
            try {
                printMenu();
                int choice = readInt("Choose an option: ", 0, 13);
                System.out.println();
                switch (choice) {
                    case 1: showCatalog(); break;
                    case 2: searchMenu(); break;
                    case 3: sortMenu(); break;
                    case 4: addToCart(); break;
                    case 5: viewCart(); break;
                    case 6: showRecommendations(); break;
                    case 7: checkout(); break;
                    case 8: processNextOrder(); break;
                    case 9: viewOrders(); break;
                    case 10: deliveryMap(); break;
                    case 11: planRoute(); break;
                    case 12: Benchmark.runSortBenchmark(); break;
                    case 13: adminMenu(); break;
                    case 0: running = false; break;
                    default: break;
                }
            } catch (NoSuchElementException e) {
                // happens when the input stream is closed (for example Ctrl+D)
                System.out.println("\nInput closed. Goodbye!");
                running = false;
            } catch (RuntimeException e) {
                // Any validation error from our classes ends up here with a friendly message
                System.out.println("Error: " + e.getMessage());
            }
        }
        System.out.println("Thank you for shopping. Goodbye!");
    }

    // ------------------------------------------------------------------
    // Menu
    // ------------------------------------------------------------------
    private static void printMenu() {
        System.out.println();
        System.out.println("=============== ONLINE STORE ===============");
        System.out.println(" 1. View product catalog");
        System.out.println(" 2. Search for a product");
        System.out.println(" 3. Sort the catalog");
        System.out.println(" 4. Add a product to the cart");
        System.out.println(" 5. View / edit cart");
        System.out.println(" 6. Get recommendations");
        System.out.println(" 7. Checkout (place an order)");
        System.out.println(" 8. Process next order");
        System.out.println(" 9. View pending orders and order history");
        System.out.println("10. Delivery map (BFS / DFS)");
        System.out.println("11. Plan delivery route (heuristic)");
        System.out.println("12. Run sorting benchmark");
        System.out.println("13. Admin: add / remove a product");
        System.out.println(" 0. Exit");
        System.out.println("=============================================");
    }

    // ------------------------------------------------------------------
    // Catalog features
    // ------------------------------------------------------------------
    private static void showCatalog() {
        System.out.println("--- Product catalog (" + catalog.size() + " products) ---");
        printProducts(catalog.getAll());
    }

    private static void printProducts(ArrayList<Product> list) {
        if (list.isEmpty()) {
            System.out.println("No products to show.");
            return;
        }
        System.out.println(Product.tableHeader());
        for (Product p : list) {
            System.out.println(p);
        }
    }

    private static void searchMenu() {
        System.out.println("1. By ID - Sequential Search");
        System.out.println("2. By ID - Binary Search (iterative)");
        System.out.println("3. By ID - Binary Search (recursive)");
        System.out.println("4. By ID - Binary Search Tree");
        System.out.println("5. By name keyword");
        int choice = readInt("Choose a search: ", 1, 5);

        if (choice == 5) {
            String keyword = readText("Keyword: ");
            printProducts(catalog.searchByName(keyword));
            return;
        }

        int id = readInt("Product ID: ", 1, 999999);
        Product found = null;
        if (choice == 1) {
            ArrayList<Product> list = catalog.getAll();
            int index = Searching.sequentialSearch(list, id);
            found = (index == -1) ? null : list.get(index);
        } else if (choice == 2 || choice == 3) {
            // Binary search only works on sorted data, so we sort a copy by ID first
            ArrayList<Product> sorted = catalog.getSortedById();
            System.out.println("(Catalog sorted by ID with Merge Sort first, because binary search needs sorted data.)");
            int index = (choice == 2)
                    ? Searching.binarySearchIterative(sorted, id)
                    : Searching.binarySearchRecursive(sorted, id);
            found = (index == -1) ? null : sorted.get(index);
        } else {
            found = catalog.findById(id);
        }

        if (found == null) {
            System.out.println("No product with ID " + id + " was found.");
        } else {
            ArrayList<Product> single = new ArrayList<>();
            single.add(found);
            printProducts(single);
        }
    }

    private static void sortMenu() {
        System.out.println("Sort by: 1 = ID, 2 = Price, 3 = Name, 4 = Rating (highest first)");
        int key = readInt("Choose a field: ", 1, 4);
        System.out.println("Algorithm: 1 = Bubble, 2 = Selection, 3 = Insertion, 4 = Merge, 5 = Quick");
        int algorithm = readInt("Choose an algorithm: ", 1, 5);

        java.util.Comparator<Product> rule;
        if (key == 1) {
            rule = Product.BY_ID;
        } else if (key == 2) {
            rule = Product.BY_PRICE;
        } else if (key == 3) {
            rule = Product.BY_NAME;
        } else {
            rule = Product.BY_RATING_HIGH_FIRST;
        }

        Product[] array = catalog.getAll().toArray(new Product[0]); // sort a copy, not the real catalog
        Sorting.sortByChoice(algorithm, array, rule);
        System.out.println("Sorted using " + Sorting.NAMES[algorithm - 1] + ":");
        printProducts(new ArrayList<>(java.util.Arrays.asList(array)));
    }

    // ------------------------------------------------------------------
    // Cart and recommendations
    // ------------------------------------------------------------------
    private static void addToCart() {
        showCatalog();
        int id = readInt("Product ID to add: ", 1, 999999);
        Product product = catalog.findById(id);
        if (product == null) {
            System.out.println("No product with ID " + id + ".");
            return;
        }
        int quantity = readInt("Quantity: ", 1, 10000);
        cart.addItem(product, quantity);
        System.out.println("Added " + quantity + " x " + product.getName() + " to the cart.");
    }

    private static void viewCart() {
        if (cart.isEmpty()) {
            System.out.println("Your cart is empty.");
            return;
        }
        printCart();
        int number = readInt("Enter an item number to remove it (0 = keep everything): ", 0, 100000);
        if (number != 0) {
            CartItem removed = cart.removeItem(number - 1); // the list starts at index 0
            System.out.println("Removed " + removed.getProduct().getName() + " from the cart.");
        }
    }

    private static void printCart() {
        int number = 1;
        for (CartItem item : cart.getItems()) {
            System.out.printf("%d. %-24s x%-3d @ %9.2f = %10.2f%n", number, item.getProduct().getName(),
                    item.getQuantity(), item.getProduct().getPrice(), item.getSubtotal());
            number++;
        }
        System.out.printf("Cart total: %.2f%n", cart.getTotal());
    }

    private static void showRecommendations() {
        ArrayList<Product> picks = Recommender.recommend(catalog, cart, 3);
        if (cart.isEmpty()) {
            System.out.println("Top-rated products in the store:");
        } else {
            System.out.println("Recommended for you (best rated, same categories as your cart):");
        }
        printProducts(picks);
    }

    // ------------------------------------------------------------------
    // Orders
    // ------------------------------------------------------------------
    private static void checkout() {
        if (cart.isEmpty()) {
            System.out.println("Your cart is empty. Add something first (option 4).");
            return;
        }
        printCart();
        String name = readText("Customer name: ");
        String location = chooseLocation(false);
        int type = readInt("Delivery type (1 = Standard, 2 = Express): ", 1, 2);
        int urgency = 0;
        if (type == 2) {
            urgency = readInt("Urgency (1 = most urgent ... 3 = least urgent): ", 1, 3);
        }
        Order order = orders.placeOrder(name, location, cart, type == 2, urgency);
        System.out.println("Order placed!");
        System.out.println(order);
    }

    private static void processNextOrder() {
        Order order = orders.processNextOrder();
        if (order == null) {
            System.out.println("There are no pending orders.");
        } else {
            System.out.println("Processed (express orders go first):");
            System.out.println(order);
        }
    }

    private static void viewOrders() {
        ArrayList<Order> express = orders.getPendingExpress();
        ArrayList<Order> standard = orders.getPendingStandard();

        System.out.println("--- Pending EXPRESS orders (priority queue, most urgent first) ---");
        if (express.isEmpty()) {
            System.out.println("(none)");
        }
        for (Order o : express) {
            System.out.println(o);
        }
        System.out.println("--- Pending STANDARD orders (queue, first in first out) ---");
        if (standard.isEmpty()) {
            System.out.println("(none)");
        }
        for (Order o : standard) {
            System.out.println(o);
        }
        System.out.println("--- Order history (linked list) ---");
        if (orders.getHistory().isEmpty()) {
            System.out.println("(none)");
        }
        for (Order o : orders.getHistory()) {
            System.out.println(o);
        }
    }

    // ------------------------------------------------------------------
    // Delivery
    // ------------------------------------------------------------------
    private static void deliveryMap() {
        System.out.println("--- Delivery map (location -> connected roads) ---");
        System.out.print(graph.describe());
        String start = chooseLocation(true);
        System.out.println("BFS from " + start + ": " + String.join(" -> ", graph.bfs(start)));
        System.out.println("DFS from " + start + ": " + String.join(" -> ", graph.dfs(start)));
    }

    private static void planRoute() {
        ArrayList<Order> pending = orders.getAllPending();
        if (pending.isEmpty()) {
            System.out.println("No pending orders to deliver. Place an order first (option 7).");
            return;
        }
        ArrayList<String> stops = new ArrayList<>();
        for (Order o : pending) {
            stops.add(o.getLocation());
        }
        System.out.println("Stops needed: " + stops);
        DeliveryPlanner.RoutePlan plan = DeliveryPlanner.nearestNeighborRoute(graph, DEPOT, stops);
        System.out.println("Suggested route: " + String.join(" -> ", plan.route));
        System.out.println("Total distance : " + plan.totalDistance + " km");
        if (!plan.unreachable.isEmpty()) {
            System.out.println("No road to these stops (skipped): " + plan.unreachable);
        }
        System.out.println("Note: this is a greedy 'nearest neighbor' heuristic. It is fast but not always the shortest route.");
    }

    // Shows a numbered list of locations and returns the chosen one
    private static String chooseLocation(boolean includeDepot) {
        ArrayList<String> choices = new ArrayList<>();
        for (String place : graph.getLocations()) {
            if (includeDepot || !place.equals(DEPOT)) {
                choices.add(place);
            }
        }
        for (int i = 0; i < choices.size(); i++) {
            System.out.println((i + 1) + ". " + choices.get(i));
        }
        int pick = readInt("Choose a location number: ", 1, choices.size());
        return choices.get(pick - 1);
    }

    // ------------------------------------------------------------------
    // Admin
    // ------------------------------------------------------------------
    private static void adminMenu() {
        System.out.println("1. Add a product");
        System.out.println("2. Remove a product");
        int choice = readInt("Choose: ", 1, 2);
        if (choice == 1) {
            int id = readInt("New product ID: ", 1, 999999);
            String name = readText("Name: ");
            String category = readText("Category: ");
            double price = readDouble("Price: ", 0, 10000000);
            int stock = readInt("Stock: ", 0, 1000000);
            double rating = readDouble("Rating (0-5): ", 0, 5);
            catalog.addProduct(new Product(id, name, category, price, stock, rating)); // rejects duplicate IDs
            System.out.println("Product added.");
        } else {
            int id = readInt("Product ID to remove: ", 1, 999999);
            if (cart.contains(id)) {
                throw new IllegalStateException("That product is in your cart. Remove it from the cart first.");
            }
            catalog.removeProduct(id);
            System.out.println("Product removed.");
        }
    }

    // ------------------------------------------------------------------
    // Safe input helpers (keep asking until the input is valid)
    // ------------------------------------------------------------------
    private static int readInt(String prompt, int min, int max) {
        while (true) {
            System.out.print(prompt);
            String line = scanner.nextLine().trim();
            try {
                int value = Integer.parseInt(line);
                if (value >= min && value <= max) {
                    return value;
                }
                System.out.println("Please enter a number from " + min + " to " + max + ".");
            } catch (NumberFormatException e) {
                System.out.println("That is not a whole number. Try again.");
            }
        }
    }

    private static double readDouble(String prompt, double min, double max) {
        while (true) {
            System.out.print(prompt);
            String line = scanner.nextLine().trim();
            try {
                double value = Double.parseDouble(line);
                if (value >= min && value <= max) {
                    return value;
                }
                System.out.println("Please enter a number from " + min + " to " + max + ".");
            } catch (NumberFormatException e) {
                System.out.println("That is not a number. Try again.");
            }
        }
    }

    private static String readText(String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = scanner.nextLine().trim();
            if (!line.isEmpty()) {
                return line;
            }
            System.out.println("This cannot be empty. Try again.");
        }
    }
}
